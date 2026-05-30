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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractICreatedService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractICreatedServiceImpl implements IContractICreatedService {

    private final ContractDraftMapper draftMapper;

    /**
     * 查询我创建的合同
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
        // status.add(ContractEnums.ContractStatusEnums.canceled.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());

        lqw.in(ContractDraft::getContractStatus, status);

        // 拟稿人为当前登录人
        lqw.eq(ContractDraft::getDrafterId, LoginHelper.getLoginUser().getUserId());
        Page<ContractDraftVo> result = draftMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    private LambdaQueryWrapper<ContractDraft> buildQueryWrapper(ContractDraftBo bo) {

        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraft::getContractCollaborators,
            bo.getContractCollaborators());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(ContractDraft::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.orderByDesc(ContractDraft::getUpdateTime);
        return lqw;
    }

}
