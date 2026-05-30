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

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractStockService;

import cn.hutool.core.collection.CollUtil;
import lombok.RequiredArgsConstructor;

/**
 * 存量合同Service业务层处理
 */
@RequiredArgsConstructor
@Service
public class ContractStockServiceImpl implements IContractStockService {

    private final ContractDraftMapper baseMapper;

    /**
     * 查询我的存量合同列表
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);
        lqw.eq(ContractDraft::getContractStock, ContractDraftBo.IS_STOCK);
        Page<ContractDraft> result = baseMapper.selectDraftPage(pageQuery.build(), lqw);

        Page<ContractDraftVo> voPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        if (CollUtil.isEmpty(result.getRecords())) {
        } else {
            voPage.setRecords(BeanCopyUtils.copyList(result.getRecords(), ContractDraftVo.class));
        }
        return TableDataInfo.build(voPage);
    }

    /**
     * 查询存量合同列表
     */
    @Override
    public List<ContractDraftVo> queryList(ContractDraftBo bo) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractDraft> buildQueryWrapper(ContractDraftBo bo) {

        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraft::getContractCollaborators,
            bo.getContractCollaborators());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(ContractDraft::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }
        lqw.eq(ContractDraft::getDelFlag, "0");
        lqw.orderByDesc(ContractDraft::getUpdateTime);
        lqw.orderByAsc(ContractDraft::getId);
        return lqw;
    }

}
