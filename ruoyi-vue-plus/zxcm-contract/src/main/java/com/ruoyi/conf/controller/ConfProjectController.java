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

import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectImportVo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.listener.ConfProjectImportListener;
import com.ruoyi.conf.service.IConfProjectService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 项目管理Controller
 *
 * @author zhaoxinms
 * @date 2022-07-20
 */
@Validated
@Api(value = "项目管理控制器", tags = {"项目管理管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/project")
public class ConfProjectController extends BaseController {

    private final IConfProjectService iConfProjectService;

    /**
     * 查询项目管理列表
     */
    @ApiOperation("查询项目管理列表")
    @SaCheckPermission("conf:project:list")
    @GetMapping("/list")
    public TableDataInfo<ConfProjectVo> list(ConfProjectBo bo, PageQuery pageQuery) {
        return iConfProjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出项目管理列表
     */
    @ApiOperation("导出项目管理列表")
    @SaCheckPermission("conf:project:export")
    @Log(title = "项目管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ConfProjectBo bo, HttpServletResponse response) {
        List<ConfProjectVo> list = iConfProjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "项目管理", ConfProjectVo.class, response);
    }

    /**
     * 获取项目管理详细信息
     */
    @ApiOperation("获取项目管理详细信息")
    @SaCheckPermission("conf:project:query")
    @GetMapping("/{id}")
    public R<ConfProjectVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iConfProjectService.queryById(id));
    }

    /**
     * 新增项目管理
     */
    @ApiOperation("新增项目管理")
    @SaCheckPermission("conf:project:add")
    @Log(title = "项目管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfProjectBo bo) {
        return toAjax(iConfProjectService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改项目管理
     */
    @ApiOperation("修改项目管理")
    @SaCheckPermission("conf:project:edit")
    @Log(title = "项目管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfProjectBo bo) {
        return toAjax(iConfProjectService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除项目管理
     */
    @ApiOperation("删除项目管理")
    @SaCheckPermission("conf:project:remove")
    @Log(title = "项目管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iConfProjectService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 下载项目导入模板
     * 
     * @param response
     */
    @ApiOperation("下载导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "项目数据", ConfProjectImportVo.class, response);
    }

    /**
     * 导入项目
     * 
     * @param file
     * @param updateSupport
     * @return
     * @throws Exception
     */
    @ApiOperation("导入项目")
    @ApiImplicitParams({@ApiImplicitParam(name = "file", value = "导入文件", dataType = "java.io.File", required = true),})
    @Log(title = "项目管理", businessType = BusinessType.IMPORT)
    @SaCheckPermission("conf:project:import")
    @PostMapping("/importData")
    public R<Void> importData(@RequestPart("file") MultipartFile file, boolean updateSupport) throws Exception {
        ExcelResult<ConfProjectImportVo> result = ExcelUtil.importExcel(file.getInputStream(),
            ConfProjectImportVo.class, new ConfProjectImportListener(updateSupport));

        return R.ok(result.getAnalysis());
    }

    /**
     * 状态修改
     */
    @ApiOperation("状态修改")
    @SaCheckPermission("conf:project:edit")
    @Log(title = "项目状态修改", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody ConfProjectBo bo) {
        return toAjax(iConfProjectService.updateStauts(bo));
    }
}
