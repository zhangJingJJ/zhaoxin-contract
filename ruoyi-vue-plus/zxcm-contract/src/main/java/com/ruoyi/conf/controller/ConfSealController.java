package com.ruoyi.conf.controller;

import java.util.Arrays;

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
import com.ruoyi.conf.domain.bo.ConfSealBo;
import com.ruoyi.conf.domain.vo.ConfSealVo;
import com.ruoyi.conf.service.IConfSealService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同印章Controller
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */
@Validated
@Api(value = "合同印章控制器", tags = {"合同印章管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/seal")
public class ConfSealController extends BaseController {

    private final IConfSealService iConfSealService;

    /**
     * 查询合同印章列表
     */
    @ApiOperation("查询合同印章列表")
    @SaCheckPermission("conf:seal:list")
    @GetMapping("/list")
    public TableDataInfo<ConfSealVo> list(ConfSealBo bo, PageQuery pageQuery) {
        return iConfSealService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同印章列表
     */
    // @ApiOperation("导出合同印章列表")
    // @SaCheckPermission("conf:seal:export")
    // @Log(title = "合同印章", businessType = BusinessType.EXPORT)
    // @PostMapping("/export")
    // public void export(ConfSealBo bo, HttpServletResponse response) {
    // List<ConfSealVo> list = iConfSealService.queryList(bo);
    // ExcelUtil.exportExcel(list, "合同印章", ConfSealVo.class, response);
    // }

    /**
     * 获取合同印章详细信息
     */
    @ApiOperation("获取合同印章详细信息")
    @SaCheckPermission("conf:seal:query")
    @GetMapping("/{id}")
    public R<ConfSealVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iConfSealService.queryById(id));
    }

    /**
     * 新增合同印章
     */
    @ApiOperation("新增合同印章")
    @SaCheckPermission("conf:seal:add")
    @Log(title = "合同印章", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfSealBo bo) {
        return toAjax(iConfSealService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同印章
     */
    @ApiOperation("修改合同印章")
    @SaCheckPermission("conf:seal:edit")
    @Log(title = "合同印章", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfSealBo bo) {
        return toAjax(iConfSealService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同印章
     */
    @ApiOperation("删除合同印章")
    @SaCheckPermission("conf:seal:remove")
    @Log(title = "合同印章", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iConfSealService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 可用状态修改
     */
    @ApiOperation("状态修改")
    @SaCheckPermission("conf:seal:edit")
    @Log(title = "合同印章", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestBody ConfSealBo bo) {
        return toAjax(iConfSealService.updateStatus(bo));
    }
}
