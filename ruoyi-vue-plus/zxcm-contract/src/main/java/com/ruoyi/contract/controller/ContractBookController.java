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

package com.ruoyi.contract.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBookBo;
import com.ruoyi.contract.domain.vo.ContractBookVo;
import com.ruoyi.contract.mapper.ContractDraftMapper;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 合同台账Controller
 *
 * @author zhaoxinms
 */
@Validated
@Api(value = "合同台账", tags = {"合同台账"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/book")
public class ContractBookController extends BaseController {

    private final ContractDraftMapper contractDraftMapper;

    /**
     * 查询合同台账列表
     */
    @ApiOperation("查询合同台账列表")
    @SaCheckPermission("contract:report:list")
    @GetMapping("/list")
    public TableDataInfo<ContractBookVo> list(ContractBookBo bo, PageQuery pageQuery) {
        Page<ContractBookVo> result = contractDraftMapper.bookPage(pageQuery.build(), buildQueryWrapper(bo));
        return TableDataInfo.build(result);
    }

    /**
     * 导出合同台账列表
     */
    @ApiOperation("导出合同台账列表")
    @SaCheckPermission("contract:report:list")
    @Log(title = "合同台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractBookBo bo, HttpServletResponse response) {
        List<ContractBookVo> list = contractDraftMapper.bookList(buildQueryWrapper(bo));
        ExcelUtil.exportExcel(list, "合同台账", ContractBookVo.class, response);
    }

    private QueryWrapper<ContractDraft> buildQueryWrapper(ContractBookBo bo) {
        QueryWrapper<ContractDraft> lqw = new QueryWrapper<>();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), "a.contract_type", bo.getContractType());
        lqw.like(StringUtils.isNotBlank(bo.getContractTypeName()), "a.contract_type_name", bo.getContractTypeName());
        lqw.like(StringUtils.isNotBlank(bo.getSubject()), "a.subject_names", bo.getSubject());
        lqw.like(StringUtils.isNotBlank(bo.getPartner()), "a.partner_names", bo.getPartner());
        lqw.like(StringUtils.isNotBlank(bo.getDrafterName()), "a.drafter_name", bo.getDrafterName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrafterId()), "a.drafter_id", bo.getDrafterId());
        lqw.eq(StringUtils.isNotBlank(bo.getDrafterDepartId()), "a.drafter_depart_id", bo.getDrafterDepartId());
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), "COALESCE(a.project_name, b.project_name)",
            bo.getProjectName());
        lqw.like(StringUtils.isNotBlank(bo.getProjectCode()), "a.project_code", bo.getProjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getArchivesName()), "ar.archives_name", bo.getArchivesName());
        lqw.eq(StringUtils.isNotBlank(bo.getArchivesId()), "a.contract_archives_id", bo.getArchivesId());
        lqw.eq(StringUtils.isNotBlank(bo.getArchiveId()), "a.contract_archives_id", bo.getArchiveId());
        lqw.eq(StringUtils.isNotBlank(bo.getRelatedType()), "a.related_type", bo.getRelatedType());
        lqw.like(StringUtils.isNotBlank(bo.getRelatedContractName()), "a.related_contract_name",
            bo.getRelatedContractName());
        lqw.like(StringUtils.isNotBlank(bo.getRelatedContractCode()), "a.related_contract_code",
            bo.getRelatedContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), "a.inouttype", bo.getInouttype());
        lqw.in(bo.getContractStatus() != null && !bo.getContractStatus().isEmpty(), "a.contract_status",
            bo.getContractStatus());
        if (StringUtils.isNotBlank(bo.getSearchKey())) {
            lqw.and(wrapper -> wrapper.like("a.contract_name", bo.getSearchKey()).or().like("a.contract_code",
                bo.getSearchKey()));
        }
        between(lqw, "a.create_time", bo.getCreateTimeRange());
        between(lqw, "a.effective_time", bo.getEffectiveTimeRange());
        between(lqw, "a.end_time", bo.getEndTimeRange());
        lqw.eq("a.del_flag", "0");

        boolean ordered = false;
        ordered = applyOrder(lqw, bo.getCreateTimeOrder(), "a.create_time") || ordered;
        ordered = applyOrder(lqw, bo.getEffectiveTimeOrder(), "a.effective_time") || ordered;
        ordered = applyOrder(lqw, bo.getContractApprovePassTimeOrder(), "a.contract_approve_pass_time") || ordered;
        ordered = applyOrder(lqw, bo.getEndTimeOrder(), "a.end_time") || ordered;
        if (!ordered) {
            lqw.orderByDesc("a.contract_approve_pass_time");
            lqw.orderByDesc("a.create_time");
        }
        lqw.orderByAsc("a.id");
        return lqw;
    }

    private void between(QueryWrapper<ContractDraft> lqw, String column, List<Long> range) {
        if (range != null && range.size() == 2 && range.get(0) != null && range.get(1) != null) {
            lqw.between(column, new Date(range.get(0)), new Date(range.get(1)));
        }
    }

    private boolean applyOrder(QueryWrapper<ContractDraft> lqw, String order, String column) {
        if ("ascending".equals(order) || "asc".equalsIgnoreCase(order)) {
            lqw.orderByAsc(column);
            return true;
        }
        if ("descending".equals(order) || "desc".equalsIgnoreCase(order)) {
            lqw.orderByDesc(column);
            return true;
        }
        return false;
    }
}
