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

package com.ruoyi.conf.controller;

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
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.conf.domain.bo.ConfArchivesBo;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;
import com.ruoyi.conf.service.IConfArchivesService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 档案管理Controller
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@Validated
@Api(value = "档案管理控制器", tags = {"档案管理管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/archives")
public class ConfArchivesController extends BaseController {

    private final IConfArchivesService iConfArchivesService;

    /**
     * 查询档案管理列表
     */
    @ApiOperation("查询档案管理列表")
    // 公共模块的查询不需要权限
    // @SaCheckPermission("conf:archives:list")
    @GetMapping("/list")
    public TableDataInfo<ConfArchivesVo> list(ConfArchivesBo bo, PageQuery pageQuery) {
        return iConfArchivesService.queryPageList(bo, pageQuery);
    }

    @ApiOperation("查询档案管理列表(不分页)")
    @GetMapping("/allList")
    public R<List<ConfArchivesVo>> allList(ConfArchivesBo bo, PageQuery pageQuery) {
        return R.ok(iConfArchivesService.queryList(bo));
    }

    /**
     * 导出档案管理列表
     */
    // @ApiOperation("导出档案管理列表")
    // @SaCheckPermission("conf:archives:export")
    // @Log(title = "档案管理", businessType = BusinessType.EXPORT)
    // @PostMapping("/export")
    // public void export(ConfArchivesBo bo, HttpServletResponse response) {
    // List<ConfArchivesVo> list = iConfArchivesService.queryList(bo);
    // ExcelUtil.exportExcel(list, "档案管理", ConfArchivesVo.class, response);
    // }

    /**
     * 获取档案管理详细信息
     */
    @ApiOperation("获取档案管理详细信息")
    @SaCheckPermission("conf:archives:query")
    @GetMapping("/{id}")
    public R<ConfArchivesVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iConfArchivesService.queryById(id));
    }

    /**
     * 新增档案管理
     */
    @ApiOperation("新增档案管理")
    @SaCheckPermission("conf:archives:add")
    @Log(title = "档案管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfArchivesBo bo) {
        return toAjax(iConfArchivesService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改档案管理
     */
    @ApiOperation("修改档案管理")
    @SaCheckPermission("conf:archives:edit")
    @Log(title = "档案管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfArchivesBo bo) {
        return toAjax(iConfArchivesService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除档案管理
     */
    @ApiOperation("删除档案管理")
    @SaCheckPermission("conf:archives:remove")
    @Log(title = "档案管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iConfArchivesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
