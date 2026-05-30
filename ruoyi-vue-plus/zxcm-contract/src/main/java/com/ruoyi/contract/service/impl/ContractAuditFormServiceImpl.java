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
import java.util.List;
import java.util.Map;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.bo.ContractAuditFormBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同审批单Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */
@RequiredArgsConstructor
@Service
public class ContractAuditFormServiceImpl implements IContractAuditFormService {

    private final ContractAuditFormMapper baseMapper;

    /**
     * 查询合同审批单
     */
    @Override
    public ContractAuditFormVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同审批单列表
     */
    @Override
    public TableDataInfo<ContractAuditFormVo> queryPageList(ContractAuditFormBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractAuditForm> lqw = buildQueryWrapper(bo);
        Page<ContractAuditFormVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同审批单列表
     */
    @Override
    public List<ContractAuditFormVo> queryList(ContractAuditFormBo bo) {
        LambdaQueryWrapper<ContractAuditForm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractAuditForm> buildQueryWrapper(ContractAuditFormBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getContractId() != null, ContractAuditForm::getContractId, bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getSubjects()), ContractAuditForm::getSubjects, bo.getSubjects());
        lqw.eq(StringUtils.isNotBlank(bo.getPartners()), ContractAuditForm::getPartners, bo.getPartners());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrency()), ContractAuditForm::getCurrency, bo.getCurrency());
        lqw.eq(bo.getAmount() != null, ContractAuditForm::getAmount, bo.getAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), ContractAuditForm::getInouttype, bo.getInouttype());
        lqw.eq(bo.getProjectId() != null, ContractAuditForm::getProjectId, bo.getProjectId());
        lqw.eq(bo.getEffectiveTime() != null, ContractAuditForm::getEffectiveTime, bo.getEffectiveTime());
        lqw.eq(bo.getEndTime() != null, ContractAuditForm::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getStampOrder()), ContractAuditForm::getStampOrder, bo.getStampOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getStampType()), ContractAuditForm::getStampType, bo.getStampType());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyUserId()), ContractAuditForm::getApplyUserId, bo.getApplyUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyDept()), ContractAuditForm::getApplyDept, bo.getApplyDept());
        lqw.orderByDesc(ContractAuditForm::getCreateTime);
        return lqw;
    }

    /**
     * 修改合同审批单
     */
    @Override
    public Boolean updateByBo(ContractAuditFormBo bo) {
        ContractAuditForm update = BeanUtil.toBean(bo, ContractAuditForm.class);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 批量删除合同审批单
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @EventListener
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_PROJECT)) {
            // 删除项目
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractAuditForm::getProjectId, event.getId());
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该项目已经在使用中。");
            }
        }
        if (event.getTable().equals(DataDeleteEvent.TABLE_PARTNER)) {
            // 删除相对方
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.like(ContractAuditForm::getPartners, "\"" + event.getId() + "\"");
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该合作方已经在使用中。");
            }
        }
        if (event.getTable().equals(DataDeleteEvent.TABLE_SUBJECT)) {
            // 删除签约主体
            LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
            lqw.like(ContractAuditForm::getSubjects, "\"" + event.getId() + "\"");
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该签约主体已经在使用中。");
            }
        }
    }
}
