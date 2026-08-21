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

package com.ruoyi.workflow.engine.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.el.ExpressionFactory;
import javax.el.ValueExpression;

import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.bpmn.model.UserTask;
import org.activiti.engine.HistoryService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.Task;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.workflow.engine.designer.DesignerAdapterUtil;
import com.ruoyi.workflow.engine.designer.entity.ChildNode;
import com.ruoyi.workflow.engine.model.ApproveNode;

import de.odysseus.el.ExpressionFactoryImpl;
import de.odysseus.el.util.SimpleContext;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class FlowUtil {
	private RepositoryService repositoryService;
	private HistoryService historyService;
	private ProcessEngine processEngine;
	private RuntimeService runtimeService;
	private TaskService taskService;

	private final String AUTO_AUDIT_sameToLast = "sameToLast";

	public ChildNode getFLowProp(String processInstanceId, String taskDefKey) {
		// 获取流程图json
		ProcessInstance processInstance = runtimeService.createProcessInstanceQuery()
				.processInstanceId(processInstanceId).singleResult();
		String processDefinitionId = "";
		if (processInstance == null) {
			HistoricProcessInstance historicProcessInstance = historyService.createHistoricProcessInstanceQuery()
					.processInstanceId(processInstanceId).singleResult();
			processDefinitionId = historicProcessInstance.getProcessDefinitionId();
		} else {
			processDefinitionId = processInstance.getProcessDefinitionId();
		}
		BpmnModel bpmn = repositoryService.getBpmnModel(processDefinitionId);
		String json = bpmn.getMainProcess().getAttributeValue("http://activiti.org/bpmn", "designerJSON");
		ChildNode node = DesignerAdapterUtil.getChildNode(json, taskDefKey);
		return node;
	}

	// 当前任务和上一任务同一个人审批就跳过
	public boolean skipSameAuditUser(String processInstanceId, Task nextTask) {
		//上一个审批人是当前登录人
		String username = LoginHelper.getLoginUser().getUsername();
		ChildNode node = this.getFLowProp(processInstanceId, nextTask.getTaskDefinitionKey());
		List<String> autoAudit = node.getProperties().getAutoAudit();
		if(autoAudit != null) {
			for(String s: autoAudit) {
				if(s.equals(AUTO_AUDIT_sameToLast)) {
					String nextUser = nextTask.getAssignee();		
					if(StringUtils.isNotEmpty(nextUser) && nextUser.equals(username)) {
						return true;
					}
					if(StringUtils.isEmpty(nextUser)) {
						//判断候选用户是否只有一个，并且等于上一审批人。
						List<String> list= this.getTaskCandidate(nextTask.getId());
						if(list.size() == 1 && list.get(0).equals(username)){
							return true;
						}
					}
				}
			}
		}
		return false;
	}

	private List<String> getTaskCandidate(String taskId) {
		List<String> users = new ArrayList<String>();
		List identityLinkList = taskService.getIdentityLinksForTask(taskId);
		if (identityLinkList != null && identityLinkList.size() > 0) {
			for (Iterator iterator = identityLinkList.iterator(); iterator.hasNext();) {
				IdentityLink identityLink = (IdentityLink) iterator.next();
				if (identityLink.getUserId() != null) {
					users.add(identityLink.getUserId());
				}
			}
		}
		return users;
	}
	
	//流程预判，获取流程起步阶段的审批人和流程中的变量
	public void validateFlow(String instanceDefKey, Map<String, Object> params) {
	    List<ProcessDefinition>  pds = repositoryService.createProcessDefinitionQuery().processDefinitionKey(instanceDefKey).active().list();
	    if (pds.size() == 0) {
	       throw new ServiceException("获取流程失败，请确认当前流程是否已经部署");
	    } else {
	        BpmnModel model = repositoryService.getBpmnModel(pds.get(0).getId());
            FlowElement flowElement = model.getMainProcess().getInitialFlowElement();
            // 保存访问过的节点，避免死循环
            Set<String> visitedElements = new HashSet<>();
            List<UserTask> approveNodes = new ArrayList<UserTask>();
            try {
                // 递归获取所有预测节点
                approveNodes = visiteElement(flowElement, params, visitedElements);
            }catch(Exception e) {
                throw new ServiceException("解析流程失败，请检查流程设置信息");
            }
            
            for(UserTask node:approveNodes) {
                //遍历所有的代办人参数，如果是变量是岗位要判断岗位是否存在。
                if(node.getLoopCharacteristics() != null) {
                    //多实例
                    String expression = node.getLoopCharacteristics().getInputDataItem();
                    Pattern pattern = Pattern.compile("#\\{P_(\\w+)_LIST\\}");
                    Matcher matcher = pattern.matcher(expression);

                    // 查找并输出所有匹配的变量名
                    while (matcher.find()) {
                        String variableName = matcher.group(1); // 使用group(1)获取第一个括号内匹配的内容
                        log.debug("找到变量名: {}", variableName);
                    }
                } else {
                    //非多实例
                    List<String> users = node.getCandidateUsers();
                    if(users.size() == 0) {
                        Pattern pattern = Pattern.compile("#\\{P_(\\w+)\\}");
                        Matcher matcher = pattern.matcher(users.get(0));
    
                        // 查找并输出所有匹配的变量名
                        while (matcher.find()) {
                            String variableName = matcher.group(1); // 使用group(1)获取第一个括号内匹配的内容
                            log.debug("找到变量名: {}", variableName);
                        }
                    }
                }
            }
	    }
	}
	
	/**
     * 递归获取预测节点列表
     * 
     * @param flowElement
     * @param params
     * @param visitedElements
     * @return
     */
    private List<UserTask> visiteElement(FlowElement flowElement, Map<String, Object> params,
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
        List<UserTask> nodes = new ArrayList<>();
        // UserTask是实际的审批节点，如果是UserTask就可以加入到预测的节点中
        if (flowElement instanceof UserTask) {
            UserTask item = (UserTask) flowElement;
            nodes.add(item);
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
