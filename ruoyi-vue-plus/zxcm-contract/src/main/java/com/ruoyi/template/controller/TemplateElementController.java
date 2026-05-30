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

package com.ruoyi.template.controller;

import java.util.Arrays;
import java.util.List;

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
import com.ruoyi.template.domain.ContractDraftDetailClause;
import com.ruoyi.template.domain.bo.TemplateElementBo;
import com.ruoyi.template.domain.vo.TemplateElementVo;
import com.ruoyi.template.service.ITemplateElementService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 模板合同要素Controller
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Validated
@Api(value = "模板合同要素控制器", tags = {"模板合同要素管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templateElement")
public class TemplateElementController extends BaseController {

    private final ITemplateElementService iTemplateElementService;

    /**
     * 查询模板合同要素列表
     */
    @ApiOperation("查询模板合同要素列表")
    @GetMapping("/list")
    public R<List<TemplateElementVo>> list(TemplateElementBo bo) {
        return R.ok(iTemplateElementService.queryList(bo));
    }

    /**
     * 获取模板合同要素详细信息
     */
    @ApiOperation("获取模板合同要素详细信息")
    @GetMapping("/{id}")
    public R<TemplateElementVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTemplateElementService.queryById(id));
    }

    /**
     * 新增模板合同要素
     */
    @ApiOperation("新增模板合同要素")
    @Log(title = "模板合同要素", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TemplateElementBo bo) {
        return toAjax(iTemplateElementService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改模板合同要素
     */
    @ApiOperation("修改模板合同要素")
    @Log(title = "模板合同要素", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TemplateElementBo bo) {
        return toAjax(iTemplateElementService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除模板合同要素
     */
    @ApiOperation("删除模板合同要素")
    @Log(title = "模板合同要素", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iTemplateElementService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    @ApiOperation("通过模板id获取关联的条款")
    @GetMapping("/templateClause/{id}")
    public R<List<ContractDraftDetailClause>>
        getTemplateCluases(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTemplateElementService.getCluaseByTemplate(id));
    }
}
