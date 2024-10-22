package com.ruoyi.workflow.engine.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.service.WorkflowService;
import com.ruoyi.workflow.engine.entity.TaskVo;
import com.ruoyi.workflow.engine.service.IProcessService;
@Service
public class WorkflowServiceImpl implements WorkflowService{
    @Autowired
    private IProcessService processService;
    
    @Override
    public long getMyTodoCount() {
        TaskVo task = new TaskVo();
        task.setApplyUserTask(false);
        task.setPageNum(1);
        task.setPageSize(10);
        List<String> searchFlow = new ArrayList<String>();
        searchFlow.add("audit");
        searchFlow.add("change");
        searchFlow.add("stamp");
        searchFlow.add("stampChange");
        task.setSearchFlow(searchFlow);
        TableDataInfo info = processService.findTodoTasks(task);
        return info.getTotal();
    }

    @Override
    public long getMyEditCount() {
        TaskVo task = new TaskVo();
        task.setApplyUserTask(true);
        List<String> searchFlow = new ArrayList<String>();
        searchFlow.add("audit");
        searchFlow.add("change");
        searchFlow.add("stamp");
        searchFlow.add("stampChange");
        task.setSearchFlow(searchFlow);
        task.setPageNum(1);
        task.setPageSize(10);
        TableDataInfo info = processService.findTodoTasks(task);
        return info.getTotal();
    }

}
