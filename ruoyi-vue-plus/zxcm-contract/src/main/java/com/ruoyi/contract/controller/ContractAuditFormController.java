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

import java.util.Arrays;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.contract.domain.bo.ContractAuditFormBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.service.IContractAuditFormService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同审批单Controller
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */
@Validated
@Api(value = "合同审批单控制器", tags = {"合同审批单管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractAuditForm")
public class ContractAuditFormController extends BaseController {

    private final IContractAuditFormService iContractAuditFormService;
    private final IConfProjectService iConfProjectService;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final ITContractCounterpartService iTContractCounterpartService;

    /**
     * 查询合同审批单列表
     */
    @ApiOperation("查询合同审批单列表")
    @SaCheckPermission("contract:contractAuditForm:list")
    @GetMapping("/list")
    public TableDataInfo<ContractAuditFormVo> list(ContractAuditFormBo bo, PageQuery pageQuery) {
        return iContractAuditFormService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取合同审批单详细信息
     */
    @ApiOperation("获取合同审批单详细信息")
    @SaCheckPermission("contract:contractAuditForm:query")
    @GetMapping("/{id}")
    public R<ContractAuditFormVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractAuditFormService.queryById(id));
    }

    /**
     * 修改合同审批单
     */
    @ApiOperation("修改合同审批单")
    @SaCheckPermission("contract:contractAuditForm:edit")
    @Log(title = "合同审批单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractAuditFormBo bo) {
        return toAjax(iContractAuditFormService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同审批单
     */
    @ApiOperation("删除合同审批单")
    @SaCheckPermission("contract:contractAuditForm:remove")
    @Log(title = "合同审批单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractAuditFormService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
