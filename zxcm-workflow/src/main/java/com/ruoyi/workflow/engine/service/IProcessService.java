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

package com.ruoyi.workflow.engine.service;

import java.util.List;
import java.util.Map;

import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Comment;
import org.activiti.engine.task.Task;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.workflow.engine.entity.HistoricActivity;
import com.ruoyi.workflow.engine.entity.MyApplyVo;
import com.ruoyi.workflow.engine.entity.TaskComment;
import com.ruoyi.workflow.engine.entity.TaskVo;

public interface IProcessService {

    /**
     * 提交申请
     */
	ProcessInstance submitApply(Long businessId, String key, String title, String businessNo, String contractCode, String flowType) throws Exception;

	ProcessInstance submitApply(Long businessId, String key, String title, String businessNo, String contractCode, String flowType, Map<String, Object> variables) throws Exception;

    /**
     * 填充流程相关字段
     */
    <T> Map<String,String> richProcessField(T entity) throws Exception;
    
    /**
     * 通过instanceId查询流程记录
     */
    List<TaskComment> selectHistoryByInstanceId(String instanceId);

    /**
     * 查询审批历史列表
     */
    List<HistoricActivity> selectHistoryList(HistoricActivity historicActivity);

    /**
     * 我的待办
     */
    TableDataInfo findTodoTasks(TaskVo taskVo);

    /**
     * 我的已办
     */
    TableDataInfo findDoneTasks(TaskVo taskVo);
    
    /**
     * 我发起的流程
     */
    TableDataInfo findTaskApplyedByMe(MyApplyVo myApplyVo);

    /**
     * 办理任务
     */
    void complete(String taskId, String instanceId, String variables);

    /**
     * 转办任务
     */
    void delegate(String taskId, String fromUser, String delegateToUser);

    void cancelApply(String instanceId, String deleteReason);

    /**
     * 激活/挂起流程实例
     */
    void suspendOrActiveApply(String instanceId, String suspendState);

	void auditFail(String taskId, String instanceId, String variablesStr);

	void changeFormInfo(List<Task> tasks);

}
