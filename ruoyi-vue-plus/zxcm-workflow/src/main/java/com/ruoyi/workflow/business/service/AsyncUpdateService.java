package com.ruoyi.workflow.business.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.activiti.engine.TaskService;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.Task;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysRoleMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.workflow.engine.service.IProcessService;

@Service
public class AsyncUpdateService {
	
	@Autowired
	private ContractAuditFormMapper contractAuditFormMapper;
	@Autowired
	private TaskService taskService;
	@Autowired
	private ContractChangeFormMapper contractChangeFormMapper;
	@Autowired
	private SysUserMapper sysUserMapper;
	@Autowired
	private SysRoleMapper sysRoleMapper;
	
	/**
	 * 更新审批单的待办任务和待办人信息
	 */
	public void updateAuditTaskInfo(List<org.activiti.engine.task.Task> tasks) {
		LambdaQueryWrapper<ContractAuditForm> search = new LambdaQueryWrapper<ContractAuditForm>();
		search.eq(ContractAuditForm::getInstanceId, tasks.get(0).getProcessInstanceId());
		ContractAuditForm form = this.contractAuditFormMapper.selectOne(search);
		
		if(form ==null || StringUtils.isEmpty(form.getInstanceId())) {
			return;
		}

		// 无论是否有多个任务都只获取一个任务信息
		List<String> currentTasks = tasks.stream().map(Task::getName).collect(Collectors.toList());
		String taskNames = "";
		if(currentTasks.size()>0){
			taskNames = currentTasks.get(0);
		}
		form.setCurrentTask(taskNames);
		form.setCurrentAssignee(this.getTaskCandidate(tasks));
		this.contractAuditFormMapper.updateById(form);
	}

	/**
	 * 变更单的待办任务和待办人信息
	 * 
	 * @param instanceId
	 */
	public void updateChangeTaskInfo(List<org.activiti.engine.task.Task> tasks) {
		LambdaQueryWrapper<ContractChangeForm> search = new LambdaQueryWrapper<ContractChangeForm>();
		search.eq(ContractChangeForm::getInstanceId, tasks.get(0).getProcessInstanceId());
		ContractChangeForm form = this.contractChangeFormMapper.selectOne(search);
		if(form ==null || StringUtils.isEmpty(form.getInstanceId())) {
			return;
		}

		// 无论是否有多个任务都只获取一个任务信息
		List<String> currentTasks = tasks.stream().map(Task::getName).collect(Collectors.toList());
		String taskNames = "";
		if(currentTasks.size()>0){
			taskNames = currentTasks.get(0);
		}
		form.setCurrentTask(taskNames);
		form.setCurrentAssignee(this.getTaskCandidate(tasks));
		this.contractChangeFormMapper.updateById(form);
	}
	

	private String getTaskCandidate(List<Task> tasks) {
		List<String> userNames = new ArrayList<String>();
		List<String> groupNames = new ArrayList<String>();

		for (Task task : tasks) {
			if(StringUtils.isNotEmpty(task.getAssignee())) {
				SysUser user = sysUserMapper.selectUserByUserName(task.getAssignee());
				userNames.add(user.getNickName());
			} else {
				List identityLinkList = taskService.getIdentityLinksForTask(task.getId());
				if (identityLinkList != null && identityLinkList.size() > 0) {
					for (Iterator iterator = identityLinkList.iterator(); iterator.hasNext();) {
						IdentityLink identityLink = (IdentityLink) iterator.next();
						if (identityLink.getUserId() != null) {
							SysUser user = sysUserMapper.selectUserByUserName(identityLink.getUserId());
							if (user != null)
								userNames.add(user.getNickName());
						}
						if (identityLink.getGroupId() != null) {
							LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<SysRole>();
							wrapper.eq(SysRole::getRoleKey, identityLink.getGroupId());

							SysRole role = sysRoleMapper.selectOne(wrapper);
							groupNames.add(role.getRoleName());
						}
					}
				} 
			}
		}

		if (userNames.size() > 0) {
			return StringUtils.join(userNames, ",");
		} else if (groupNames.size() > 0) {
			return "【角色】" + StringUtils.join(groupNames, ",");
		} else {
			return "";
		}
	}
}
