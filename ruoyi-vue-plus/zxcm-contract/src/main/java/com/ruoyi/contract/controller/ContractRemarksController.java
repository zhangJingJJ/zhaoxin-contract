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
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.contract.domain.bo.ContractRemarksBo;
import com.ruoyi.contract.domain.vo.ContractRemarksVo;
import com.ruoyi.contract.service.IContractRemarksService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同备注Controller
 *
 * @author zhaoxinms
 * @date 2023-07-20
 */
@Validated
@Api(value = "合同备注控制器", tags = {"合同备注管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/remarks")
public class ContractRemarksController extends BaseController {

    private final IContractRemarksService iContractRemarksService;

    /**
     * 查询合同备注列表
     */
    @ApiOperation("查询合同备注列表")
    @SaCheckPermission("contract:contractDraft:trace")
    @GetMapping("/list")
    public TableDataInfo<ContractRemarksVo> list(ContractRemarksBo bo, PageQuery pageQuery) {
        return iContractRemarksService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同备注列表
     */
    @ApiOperation("导出合同备注列表")
    @SaCheckPermission("contract:contractDraft:trace")
    @Log(title = "合同备注", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractRemarksBo bo, HttpServletResponse response) {
        List<ContractRemarksVo> list = iContractRemarksService.queryList(bo);
        ExcelUtil.exportExcel(list, "合同备注", ContractRemarksVo.class, response);
    }

    /**
     * 获取合同备注详细信息
     */
    @ApiOperation("获取合同备注详细信息")
    @SaCheckPermission("contract:contractDraft:trace")
    @GetMapping("/{id}")
    public R<ContractRemarksVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractRemarksService.queryById(id));
    }

    /**
     * 新增合同备注
     */
    @ApiOperation("新增合同备注")
    @SaCheckPermission("contract:contractDraft:trace")
    @Log(title = "合同备注", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractRemarksBo bo) {
        return toAjax(iContractRemarksService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同备注
     */
    @ApiOperation("修改合同备注")
    @SaCheckPermission("contract:contractDraft:trace")
    @Log(title = "合同备注", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractRemarksBo bo) {
        return toAjax(iContractRemarksService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同备注
     */
    @ApiOperation("删除合同备注")
    @SaCheckPermission("contract:contractDraft:trace")
    @Log(title = "合同备注", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iContractRemarksService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
