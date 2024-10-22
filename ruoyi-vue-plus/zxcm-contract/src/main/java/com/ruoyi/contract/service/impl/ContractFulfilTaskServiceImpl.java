package com.ruoyi.contract.service.impl;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.CurrentOverdueRemind;
import com.ruoyi.conf.domain.vo.ConfFulfilTemplateVo;
import com.ruoyi.conf.service.IConfFulfilTemplateService;
import com.ruoyi.conf.service.IConfOverdueRemindService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractFulfilTaskMessage;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMessageMapper;
import com.ruoyi.contract.model.Node;
import com.ruoyi.contract.model.Task;
import com.ruoyi.contract.service.IContractFulfilTaskMessageService;
import com.ruoyi.contract.service.IContractFulfilTaskService;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.notify.util.PushNotifyUtil;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 履约任务Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
@RequiredArgsConstructor
@Service
public class ContractFulfilTaskServiceImpl implements IContractFulfilTaskService {

    private final ContractFulfilTaskMapper baseMapper;
    private final ContractDraftMapper contractDraftMapper;
    @Autowired
    private IConfFulfilTemplateService confFulfilTemplateService;
    @Autowired
    private IConfOverdueRemindService confOverdueRemindService;
    @Autowired
    private ContractFulfilTaskMessageMapper contractFulfilTaskMessageMapper;
    @Autowired
    private IContractFulfilTaskMessageService icontractFulfilTaskMessageService;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;

    public static final Long STATUS_UNDO = 1L; // 未完成
    public static final Long STATUS_PRE = 0L; // 预创建
    public static final Long STATUS_DONE = 2L; // 已完成
    public static final Long STATUS_CLOSE = 3L; // 已关闭
    public static final Long STATUS_SUSPEND = 4L; // 已挂起

