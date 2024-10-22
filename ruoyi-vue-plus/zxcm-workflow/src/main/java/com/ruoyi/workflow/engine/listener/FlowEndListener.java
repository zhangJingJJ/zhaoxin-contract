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
