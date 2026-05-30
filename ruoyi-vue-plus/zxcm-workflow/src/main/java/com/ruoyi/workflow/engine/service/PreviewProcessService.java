/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.workflow.engine.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.el.ExpressionFactory;
import javax.el.ValueExpression;

import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.UserTask;
import org.activiti.engine.HistoryService;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricVariableInstance;
import org.activiti.engine.impl.el.ExpressionManager;
import org.activiti.engine.impl.el.JuelExpression;
import org.activiti.engine.impl.el.NoExecutionVariableScope;
import org.activiti.engine.runtime.ProcessInstance;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.workflow.engine.entity.TaskComment;
import com.ruoyi.workflow.engine.model.ApproveNode;

import de.odysseus.el.ExpressionFactoryImpl;
import de.odysseus.el.util.SimpleContext;

@Service
public class PreviewProcessService {
	@Autowired
	private RuntimeService runtimeService;
	@Autowired
	private TaskService taskService;
	@Autowired
	private RepositoryService repositoryService;
	@Autowired
	private HistoryService historyService;
	@Autowired
	private IProcessService processService;

	/**
	 * @param taskId
	 * @return
	 */
	public List<ApproveNode> getPreviewNodes(String instanceId) {

		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(instanceId)
				.singleResult();
		String processDefinitionId = "";
		Map<String, Object> variables = new HashMap<String, Object>();
		List<org.activiti.engine.task.Task> tasks = taskService.createTaskQuery().processInstanceId(instanceId).list();
		if (processInstance == null) {
			HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
					.processInstanceId(instanceId).singleResult();
			processDefinitionId = historicProcessInstance.getProcessDefinitionId();
			List<HistoricVariableInstance> vars = historyService.createHistoricVariableInstanceQuery()
					.processInstanceId(instanceId).list();
			for (HistoricVariableInstance var : vars) {
				variables.put(var.getVariableName(), var.getValue());
			}
			tasks = new ArrayList<org.activiti.engine.task.Task>();

		} else {
			processDefinitionId = processInstance.getProcessDefinitionId();
			processInstance.getProcessDefinitionKey();
			tasks = taskService.createTaskQuery().processInstanceId(instanceId).list();

			if (tasks.size() > 0) {
				variables = taskService.getVariables(tasks.get(0).getId());
			}

		}

		// 获取流程模型
		BpmnModel model = repositoryService.getBpmnModel(processDefinitionId);
		FlowElement flowElement = model.getMainProcess().getInitialFlowElement();

		// 保存访问过的节点，避免死循环
		Set<String> visitedElements = new HashSet<>();
		// 递归获取所有预测节点
		List<ApproveNode> approveNodes = visiteElement(flowElement, variables, visitedElements);
		
	

		// 查询当前流程是否有待办任务，
		// 如果有待办任务将前面的任务都设置为prev,后面的是next，当前待办是current
		if (tasks.size() > 0) {
			String currentStatus = ApproveNode.STATUS_PREV;
			for (ApproveNode node : approveNodes) {
				if (node.getNodeKey().equals(tasks.get(0).getTaskDefinitionKey())) {
					node.setStatus(ApproveNode.STATUS_CURRENT);
					currentStatus = ApproveNode.STATUS_NEXT;
				} else {
					node.setStatus(currentStatus);
				}
			}
		} else {
			//流程已经结束，从流程日志中获取结束时候的节点
			// 查询历史办理的任务，更新任务完成时间
			List<HistoricTaskInstance> hisTasks = historyService.createHistoricTaskInstanceQuery()
					.processInstanceId(instanceId).finished().orderByTaskDueDate().asc().list();
			
			String currentStatus = ApproveNode.STATUS_PREV;
			for (ApproveNode node : approveNodes) {
				if (node.getNodeKey().equals(hisTasks.get(hisTasks.size()-1).getTaskDefinitionKey())) {
					
					//最后一个节点是删除的，显示current,如果是complete，显示prev
					if(StringUtils.isNotEmpty(hisTasks.get(hisTasks.size()-1).getDeleteReason())) {
						node.setStatus(ApproveNode.STATUS_CURRENT);
						node.setReject(true);					
					} else {
						node.setStatus(ApproveNode.STATUS_PREV);
					}
					
					currentStatus = ApproveNode.STATUS_NEXT;
				} else {
					node.setStatus(currentStatus);
				}
			}
		}

		// 查询历史办理的任务，更新任务完成时间
		List<HistoricActivityInstance> activityInstanceList = historyService.createHistoricActivityInstanceQuery()
				.processInstanceId(instanceId).finished().orderByHistoricActivityInstanceEndTime().asc().list();
		for (HistoricActivityInstance hisA : activityInstanceList) {
			for (ApproveNode node : approveNodes) {
				if (node.getStatus().equals(ApproveNode.STATUS_PREV)
						&& node.getNodeKey().equals(hisA.getActivityId())) {
					node.setDoneTime(hisA.getEndTime());
				}
				//如果是已经结束的任务，current也显示时间
				if(node.getStatus().equals(ApproveNode.STATUS_CURRENT) && tasks.size() == 0) {
					node.setDoneTime(hisA.getEndTime());
				}
			}
		}

		return approveNodes;
	}

