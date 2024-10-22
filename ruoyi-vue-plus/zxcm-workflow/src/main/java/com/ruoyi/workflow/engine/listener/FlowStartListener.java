package com.ruoyi.workflow.engine.listener;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

//流程开始事件
@Component
public class FlowStartListener implements ExecutionListener {
	@Override
	public void notify(DelegateExecution execution) {
		// TODO Auto-generated method stub
		//System.out.println("流程开始事件");
	}
}
