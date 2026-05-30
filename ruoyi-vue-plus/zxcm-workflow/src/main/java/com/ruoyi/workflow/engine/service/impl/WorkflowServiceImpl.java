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