	/**
	 * 递归获取预测节点列表
	 * 
	 * @param flowElement
	 * @param params
	 * @param visitedElements
	 * @return
	 */
	private List<ApproveNode> visiteElement(FlowElement flowElement, Map<String, Object> params,
			Set<String> visitedElements) {
		
		if(flowElement == null) {
			return Collections.EMPTY_LIST;
		}
		String id = flowElement.getId();
		// 如果之前访问过的节点就不再访问
		if (visitedElements.contains(id)) {
			return Collections.EMPTY_LIST;
		}
		visitedElements.add(id);
		List<ApproveNode> nodes = new ArrayList<>();
		// UserTask是实际的审批节点，如果是UserTask就可以加入到预测的节点中
		if (flowElement instanceof UserTask) {
			UserTask item = (UserTask) flowElement;
			nodes.add(new ApproveNode(item.getId(), item.getName(),""));
		}
		// 获取所有的出口，也就是流程模型中的连线
		List<SequenceFlow> sequenceFlows = this.getElementSequenceFlow(flowElement);
		if (sequenceFlows == null || sequenceFlows.isEmpty()) {
			return nodes;
		}
		FlowElement nextElement = null;
		if (sequenceFlows.size() == 1 && sequenceFlows.get(0).getConditionExpression() == null) {
			/**
			 * 如果只有一条连线并且没有设置流转条件，直接获取连线目标节点作为下一节点
			 */
			nextElement = sequenceFlows.get(0).getTargetFlowElement();
		} else {
			for (SequenceFlow seq : sequenceFlows) {
				if (seq.getConditionExpression() == null) {
					/**
					 * 如果没有条件符合，那么就取获取到的第一条条件为空的节点
					 */
					if (nextElement == null) {
						nextElement = seq.getTargetFlowElement();
					}
				} else {
					/**
					 * 计算条件
					 */
					boolean value = this.verificationExpression(seq.getConditionExpression(), params);
					if (value) {
						nextElement = seq.getTargetFlowElement();
						break;
					}
				}
			}
		}
		nodes.addAll(this.visiteElement(nextElement, params, visitedElements));
		return nodes;
	}

	/**
	 * 获取流程连线
	 * 
	 * @param flowElement
	 * @return
	 */
	private List<SequenceFlow> getElementSequenceFlow(FlowElement flowElement) {
		if (flowElement instanceof FlowNode) {
			return ((FlowNode) flowElement).getOutgoingFlows();
		}
		return Collections.EMPTY_LIST;
	}

	/**
	 * 执行表达式计算
	 * 
	 * @param expression
	 * @param variableMap
	 * @param returnType
	 * @param <T>
	 * @return
	 */
	private <T> T executeExpression(String expression, Map<String, Object> variableMap, Class<T> returnType) {
		if (expression == null) {
			return null;
		}
		ExpressionFactory factory = new ExpressionFactoryImpl();
		SimpleContext context = new SimpleContext();
		for (String k : variableMap.keySet()) {
			context.setVariable(k, factory.createValueExpression(variableMap.get(k), Object.class));
		}
		ValueExpression valueExpression = factory.createValueExpression(context, expression, returnType);
		return (T) valueExpression.getValue(context);
	}

	/**
	 * 验证表达式结果 true/false
	 * 
	 * @param expression
	 * @param variableMap
	 * @return
	 */
	private Boolean verificationExpression(String expression, Map<String, Object> variableMap) {
		Boolean value = this.executeExpression(expression, variableMap, Boolean.class);
		return value == null ? false : value;
	}
}
