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

package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractPointLog;
import com.ruoyi.contract.domain.bo.ContractPointLogBo;
import com.ruoyi.contract.domain.vo.ContractPointLogVo;
import com.ruoyi.contract.mapper.ContractPointLogMapper;
import com.ruoyi.contract.service.IContractPointLogService;
import com.ruoyi.event.ContractEvent;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同节点日志Service业务层处理
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
@RequiredArgsConstructor
@Service
public class ContractPointLogServiceImpl implements IContractPointLogService {

    private final ContractPointLogMapper baseMapper;

    private final DictService dictService;

    /**
     * 查询合同节点日志
     */
    @Override
    public ContractPointLogVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同节点日志列表
     */
    @Override
    public TableDataInfo<ContractPointLogVo> queryPageList(ContractPointLogBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractPointLog> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotEmpty(bo.getContractName()), "c.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotEmpty(bo.getContractCode()), "c.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotEmpty(bo.getCreateByName()), "b.nick_name", bo.getCreateByName());
        lqw.in(StringUtils.isNotEmpty(bo.getPointDescribe()), "a.point", bo.getPointDescribe());
        if (bo.getOperateTime() != null && bo.getOperateTime().length == 2) {
            lqw.between("a.create_time", new Date(Long.valueOf(bo.getOperateTime()[0])),
                new Date(Long.valueOf(bo.getOperateTime()[1])));
        }
        lqw.orderByDesc("a.create_time");
        Page<ContractPointLogVo> result = baseMapper.getPageListJoinTables(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }

    /**
     * 查询合同节点日志列表
     */
    @Override
    public List<ContractPointLogVo> queryList(ContractPointLogBo bo) {
        LambdaQueryWrapper<ContractPointLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    @Override
    public List<ContractPointLogVo> queryListByContractId(ContractPointLogBo bo) {
        if (StringUtils.isEmpty(bo.getContractId())) {
            throw new ServiceException("合同id不能为空！");
        }
        QueryWrapper<ContractPointLog> lqw = Wrappers.query();
        lqw.eq(StringUtils.isNotEmpty(bo.getContractId()), "a.contract_id", bo.getContractId());
        lqw.ne("a.POINT", "14");
        List<ContractPointLogVo> result = baseMapper.getListJoinTables(lqw);
        return result;
    }

    private LambdaQueryWrapper<ContractPointLog> buildQueryWrapper(ContractPointLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractPointLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, ContractPointLog::getId, bo.getId());
        lqw.eq(StringUtils.isNotBlank(bo.getContractId()), ContractPointLog::getContractId, bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getPoint()), ContractPointLog::getPoint, bo.getPoint());
        lqw.in(bo.getPointDescribe().size() > 0, ContractPointLog::getPointDescribe, bo.getPointDescribe());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessJson()), ContractPointLog::getBusinessJson, bo.getBusinessJson());
        lqw.eq(StringUtils.isNotBlank(bo.getCreateBy()), ContractPointLog::getCreateBy, bo.getCreateBy());
        lqw.eq(bo.getCreateTime() != null, ContractPointLog::getCreateTime, bo.getCreateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getUpdateBy()), ContractPointLog::getUpdateBy, bo.getUpdateBy());
        lqw.eq(bo.getUpdateTime() != null, ContractPointLog::getUpdateTime, bo.getUpdateTime());
        lqw.orderByDesc(ContractPointLog::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同节点日志
     */
    @Override
    public Boolean insertByBo(ContractPointLogBo bo) {
        ContractPointLog add = BeanUtil.toBean(bo, ContractPointLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同节点日志
     */
    @Override
    public Boolean updateByBo(ContractPointLogBo bo) {
        ContractPointLog update = BeanUtil.toBean(bo, ContractPointLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractPointLog entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同节点日志
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 新增合同节点日志事件监听
     * 
     * @param event
     */
    @EventListener
    public void addContractPointLog(ContractEvent event) {

        ContractPointLog bo = new ContractPointLog();
        bo.setPoint(event.getContractEventType().getIndex());
        bo.setContractId(event.getContractId());
        bo.setPointDescribe(event.getContractEventType().getName());
        bo.setBusinessJson(event.getBusinessJson());
        try {
            bo.setCreateById(LoginHelper.getUserId().toString());
        } catch (Exception e) {
            bo.setCreateBy("");
        }
        this.baseMapper.insert(bo);
    }
}