    /**
     * 查询履约任务
     */
    @Override
    public ContractFulfilTaskVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询我的任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyPageList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractFulfilTask> lqw = buildQueryWrapper(bo);
        lqw.eq(ContractFulfilTask::getAssigneeUserId, LoginHelper.getUserId());
        Page<ContractFulfilTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    /**
     * 查询我部门下管理的任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyDeptTaskList(ContractFulfilTaskBo bo,
        PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>().eq("task.type", "task")
            .isNotNull("task.deadline")
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName())
            //.in("task.task_status", STATUS_UNDO)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq(StringUtils.isNotEmpty(bo.getInOutCash()), "task.in_out_cash", bo.getInOutCash())
            .eq(bo.getTaskStatus() != null, "task.task_status", bo.getTaskStatus())
            .like(StringUtils.isNotEmpty(bo.getPartner()), "contract.partner_names", bo.getPartner());

        if (StringUtils.isNotBlank(bo.getKeyword())) {
            queryWrapper.and(wrapper -> {
                wrapper.like("contract.contract_name", bo.getKeyword()).or().like("contract.contract_code",
                    bo.getKeyword());
            });
        }
        queryWrapper.orderByAsc("task.deadline");

        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContractWithTaskPermission(pageQuery.build(), queryWrapper);

        for (ContractFulfilTaskVo vo : result.getRecords()) {
            CurrentOverdueRemind remind = confOverdueRemindService.getCurrentTimeWithLevel(0l, vo.getDeadline());
            if (remind != null) {
                vo.setWarnColor(remind.getOverColor());
                vo.setWarnLevel(remind.getOverlevel());
            }
        }
        return TableDataInfo.build(result);
    }
    
    /**
     * 查询我部门下管理的任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyDeptContractPlanList(ContractFulfilTaskBo bo,
        PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>().eq("task.type", "task")
            .isNotNull("task.deadline")
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName())
            //.in("task.task_status", STATUS_UNDO)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq(StringUtils.isNotEmpty(bo.getInOutCash()), "task.in_out_cash", bo.getInOutCash())
            .eq(bo.getTaskStatus() != null, "task.task_status", bo.getTaskStatus())
            .like(StringUtils.isNotEmpty(bo.getPartner()), "contract.partner_names", bo.getPartner());

        if (StringUtils.isNotBlank(bo.getKeyword())) {
            queryWrapper.and(wrapper -> {
                wrapper.like("contract.contract_name", bo.getKeyword()).or().like("contract.contract_code",
                    bo.getKeyword());
            });
        }
        queryWrapper.orderByAsc("task.deadline");

        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContractWithContractPermission(pageQuery.build(), queryWrapper);

        for (ContractFulfilTaskVo vo : result.getRecords()) {
            CurrentOverdueRemind remind = confOverdueRemindService.getCurrentTimeWithLevel(0l, vo.getDeadline());
            if (remind != null) {
                vo.setWarnColor(remind.getOverColor());
                vo.setWarnLevel(remind.getOverlevel());
            }
        }
        return TableDataInfo.build(result);
    }
    
    /**
     * 查询我管理的任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyContractPlanList(ContractFulfilTaskBo bo,
        PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>().eq("task.type", "task")
            .isNotNull("task.deadline")
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName())
            //.in("task.task_status", STATUS_UNDO)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq(StringUtils.isNotEmpty(bo.getInOutCash()), "task.in_out_cash", bo.getInOutCash())
            .eq("contract.contract_charge_id", LoginHelper.getLoginUser().getUserId())
            .eq(bo.getTaskStatus() != null, "task.task_status", bo.getTaskStatus())
            .like(StringUtils.isNotEmpty(bo.getPartner()), "contract.partner_names", bo.getPartner());

        if (StringUtils.isNotBlank(bo.getKeyword())) {
            queryWrapper.and(wrapper -> {
                wrapper.like("contract.contract_name", bo.getKeyword()).or().like("contract.contract_code",
                    bo.getKeyword());
            });
        }
        queryWrapper.orderByAsc("task.deadline");

        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContract(pageQuery.build(), queryWrapper);

        for (ContractFulfilTaskVo vo : result.getRecords()) {
            CurrentOverdueRemind remind = confOverdueRemindService.getCurrentTimeWithLevel(0l, vo.getDeadline());
            if (remind != null) {
                vo.setWarnColor(remind.getOverColor());
                vo.setWarnLevel(remind.getOverlevel());
            }
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询我管理合同下的计划
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyContractToDoPlanList(ContractFulfilTaskBo bo,
        PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>().eq("task.type", "task")
            .isNotNull("task.deadline")
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName()).eq("task.task_status", STATUS_UNDO)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq(StringUtils.isNotEmpty(bo.getInOutCash()), "task.in_out_cash", bo.getInOutCash())
            .like(StringUtils.isNotEmpty(bo.getPartner()), "contract.partner_names", bo.getPartner());

        if (StringUtils.isNotBlank(bo.getKeyword())) {
            queryWrapper.and(wrapper -> {
                wrapper.like("contract.contract_name", bo.getKeyword()).or().like("contract.contract_code",
                    bo.getKeyword());
            });
        }
        queryWrapper.orderByAsc("task.deadline");

        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContractWithContractPermission(pageQuery.build(), queryWrapper);

        for (ContractFulfilTaskVo vo : result.getRecords()) {
            CurrentOverdueRemind remind = confOverdueRemindService.getCurrentTimeWithLevel(0l, vo.getDeadline());
            if (remind != null) {
                vo.setWarnColor(remind.getOverColor());
                vo.setWarnLevel(remind.getOverlevel());
            }
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询我的已完成的计划
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyContractDonePlanList(ContractFulfilTaskBo bo,
        PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>().eq("task.type", "task")
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName()).eq("task.task_status", STATUS_DONE)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq(StringUtils.isNotEmpty(bo.getInOutCash()), "task.in_out_cash", bo.getInOutCash())
            .like(StringUtils.isNotEmpty(bo.getPartner()), "contract.partner_names", bo.getPartner())
            .orderByDesc("task.done_time");
        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContractWithContractPermission(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    /**
     * 查询我的待办任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyTodoPageList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>()
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName()).eq("task.task_status", STATUS_UNDO)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq("task.assignee_user_id", LoginHelper.getUserId()).isNotNull("task.deadline").eq("task.type", "task")
            .orderByAsc("task.deadline");

        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContract(pageQuery.build(), queryWrapper);

        for (ContractFulfilTaskVo vo : result.getRecords()) {

            CurrentOverdueRemind remind =
                confOverdueRemindService.getCurrentTimeWithLevel(vo.getTaskType(), vo.getDeadline());
            if (remind != null) {
                vo.setWarnLevel(remind.getOverlevel());
                vo.setWarnColor(remind.getOverColor());
            }
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询我的已完成的任务
     */
    @Override
    public TableDataInfo<ContractFulfilTaskVo> queryMyDonePageList(ContractFulfilTaskBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractFulfilTask> queryWrapper = new QueryWrapper<ContractFulfilTask>()
            .eq(StringUtils.isNotEmpty(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotEmpty(bo.getName()), "task.name", bo.getName()).eq("task.task_status", STATUS_DONE)
            .like(StringUtils.isNotBlank(bo.getContractName()), "contract.contract_name", bo.getContractName())
            .eq(StringUtils.isNotBlank(bo.getContractCode()), "contract.contract_code", bo.getContractCode())
            .eq("task.assignee_user_id", LoginHelper.getUserId())
            .eq("task.type", "task")
            .orderByDesc("task.done_time");
        Page<ContractFulfilTaskVo> result = baseMapper.getListJoinContract(pageQuery.build(), queryWrapper);
        return TableDataInfo.build(result);
    }

    /**
     * 查询履约任务列表
     */
    @Override
    public List<ContractFulfilTaskVo> queryList(ContractFulfilTaskBo bo) {
        LambdaQueryWrapper<ContractFulfilTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractFulfilTask> buildQueryWrapper(ContractFulfilTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractFulfilTask> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), ContractFulfilTask::getName, bo.getName());
        lqw.eq(bo.getContractId() != null, ContractFulfilTask::getContractId, bo.getContractId());
        lqw.eq(bo.getPreTaskId() != null, ContractFulfilTask::getPreTaskId, bo.getPreTaskId());
        lqw.eq(bo.getDeadline() != null, ContractFulfilTask::getDeadline, bo.getDeadline());
        lqw.eq(StringUtils.isNotBlank(bo.getInOutCash()), ContractFulfilTask::getInOutCash, bo.getInOutCash());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskOrder()), ContractFulfilTask::getTaskOrder, bo.getTaskOrder());
        lqw.eq(bo.getWarnDate() != null, ContractFulfilTask::getWarnDate, bo.getWarnDate());
        lqw.eq(StringUtils.isNotBlank(bo.getAssignee()), ContractFulfilTask::getAssignee, bo.getAssignee());
        lqw.eq(bo.getAssigneeUserId() != null, ContractFulfilTask::getAssigneeUserId, bo.getAssigneeUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractFulfilTask::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractFulfilTask::getTenantId, bo.getTenantId());
        lqw.eq(bo.getAttachment() != null, ContractFulfilTask::getAttachment, bo.getAttachment());
        lqw.eq(bo.getAttachmentStatus() != null, ContractFulfilTask::getAttachmentStatus, bo.getAttachmentStatus());
        lqw.eq(bo.getAmount() != null, ContractFulfilTask::getAmount, bo.getAmount());
        lqw.eq(bo.getTaskStatus() != null, ContractFulfilTask::getTaskStatus, bo.getTaskStatus());
        lqw.eq(bo.getTaskType() != null, ContractFulfilTask::getTaskType, bo.getTaskType());
        lqw.orderByDesc(ContractFulfilTask::getUpdateTime);
        return lqw;
    }

    /**
     * 新增履约任务
     */
    @Override
    public Boolean insertByBo(ContractFulfilTaskBo bo) {
        ContractFulfilTask add = BeanUtil.toBean(bo, ContractFulfilTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改履约任务
     */
    @Override
    public Boolean updateByBo(ContractFulfilTaskBo bo) {
        ContractFulfilTask update = BeanUtil.toBean(bo, ContractFulfilTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractFulfilTask entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除履约任务
     */
    @Override
    @Transactional
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {

            List<ContractFulfilTask> tasks = this.baseMapper.selectBatchIds(ids);
            for (ContractFulfilTask task : tasks) {

                if (!this.canDelete(task)) {
                    throw new ServiceException("执行中的任务不允许删除");
                }
                if (task.getType().equals("node")) {
                    // 如果有已完成的不允许删除
                    LambdaQueryWrapper<ContractFulfilTask> lqw = Wrappers.lambdaQuery();
                    lqw.eq(ContractFulfilTask::getTaskStatus, STATUS_DONE);
                    lqw.in(ContractFulfilTask::getNodeId, ids);
                    Long num = this.baseMapper.selectCount(lqw);
                    if (num > 0) {
                        throw new ServiceException("该节点下有已完成的任务，不允许删除");
                    }

                    // 如果有已挂起的不允许删除
                    lqw = Wrappers.lambdaQuery();
                    lqw.eq(ContractFulfilTask::getTaskStatus, STATUS_SUSPEND);
                    lqw.in(ContractFulfilTask::getNodeId, ids);
                    num = this.baseMapper.selectCount(lqw);
                    if (num > 0) {
                        throw new ServiceException("该节点下有已挂起的任务，不允许删除");
                    }

                    // 如果有已关闭的不允许删除
                    lqw = Wrappers.lambdaQuery();
                    lqw.eq(ContractFulfilTask::getTaskStatus, STATUS_CLOSE);
                    lqw.in(ContractFulfilTask::getNodeId, ids);
                    num = this.baseMapper.selectCount(lqw);
                    if (num > 0) {
                        throw new ServiceException("该节点下有已关闭的任务，不允许删除");
                    }
                }
            }
        }

        // 删除当前节点
        this.baseMapper.deleteBatchIds(ids);
        // 删除子节点
        this.baseMapper.delete(new LambdaUpdateWrapper<ContractFulfilTask>().in(ContractFulfilTask::getNodeId, ids));
        return true;
    }

    /**
     * 选择履约模板
     */
    @Override
    @Transactional
    public List<Node> selectTemplate(Long contractId, Long templateId) {
        if (contractId == null) {
            throw new ServiceException("合同id不能为空");
        }
        taskChangeValidate(contractId);

        List<ContractFulfilTask> tasks = this.getTaskByContract(contractId);
        for (ContractFulfilTask task : tasks) {
            if (!this.canDelete(task)) {
                throw new ServiceException("选择履约范例失败：旧任务已经执行，执行中的任务不能删除。");
            }
        }
        List<Long> ids = tasks.stream().map(ContractFulfilTask::getId).collect(Collectors.toList());
        if (ids.size() > 0) {
            this.baseMapper.deleteBatchIds(ids);
        }

        // 解析新的数据，创建任务,任务状态为预建
        ConfFulfilTemplateVo template = confFulfilTemplateService.queryById(templateId);
        List<Node> nodes = JsonUtil.getJsonToList(template.getJson(), Node.class);
        for (Node node : nodes) {
            ContractFulfilTask nodeTask = this.nodeToContractFulfilTask(contractId, node);
            this.baseMapper.insert(nodeTask);
            node.setTaskId(nodeTask.getId());

            if (node.getChildren() != null) {
                for (Task task : node.getChildren()) {
                    ContractFulfilTask taskTask = this.taskToContractFulfilTask(contractId, task, nodeTask.getId());
                    task.setNodeId(taskTask.getNodeId());
                    this.baseMapper.insert(taskTask);
                    task.setTaskId(taskTask.getId());
                }
            }
        }
        return nodes;
    }

    private void taskChangeValidate(Long contractId) {
        ContractDraft draft = this.contractDraftMapper.selectById(contractId);
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getIndex())) {
            throw new ServiceException("该合同已经中止不能管理任务");
        }
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.done.getIndex())) {
            throw new ServiceException("该合同已结束不能管理任务");
        }
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.canceled.getIndex())) {
            throw new ServiceException("该合同已作废不能管理任务");
        }
    }

    private boolean canDelete(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_UNDO) || task.getTaskStatus().equals(STATUS_PRE)) {
            return true;
        } else {
            return false;
        }
    }

    public ContractFulfilTask nodeToContractFulfilTask(Long contractId, Node node) {
        ContractDraft draft = contractDraftMapper.selectById(contractId);
        ContractFulfilTask entity = new ContractFulfilTask();
        entity.setId(node.getTaskId());
        entity.setName(node.getLabel());
        entity.setAmount(node.getAmount());
        if (node.getDeadline() != null) {
            entity.setDeadline(new Date(node.getDeadline()));
        }
        entity.setContractId(contractId);
        entity.setAttachment(0l);
        entity.setAttachmentStatus(0l);
        entity.setType("node");
        if (node.getStatus() != null) {
            entity.setTaskStatus(node.getStatus());
        } else {
            // 合同开始履约则设置undo，否则pre
            if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {
                entity.setTaskStatus(STATUS_UNDO);
                node.setStatus(STATUS_UNDO);
            } else {
                entity.setTaskStatus(STATUS_PRE);
                node.setStatus(STATUS_PRE);
            }
        }
        entity.setRemarks(JsonUtil.getObjectToString(node));
        return entity;
    }

    public ContractFulfilTask taskToContractFulfilTask(Long contractId, Task task, Long parentId) {
        ContractDraft draft = contractDraftMapper.selectById(contractId);
        ContractFulfilTask entity = new ContractFulfilTask();
        // fix oracle不能设置为null，以0代替
        if (task.getPreTaskId() == null) {
            entity.setPreTaskId(0l);
        } else {
            entity.setPreTaskId(task.getPreTaskId());
        }

        entity.setName(task.getLabel());
        entity.setContractId(contractId);
        entity.setId(task.getTaskId());
        entity.setTaskType(Long.valueOf(task.getTaskType()));
        entity.setInOutCash(task.getTaskType());
        entity.setAmount(task.getAmount());
        if (task.getDeadline() != null) {
            entity.setDeadline(new Date(task.getDeadline()));
        }
        entity.setNodeId(parentId);
        entity.setTaskDesc(task.getTaskRemarks());
        if (task.getStatus() != null) {
            entity.setTaskStatus(task.getStatus());
        } else {
            // 合同开始履约则设置undo，否则pre
            if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {
                entity.setTaskStatus(STATUS_UNDO);
                task.setStatus(STATUS_UNDO);
            } else {
                entity.setTaskStatus(STATUS_PRE);
                task.setStatus(STATUS_PRE);
            }
        }

        // 更新消息提醒时间
        if (task.getTaskRemind() != null && task.getTaskRemind() != 0 && task.getDeadline() != null) {
            Date endDate = DateUtils.getStepBeforeDay(new Date(task.getDeadline()), task.getTaskRemind());
            entity.setWarnDate(endDate);
        }

        if (task.getTaskExecutor() != null && task.getTaskExecutor().size() > 0) {
            entity.setAssigneeUserId(Long.valueOf(task.getTaskExecutor().get(task.getTaskExecutor().size() - 1)));
        }
        entity.setAttachment(task.isAttachment() ? 1L : 0l);
        entity.setAttachmentStatus(0l);
        entity.setType("task");
        entity.setRemarks(JsonUtil.getObjectToString(task));
        return entity;
    }

    @Override
    public List<ContractFulfilTask> getTaskByContract(Long contractId) {
        LambdaQueryWrapper<ContractFulfilTask> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractFulfilTask::getContractId, contractId);
        lqw.orderByAsc(ContractFulfilTask::getId);
        List<ContractFulfilTask> task = this.baseMapper.selectList(lqw);
        return task;
    }

    @Override
    @Transactional
    public Node updateNode(Long contractId, Node node) {

        ContractFulfilTask task = this.nodeToContractFulfilTask(contractId, node);
        taskChangeValidate(contractId);
        if (task.getId() == null) {
            this.baseMapper.insert(task);
            node.setTaskId(task.getId());
            return node;
        } else {
            ContractFulfilTask oldTask = this.baseMapper.selectById(task.getId());
            if (oldTask.getTaskStatus().equals(STATUS_DONE) || oldTask.getTaskStatus().equals(STATUS_SUSPEND)
                || oldTask.getTaskStatus().equals(STATUS_CLOSE)) {
                throw new ServiceException("该节点不允许修改");
            }

            this.baseMapper.updateById(task);
            return node;
        }
    }

    @Override
    @Transactional
    public Task updateTask(Long contractId, Task node) {
        ContractFulfilTask task = this.taskToContractFulfilTask(contractId, node, node.getNodeId());
        taskChangeValidate(contractId);
        task.setInOutCash(node.getTaskType());
        if (task.getNodeId() == null || task.getNodeId().equals(new Long(0l))) {
            throw new ServiceException("nodeId不能为空");
        }

        // 校验父节点
        ContractFulfilTaskVo parent = this.queryById(task.getNodeId());
        if (parent.getTaskStatus().equals(STATUS_DONE) || parent.getTaskStatus().equals(STATUS_SUSPEND)
            || parent.getTaskStatus().equals(STATUS_CLOSE)) {
            throw new ServiceException("该节点下的任务不可新增或修改");
        }

        if (task.getId() == null) {
            this.baseMapper.insert(task);
            node.setTaskId(task.getId());
            return node;
        } else {
            ContractFulfilTask oldTask = this.baseMapper.selectById(task.getId());
            if (oldTask.getTaskStatus().equals(STATUS_DONE) || oldTask.getTaskStatus().equals(STATUS_SUSPEND)
                || oldTask.getTaskStatus().equals(STATUS_CLOSE)) {
                throw new ServiceException("该任务不允许修改");
            }
            this.baseMapper.updateById(task);
            return node;
        }
    }

    @Override
    @Transactional
    public ContractFulfilTask statusToPre(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_UNDO) || task.getTaskStatus().equals(STATUS_SUSPEND)) {
            task.setTaskStatus(STATUS_PRE);
            this.baseMapper.updateById(task);
            return task;
        } else {
            throw new ServiceException("任务转为预创建状态失败");
        }
    }

    @Override
    @Transactional
    public ContractFulfilTask statusToUndo(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_PRE) || task.getTaskStatus().equals(STATUS_SUSPEND)) {
            task.setTaskStatus(STATUS_UNDO);
            this.baseMapper.updateById(task);
            return task;
        } else {
            throw new ServiceException("任务转换为未完成状态失败");
        }
    }

    @Override
    @Transactional
    public ContractFulfilTask statusToDone(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_UNDO)) {
            task.setTaskStatus(STATUS_DONE);
            task.setDoneTime(new Date());
            this.baseMapper.updateById(task);

            ContractDraft draft = contractDraftMapper.selectById(task.getContractId());

            // 通知合同负责人任务完成
            Map<String, String> map = new HashMap<String, String>();
            map.put("taskName", task.getName());
            map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
            pushNotifyUtil.sendMessage("CONTRACT_JOB_FINISH", map, draft.getContractChargeId());
            return task;
        } else {
            throw new ServiceException("完成任务失败");
        }
    }

    @Override
    @Transactional
    public ContractFulfilTask statusToClose(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_PRE) || task.getTaskStatus().equals(STATUS_UNDO)
            || task.getTaskStatus().equals(STATUS_SUSPEND)) {
            task.setTaskStatus(STATUS_CLOSE);
            task.setDoneTime(new Date());
            this.baseMapper.updateById(task);
            // 通知任务负责人
            Map<String, String> map = new HashMap<String, String>();
            map.put("taskName", task.getName());
            map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
            pushNotifyUtil.sendMessage("CONTRACT_JOB_CLOSE_DIRECTOR", map, "" + task.getAssigneeUserId());

            return task;
        } else {
            throw new ServiceException("关闭任务失败");
        }
    }

    @Override
    @Transactional
    public ContractFulfilTask statusToSuspend(ContractFulfilTask task) {
        if (task.getTaskStatus().equals(STATUS_PRE) || task.getTaskStatus().equals(STATUS_UNDO)) {
            task.setTaskStatus(STATUS_SUSPEND);
            this.baseMapper.updateById(task);

            // 通知任务负责人
            Map<String, String> map = new HashMap<String, String>();
            map.put("taskName", task.getName());
            map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
            pushNotifyUtil.sendMessage("CONTRACT_JOB_SUSPEND_DIRECTOR", map, "" + task.getAssigneeUserId());

            return task;
        } else {
            throw new ServiceException("挂起任务失败");
        }
    }

    @Override
    public List<Node> getJsonNodeByContractId(Long contractId) {
        List<Node> nodes = new ArrayList<Node>();
        List<ContractFulfilTask> tasks = this.getTaskByContract(contractId);

        for (ContractFulfilTask task : tasks) {
            if (task.getType().equals("node")) {
                Node node = JsonUtil.getJsonToBean(task.getRemarks(), Node.class);
                node.setTaskId(task.getId());
                node.setStatus(task.getTaskStatus());
                node.setId("" + task.getId());
                node.setDoneTime(task.getDoneTime());

                List<Task> childTasks = new ArrayList<Task>();
                for (ContractFulfilTask childTask : tasks) {
                    if (childTask.getType().equals("task") && task.getId().equals(childTask.getNodeId())) {
                        Task taskNode = JsonUtil.getJsonToBean(childTask.getRemarks(), Task.class);
                        taskNode.setTaskId(childTask.getId());
                        taskNode.setStatus(childTask.getTaskStatus());
                        taskNode.setNodeId(childTask.getNodeId());
                        taskNode.setDoneTime(childTask.getDoneTime());
                        childTasks.add(taskNode);
                    }
                }
                node.setChildren(childTasks);
                nodes.add(node);
            }
        }

        return nodes;
    }

    @Override
    public Node completeNode(Long nodeId) {

        // 校验当前node状态，为未完成状态
        ContractFulfilTask task = this.baseMapper.selectById(nodeId);
        if (!task.getTaskStatus().equals(STATUS_UNDO)) {
            throw new ServiceException("当前任务不是待完成状态");
        }
        // 当前节点必须是完善的节点
        if (task.getDeadline() == null) {
            throw new ServiceException("当前节点还是待完善状态，请先完善");
        }

        // 校验子任务状态，子任务必须是完成或者
        List<Long> statusList = new ArrayList<Long>();
        statusList.add(STATUS_PRE);
        statusList.add(STATUS_UNDO);
        statusList.add(STATUS_SUSPEND);
        Long count = this.baseMapper.selectCount(new LambdaUpdateWrapper<ContractFulfilTask>()
            .eq(ContractFulfilTask::getNodeId, nodeId).and(i -> i.in(ContractFulfilTask::getTaskStatus, statusList)));

        if (count > 0) {
            throw new ServiceException("当前节点下还有未完成的任务");
        }

        task.setTaskStatus(STATUS_DONE);
        task.setDoneTime(new Date());
        this.baseMapper.updateById(task);
        Node node = JsonUtil.getJsonToBean(task.getRemarks(), Node.class);
        node.setStatus(task.getTaskStatus());
        return node;
    }

    @Override
    @Transactional
    public void changeAssignee(Long taskId, List<String> taskExecuter) {
        ContractFulfilTask task = this.baseMapper.selectById(taskId);

        if (!task.getAssigneeUserId().equals(LoginHelper.getLoginUser().getUserId())) {
            throw new ServiceException("权限不足");
        }
        Long oldAssigneeUserId = task.getAssigneeUserId();

        Task taskNode = JsonUtil.getJsonToBean(task.getRemarks(), Task.class);
        taskNode.setTaskExecutor(taskExecuter);
        task.setAssigneeUserId(Long.valueOf(taskExecuter.get(taskExecuter.size() - 1)));
        task.setRemarks(JsonUtil.getObjectToString(taskNode));
        this.baseMapper.updateById(task);

        // 记录变更记录
        ContractFulfilTaskMessage message = new ContractFulfilTaskMessage();
        message.setTaskId(task.getId());
        message.setMessage(oldAssigneeUserId + "将任务移交给" + task.getAssigneeUserId());
        message.setType(3L);
        contractFulfilTaskMessageMapper.insert(message);

        // 通知任务负责人
        Map<String, String> map = new HashMap<String, String>();
        map.put("user1", "" + LoginHelper.getLoginUser().getNickName());
        map.put("taskName", task.getName());
        map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        pushNotifyUtil.sendMessage("CONTRACT_SET_JOB_DIRECTOR", map, "" + task.getAssigneeUserId());
    }

    @Override
    @Transactional
    public void completeTask(Long taskId) {
        // 校验当前task状态
        ContractFulfilTask task = this.baseMapper.selectById(taskId);
        if (!task.getTaskStatus().equals(STATUS_UNDO)) {
            throw new ServiceException("当前任务不是待完成状态");
        }
        if (!task.getType().equals("task")) {
            throw new ServiceException("任务类型错误");
        }
        if (!task.getAssigneeUserId().equals(LoginHelper.getUserId())) {
            throw new ServiceException("当前任务不是您的待办任务");
        }

        // 如果前置任务不为空，需要判断前置任务是否完成
        if (task.getPreTaskId() != null) {
            ContractFulfilTask preTask = this.baseMapper.selectById(task.getPreTaskId());
            if (preTask != null
                && (preTask.getTaskStatus().equals(STATUS_UNDO) || preTask.getTaskStatus().equals(STATUS_PRE))) {
                throw new ServiceException("完成失败，前置任务还未执行。");
            }
        }
        // 如果是必传附件类型，需要判断附件是否传了
        if (task.getAttachment().equals(new Long(1L))) {
            // 查询附件是否上传完成
            if (!icontractFulfilTaskMessageService.hasAttachment(task.getId())) {
                throw new ServiceException("完成失败，当前任务必须要上传附件，请先上传附件");
            }
        }
        task.setDoneTime(new Date());
        this.statusToDone(task);
    }

    @Override
    public List<ContractFulfilTask> getNeedRemindTask() {
        LambdaQueryWrapper<ContractFulfilTask> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractFulfilTask::getWarnFlag, "0"); // 未发状态
        lqw.le(ContractFulfilTask::getWarnDate, new Date()); // 提醒时间已过
        lqw.eq(ContractFulfilTask::getTaskStatus, STATUS_UNDO); // 待办状态
        lqw.eq(ContractFulfilTask::getType, "task");
        return this.baseMapper.selectList(lqw);
    }

    @Override
    public List<ContractFulfilTask> getNeedRemindExpireTask() throws ParseException {
        String currentDay = DateUtils.getDate();
        Date currentDate = DateUtils.parseDate(currentDay, "yyyy-MM-dd");
        LambdaQueryWrapper<ContractFulfilTask> lqw = Wrappers.lambdaQuery();
        lqw.lt(ContractFulfilTask::getDeadline, DateUtils.getStepBeforeDay(currentDate, -1));
        lqw.ge(ContractFulfilTask::getDeadline, DateUtils.getStepBeforeDay(currentDate, 0));
        lqw.eq(ContractFulfilTask::getTaskStatus, STATUS_UNDO); // 待办状态
        lqw.eq(ContractFulfilTask::getType, "task");
        return this.baseMapper.selectList(lqw);
    }

    @Override
    public void updateWarnFlag(ContractFulfilTask task) {
        LambdaUpdateWrapper<ContractFulfilTask> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(ContractFulfilTask::getId, task.getId()).set(ContractFulfilTask::getWarnFlag, "1");
        baseMapper.update(null, lambdaUpdateWrapper);
    }

    @EventListener
    @Transactional
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_CONTRACT)) {
            // 删除合同需要同步让合同下的未执行的任务进入关闭状态
            List<ContractFulfilTask> tasks = this.getTaskByContract(Long.valueOf(event.getId()));
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(STATUS_PRE) || task.getTaskStatus().equals(STATUS_UNDO)) {
                    this.statusToClose(task);
                }
            }
        }
    }
}
