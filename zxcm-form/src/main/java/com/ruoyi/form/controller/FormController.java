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

package com.ruoyi.form.controller;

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
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同类型配置Controller
 *
 * @author ruoyi
 * @date 2022-07-17
 */
@Validated
@Api(value = "合同类型配置控制器", tags = {"合同类型配置管理"})
@RequiredArgsConstructor
@RestController 
@RequestMapping("/system/form")
public class FormController extends BaseController {

    private final IFormService iFormService;

    /**
     * 查询合同类型配置列表 
     */
    @ApiOperation("查询合同类型配置列表")
    //公用模块的列表不设置权限
    //@SaCheckPermission("system:form:list")
    @GetMapping("/list")
    public R<List<FormVo>> list(FormBo bo) {
        List<FormVo> list = iFormService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 导出合同类型配置列表
     */
    @ApiOperation("导出合同类型配置列表")
    @SaCheckPermission("system:form:export")
    @Log(title = "合同类型配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FormBo bo, HttpServletResponse response) {
        List<FormVo> list = iFormService.queryList(bo);
        ExcelUtil.exportExcel(list, "合同类型配置", FormVo.class, response);
    }

    /**
     * 获取合同类型配置详细信息
     */
    @ApiOperation("获取合同类型配置详细信息")
    @SaCheckPermission("system:form:query")
    @GetMapping("/{id}")
    public R<FormVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iFormService.queryById(id));
    }

    /**
     * 新增合同类型配置
     */
    @ApiOperation("新增合同类型配置")
    @SaCheckPermission("system:form:add")
    @Log(title = "合同类型配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FormBo bo) {
        return toAjax(iFormService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同类型配置
     */
    @ApiOperation("修改合同类型配置")
    @SaCheckPermission("system:form:edit")
    @Log(title = "合同类型配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FormBo bo) {
        return toAjax(iFormService.updateByBo(bo) ? 1 : 0);
    }
    
    /**
     * 状态修改
     */
    @ApiOperation("状态修改")
    @SaCheckPermission("system:form:edit")
    @Log(title = "合同类型状态修改", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody FormBo bo) {
        return toAjax(iFormService.updateStauts(bo));
    }

    /**
     * 删除合同类型配置
     */
    @ApiOperation("删除合同类型配置")
    @SaCheckPermission("system:form:remove")
    @Log(title = "合同类型配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iFormService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
    
}
