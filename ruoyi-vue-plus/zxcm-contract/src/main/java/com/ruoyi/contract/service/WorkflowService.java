package com.ruoyi.contract.service;

public interface WorkflowService {
    /**
     * 查询我的待办任务数量
     * @return
     */
    long getMyTodoCount();
    /**
     * 查询我修订的任务数量
     * @return
     */
    long getMyEditCount();
}
