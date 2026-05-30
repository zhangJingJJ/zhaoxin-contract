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

package com.ruoyi.workflow.engine.cmd;

import java.util.List;

import org.activiti.bpmn.model.FlowElement;
import org.activiti.bpmn.model.UserTask;
import org.activiti.engine.impl.bpmn.behavior.ParallelMultiInstanceBehavior;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.history.HistoryManager;
import org.activiti.engine.impl.identity.Authentication;
import org.activiti.engine.impl.interceptor.Command;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.activiti.engine.impl.persistence.entity.ExecutionEntityManager;
import org.activiti.engine.impl.persistence.entity.IdentityLinkEntityManager;
import org.activiti.engine.impl.persistence.entity.ProcessDefinitionEntity;
import org.activiti.engine.impl.persistence.entity.TaskEntity;
import org.activiti.engine.impl.persistence.entity.TaskEntityManager;
import org.activiti.engine.impl.util.ProcessDefinitionUtil;
import org.activiti.engine.repository.ProcessDefinition;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;

public class JumpAnyWhereCmd implements Command {
	private String taskId;
	private String targetNodeId;
	private String comment; // 跳转的说明

	public JumpAnyWhereCmd(String taskId, String targetNodeId, String comment) {
		this.taskId = taskId;
		this.targetNodeId = targetNodeId;
		String username = LoginHelper.getLoginUser().getNickName();
		this.comment = "【由" + username + "驳回】" + comment;
	}
	
	public JumpAnyWhereCmd(String taskId, String targetNodeId) {
		this.taskId = taskId;
		this.targetNodeId = targetNodeId;
		this.comment = "";
	}

	public Object execute(CommandContext commandContext) {
		// 获取任务实例管理类
		TaskEntityManager taskEntityManager = commandContext.getTaskEntityManager();
		// 获取当前任务实例
		TaskEntity currentTask = taskEntityManager.findById(taskId);
		
		ExecutionEntity execution = currentTask.getExecution();
		// 判断当前是否是多实例的子流程，需要获取根execution;
		if(!execution.getParentId().equals( currentTask.getProcessInstanceId())) {
			//这个是多实例驳回
			execution = execution.getParent();
			execution.removeVariable("nrOfInstances");
			execution.removeVariable("nrOfActiveInstances");
			execution.removeVariable("nrOfCompletedInstances");
			execution.removeVariable("loopCounter");
		}

		String processDefinitionId = execution.getProcessDefinitionId();

		org.activiti.bpmn.model.Process process = ProcessDefinitionUtil.getProcess(processDefinitionId);
		FlowElement targetFlowElement = process.getFlowElement(targetNodeId);

		// 删除任务
		 // 获取历史管理
        HistoryManager historyManager = commandContext.getHistoryManager();
        
		List<TaskEntity> taskList = taskEntityManager
				.findTasksByProcessInstanceId(execution.getProcessInstanceId());
		IdentityLinkEntityManager identityLinkEntityManager = commandContext.getIdentityLinkEntityManager();
		for (TaskEntity taskEntity1 : taskList) {
			// taskEntity1.fireEvent(TaskListener.EVENTNAME_COMPLETE);
			
			 // 通知当前活动结束(更新act_hi_actinst)
	        historyManager.recordActivityEnd(taskEntity1.getExecution(), comment);
	        // 通知任务节点结束(更新act_hi_taskinst)
	        historyManager.recordTaskEnd(taskEntity1.getId(), comment);
	        identityLinkEntityManager.deleteIdentityLinksByTaskId(taskEntity1.getId());
	        
	        taskEntityManager.delete(taskEntity1.getId());
			//taskEntityManager.deleteTask(taskEntity1.getId(), "任务跳转", false);
		}

		// 删除 execution(多实例场景)
		ExecutionEntityManager executionEntityManager = Context.getCommandContext().getExecutionEntityManager();
	
		executionEntityManager.deleteChildExecutions(execution, "流程跳转", false);
		execution.setMultiInstanceRoot(false);
		executionEntityManager.update(execution);
		
		identityLinkEntityManager.deleteIdentityLinksByTaskId(taskId);

		// 向operations中压入继续流程的操作类
		 if (targetFlowElement instanceof UserTask) {
	            UserTask userTask = (UserTask) targetFlowElement;
	            if (userTask.getBehavior() instanceof ParallelMultiInstanceBehavior) {
	                ParallelMultiInstanceBehavior behavior = (ParallelMultiInstanceBehavior) userTask.getBehavior();
	                if (behavior != null && behavior.getCollectionExpression() != null) {
	                	//behavior.execute(parentExecutionEntity);  后续完善，目前有点问题。
	                	throw new ServiceException("流程不能驳回到会签任务，请驳回到会签的上一个任务");
	                }
	            }
	        }
		 execution.setCurrentFlowElement(targetFlowElement);
		 commandContext.getAgenda().planContinueProcessOperation(execution);
		return null;
	}
}
