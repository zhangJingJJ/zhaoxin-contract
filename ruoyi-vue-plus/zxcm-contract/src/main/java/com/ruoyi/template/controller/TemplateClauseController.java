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

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang.StringUtils;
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
import com.ruoyi.template.domain.bo.TemplateClauseBo;
import com.ruoyi.template.domain.vo.TemplateClauseContractVo;
import com.ruoyi.template.domain.vo.TemplateClauseVo;
import com.ruoyi.template.service.ITemplateClauseService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 模板条款库Controller
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
@Validated
@Api(value = "模板条款库控制器", tags = {"模板条款库管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/template/templateClause")
public class TemplateClauseController extends BaseController {

    private final ITemplateClauseService iTemplateClauseService;

    /**
     * 查询模板条款库列表
     */
    @ApiOperation("查询模板条款库列表")
    @GetMapping("/list")
    public TableDataInfo<TemplateClauseVo> list(TemplateClauseBo bo, PageQuery pageQuery) {
        return iTemplateClauseService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询模板条款库列表
     */
    @ApiOperation("查询模板条款库列表")
    @GetMapping("/listAll")
    public R<List<TemplateClauseVo>> listAll(TemplateClauseBo bo) {
        List<TemplateClauseVo> list = iTemplateClauseService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 查询模板条款库列表
     */
    @ApiOperation("查询模板条款库列表")
    @SaCheckPermission("template:templateClause:list")
    @GetMapping("/listForContract")
    public R<List<TemplateClauseContractVo>> listForContract(TemplateClauseBo bo) {
        List<TemplateClauseContractVo> list = iTemplateClauseService.queryListForContract(bo);
        return R.ok(list);
    }

    private TemplateClauseContractVo getTemplateClauseContractVo(List<TemplateClauseContractVo> vos,
        String claustTypeId) {
        for (TemplateClauseContractVo vo : vos) {
            if (StringUtils.equals(vo.getClaustTypeId(), claustTypeId)) {
                return vo;
            }
        }
        return null;
    }

    /**
     * 导出模板条款库列表
     */
    @ApiOperation("导出模板条款库列表")
    @SaCheckPermission("template:templateClause:export")
    @Log(title = "模板条款库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TemplateClauseBo bo, HttpServletResponse response) {
        List<TemplateClauseVo> list = iTemplateClauseService.queryList(bo);
        ExcelUtil.exportExcel(list, "模板条款库", TemplateClauseVo.class, response);
    }

    /**
     * 获取模板条款库详细信息
     */
    @ApiOperation("获取模板条款库详细信息")
    @SaCheckPermission("template:templateClause:query")
    @GetMapping("/{id}")
    public R<TemplateClauseVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iTemplateClauseService.queryById(id));
    }

    /**
     * 新增模板条款库
     */
    @ApiOperation("新增模板条款库")
    @SaCheckPermission("template:templateClause:add")
    @Log(title = "模板条款库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TemplateClauseBo bo) {
        return toAjax(iTemplateClauseService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改模板条款库
     */
    @ApiOperation("修改模板条款库")
    @SaCheckPermission("template:templateClause:edit")
    @Log(title = "模板条款库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TemplateClauseBo bo) {
        return toAjax(iTemplateClauseService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除模板条款库
     */
    @ApiOperation("删除模板条款库")
    @SaCheckPermission("template:templateClause:remove")
    @Log(title = "模板条款库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iTemplateClauseService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
