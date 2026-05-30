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

package com.ruoyi.workflow.engine.listener;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.TaskListener;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.IdentityLink;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.notify.handle.enums.SendMsgTypeEnum;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.workflow.business.service.AsyncUpdateService;
import com.ruoyi.workflow.business.service.FlowAuditService;
import com.ruoyi.workflow.engine.service.impl.ProcessServiceImpl;

import cn.dev33.satoken.stp.StpUtil;
@Component
public class UserTaskListener implements TaskListener {
	@Autowired
	private PushNotifyUtil pushNotifyUtil;
	@Autowired
	private ISysUserService sysUserService;
	@Autowired
	private AsyncUpdateService asyncUpdateService;
	@Autowired
	private ISysConfigService sysConfigService;
    @Autowired
    private SysUserMapper userMapper;

	@Override
	public void notify(DelegateTask delegateTask) {
		String eventName = delegateTask.getEventName();
		String assignee = delegateTask.getAssignee();
		Set<IdentityLink> candidates = delegateTask.getCandidates();
		String businessNo = delegateTask.getVariable(ProcessServiceImpl.BUSINESS_NO).toString();
		String type = delegateTask.getVariable(ProcessServiceImpl.FLOW_TYPE).toString();
		String instanceId = delegateTask.getProcessInstanceId();
		String contractName = delegateTask.getVariable(ProcessServiceImpl.CONTRACT_NAME).toString();
		String contractId = delegateTask.getVariable(ProcessServiceImpl.CONTRACT_ID).toString();
		Object pass = delegateTask.getVariable("pass");
		
		//状态是创建，并且流程没有失败就发送消息
		//同时更新待办人信息
		if (eventName.equals(TaskListener.EVENTNAME_CREATE) && !(pass != null && pass.toString().equals("false"))) {
			//任务创建会经过这里，这里判断assignee和candidates,哪个有数据就通知哪一个。
			if(StringUtils.isNotEmpty(assignee)) {
				sendNotify(delegateTask.getName(), assignee, type, contractName, contractId);
			}else if(candidates.size()>0) {
				//没有assignee才执行候选人逻辑
				for(IdentityLink link:candidates) {
					if(StringUtils.isNotEmpty(link.getUserId())) {
						sendNotify(delegateTask.getName(), link.getUserId(), type, contractName, contractId);
					}
					if(StringUtils.isNotEmpty(link.getGroupId())) {
						List<SysUser> list = userMapper.selectUserListByRoleKey(link.getGroupId(), LoginHelper.getTenantId());
						for (SysUser u:list) {
							sendNotify(delegateTask.getName(), u.getUserName(), type, contractName, contractId);
						}
					}
				}
			}		
		}

		//变更任务
//		if (eventName.equals(TaskListener.EVENTNAME_ASSIGNMENT)) {
//			//转办会经过这里，可以在这里通知转办人处理任务
//			if(StringUtils.isNotEmpty(assignee)) {
//				sendNotify(assignee, type, contractName);
//			}
//		}
	}

	public void sendNotify(String taskName, String assignee, String type, String contractName, String contractId) {
		SysUser user = sysUserService.selectUserByUserName(assignee);
		if(user == null) {
			throw new ServiceException("流程设置有误，用户账号"+assignee+"不存在");
		}
		
		String drafterTaskName = sysConfigService.selectConfigByKey("sys.workflow.drafterTask");
		if (taskName.contains(drafterTaskName)) {
		    //当前登录人与推送人一致则不推送
		    if(!LoginHelper.getLoginUser().getUserId().equals(user.getUserId())) {
		        Map<String,String> map = new HashMap<String,String>();
	            map.put("contractName", contractName);
	            map.put("objId", contractId);
	            pushNotifyUtil.sendMessage("CONTRACT_SELF_EDIT", map, ""+user.getUserId());
	            //SMS TODO
	            pushNotifyUtil.sendMessage("CONTRACT_SELF_EDIT_SMS", map, ""+user.getUserId());
		    }		
			
		} else if(type.equals("audit")) {
			Map<String,String> map = new HashMap<String,String>();
			map.put("contractName", contractName);
			map.put("objId", contractId);
			pushNotifyUtil.sendMessage("CONTRACT_BEING_APPROVE", map, ""+user.getUserId());
			//SMS TODO
			pushNotifyUtil.sendMessage("CONTRACT_BEING_APPROVE_SMS", map, ""+user.getUserId());
		} else if (type.equals("change")) {
			Map<String,String> map = new HashMap<String,String>();
			map.put("contractName", contractName);
			map.put("objId", contractId);
			pushNotifyUtil.sendMessage("CONTRACT_CHANGE_BEING_APPROVE", map, ""+user.getUserId());
			//SMS TODO
			pushNotifyUtil.sendMessage("CONTRACT_CHANGE_BEING_APPROVE_SMS", map, ""+user.getUserId());
		} else if (type.equals("stamp")) {
			Map<String,String> map = new HashMap<String,String>();
			map.put("contractName", contractName);
			map.put("objId", contractId);
			pushNotifyUtil.sendMessage("CONTRACT_STAMP_AUDIT", map, ""+user.getUserId());
			//SMS TODO
			pushNotifyUtil.sendMessage("CONTRACT_STAMP_AUDIT_SMS", map, ""+user.getUserId());
		}
	}
}
