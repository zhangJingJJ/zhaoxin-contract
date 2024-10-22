package com.ruoyi.contract.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractFulfilTaskMessage;
import com.ruoyi.contract.domain.bo.ContractFulfilTaskMessageBo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskMessageVo;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMessageMapper;
import com.ruoyi.contract.service.IContractFulfilTaskMessageService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 履约任务消息Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
@RequiredArgsConstructor
@Service
public class ContractFulfilTaskMessageServiceImpl implements IContractFulfilTaskMessageService {

    private final ContractFulfilTaskMessageMapper baseMapper;
    @Autowired
    private ContractFulfilTaskMapper taskMapper;
    public static final Long TYPE_MESSAGE = 1L;
    public static final Long TYPE_FILE = 2L;
    public static final Long TYPE_CHANGE = 3L;

    /**
     * 查询履约任务消息
     */
    @Override
    public ContractFulfilTaskMessageVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询履约任务消息列表
     */
    @Override
    public TableDataInfo<ContractFulfilTaskMessageVo> queryPageList(ContractFulfilTaskMessageBo bo,
        PageQuery pageQuery) {
        LambdaQueryWrapper<ContractFulfilTaskMessage> lqw = buildQueryWrapper(bo);
        Page<ContractFulfilTaskMessageVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询履约任务消息列表
     */
    @Override
    public List<ContractFulfilTaskMessageVo> queryList(ContractFulfilTaskMessageBo bo) {
        if (bo.getTaskId() == null || bo.getTaskId() == 0L) {
            throw new ServiceException("任务id不能为空");
        }

        List<Long> types = new ArrayList<Long>();
        types.add(TYPE_MESSAGE);
        types.add(TYPE_FILE);

        LambdaQueryWrapper<ContractFulfilTaskMessage> lqw = buildQueryWrapper(bo);
        lqw.in(ContractFulfilTaskMessage::getType, types);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractFulfilTaskMessage> buildQueryWrapper(ContractFulfilTaskMessageBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractFulfilTaskMessage> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), ContractFulfilTaskMessage::getName, bo.getName());
        lqw.eq(bo.getTaskId() != null, ContractFulfilTaskMessage::getTaskId, bo.getTaskId());
        lqw.eq(StringUtils.isNotBlank(bo.getMessage()), ContractFulfilTaskMessage::getMessage, bo.getMessage());
        lqw.eq(StringUtils.isNotBlank(bo.getFileType()), ContractFulfilTaskMessage::getFileType, bo.getFileType());
        lqw.eq(bo.getFileId() != null, ContractFulfilTaskMessage::getFileId, bo.getFileId());
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), ContractFulfilTaskMessage::getFileName, bo.getFileName());
        lqw.eq(bo.getType() != null, ContractFulfilTaskMessage::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractFulfilTaskMessage::getRemarks, bo.getRemarks());
        lqw.orderByDesc(ContractFulfilTaskMessage::getUpdateTime);
        return lqw;
    }

    /**
     * 新增履约任务消息
     */
    @Override
    public Boolean insertByBo(ContractFulfilTaskMessageBo bo) {
        ContractFulfilTaskMessage add = BeanUtil.toBean(bo, ContractFulfilTaskMessage.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改履约任务消息
     */
    @Override
    public Boolean updateByBo(ContractFulfilTaskMessageBo bo) {
        ContractFulfilTaskMessage update = BeanUtil.toBean(bo, ContractFulfilTaskMessage.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractFulfilTaskMessage entity) {
        // 只有待处理的task才能添加和修改消息
        Long contractTaskId = entity.getTaskId();
        ContractFulfilTask task = taskMapper.selectById(contractTaskId);
        if (!task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_UNDO)) {
            throw new ServiceException("当前任务不可修改数据");
        }
    }

    /**
     * 批量删除履约任务消息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public boolean hasAttachment(Long taskId) {
        LambdaQueryWrapper<ContractFulfilTaskMessage> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractFulfilTaskMessage::getTaskId, taskId);
        return this.baseMapper.selectCount(lqw) > 0;
    }
}
