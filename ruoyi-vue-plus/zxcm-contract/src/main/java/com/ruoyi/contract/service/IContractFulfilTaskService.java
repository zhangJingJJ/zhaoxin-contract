package com.ruoyi.contract.service;

import java.text.ParseException;
import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.model.Node;
import com.ruoyi.contract.model.Task;

/**
 * 履约任务Service接口
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
public interface IContractFulfilTaskService {

    /**
     * 查询履约任务
     */
    ContractFulfilTaskVo queryById(Long id);

    /**
     * 查询履约任务列表
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyPageList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询履约任务列表
     */
    List<ContractFulfilTaskVo> queryList(ContractFulfilTaskBo bo);

    /**
     * 查询合同下的全部任务
     */
    List<ContractFulfilTask> getTaskByContract(Long contractId);

    /**
     * 查询待发起预警提醒的任务
     */
    List<ContractFulfilTask> getNeedRemindTask();

    /**
     * 查询待发起超期提醒的任务
     * 
     * @throws ParseException
     */
    List<ContractFulfilTask> getNeedRemindExpireTask() throws ParseException;

    /**
     * 更新消息发送状态
     */
    void updateWarnFlag(ContractFulfilTask task);

    /**
     * 修改履约任务
     */
    Boolean insertByBo(ContractFulfilTaskBo bo);

    /**
     * 修改履约任务
     */
    Boolean updateByBo(ContractFulfilTaskBo bo);

    /**
     * 校验并批量删除履约任务信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 查询我的待办任务
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyTodoPageList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询我的已完成的任务
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyDonePageList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 选择履约模板
     * 
     * @return
     *
     */
    List<Node> selectTemplate(Long contractId, Long templateId);

    /**
     * 更新node数据
     */
    Node updateNode(Long contractId, Node node);

    /**
     * 更新task数据
     */
    Task updateTask(Long contractId, Task task);

    /**
     * 通过contractId,构建taskJSON
     */
    List<Node> getJsonNodeByContractId(Long contractId);

    /**
     * 转为预创建
     */
    ContractFulfilTask statusToPre(ContractFulfilTask task);

    /**
     * 转为未完成
     */
    ContractFulfilTask statusToUndo(ContractFulfilTask task);

    /**
     * 转为已完成
     */
    ContractFulfilTask statusToDone(ContractFulfilTask task);

    /**
     * 转为已关闭
     */
    ContractFulfilTask statusToClose(ContractFulfilTask task);

    /**
     * 转为挂起
     */
    ContractFulfilTask statusToSuspend(ContractFulfilTask task);

    /**
     * 完成节点
     */
    Node completeNode(Long nodeId);

    /**
     * 任务移交
     */
    void changeAssignee(Long taskId, List<String> taskExecuter);

    /**
     * 任务完成
     */
    void completeTask(Long taskId);

    /**
     * 查询我管理合同下的计划
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyContractToDoPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询我的已完成的计划
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyContractDonePlanList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询我管理的任务
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyContractPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询我部门下管理的任务
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyDeptContractPlanList(ContractFulfilTaskBo bo, PageQuery pageQuery);

    /**
     * 查询我部门下管理的任务
     */
    TableDataInfo<ContractFulfilTaskVo> queryMyDeptTaskList(ContractFulfilTaskBo bo, PageQuery pageQuery);
}
