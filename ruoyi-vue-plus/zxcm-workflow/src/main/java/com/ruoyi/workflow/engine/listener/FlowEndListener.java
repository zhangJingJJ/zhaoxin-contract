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

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.workflow.business.service.FlowAuditService;
import com.ruoyi.workflow.engine.service.impl.ProcessServiceImpl;

//流程结束任务
@Component
public class FlowEndListener implements ExecutionListener {
	@Autowired
	private FlowAuditService flowAuditService;
	
	@Override
	public void notify(DelegateExecution execution) {
		
		String type = execution.getVariable(ProcessServiceImpl.FLOW_TYPE).toString();
		String pass = execution.getVariable("pass").toString();
		String instanceId = execution.getProcessInstanceId();
		if(pass.equals("true")) {
			flowAuditService.auditSuccess(type, instanceId);
		}
	}
}
