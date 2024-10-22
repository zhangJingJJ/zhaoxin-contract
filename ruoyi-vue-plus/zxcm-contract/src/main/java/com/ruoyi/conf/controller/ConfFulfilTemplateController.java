package com.ruoyi.conf.controller;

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
import com.ruoyi.conf.domain.bo.ConfFulfilTemplateBo;
import com.ruoyi.conf.domain.vo.ConfFulfilTemplateVo;
import com.ruoyi.conf.service.IConfFulfilTemplateService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 履约范例配置Controller
 *
 * @author fanhuibin
 * @date 2022-07-25
 */
@Validated
@Api(value = "履约范例配置控制器", tags = {"履约范例配置管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/fulfilTemplate")
public class ConfFulfilTemplateController extends BaseController {

    private final IConfFulfilTemplateService iConfFulfilTemplateService;

    /**
     * 查询履约范例配置列表
     */
    @ApiOperation("查询履约范例配置列表")
    @SaCheckPermission("conf:fulfilTemplate:list")
    @GetMapping("/list")
    public TableDataInfo<ConfFulfilTemplateVo> list(ConfFulfilTemplateBo bo, PageQuery pageQuery) {
        return iConfFulfilTemplateService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询履约范例配置列表，无分页
     */
    @ApiOperation("查询履约范例配置列表")
    @GetMapping("/allList")
    public R<List<ConfFulfilTemplateVo>> list(ConfFulfilTemplateBo bo) {
        List<ConfFulfilTemplateVo> list = iConfFulfilTemplateService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 导出履约范例配置列表
     */
    @ApiOperation("导出履约范例配置列表")
    @SaCheckPermission("conf:fulfilTemplate:export")
    @Log(title = "履约范例配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ConfFulfilTemplateBo bo, HttpServletResponse response) {
        List<ConfFulfilTemplateVo> list = iConfFulfilTemplateService.queryList(bo);
        ExcelUtil.exportExcel(list, "履约范例配置", ConfFulfilTemplateVo.class, response);
    }

    /**
     * 获取履约范例配置详细信息
     */
    @ApiOperation("获取履约范例配置详细信息")
    @SaCheckPermission("conf:fulfilTemplate:query")
    @GetMapping("/{id}")
    public R<ConfFulfilTemplateVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iConfFulfilTemplateService.queryById(id));
    }

    /**
     * 新增履约范例配置
     */
    @ApiOperation("新增履约范例配置")
    @SaCheckPermission("conf:fulfilTemplate:add")
    @Log(title = "履约范例配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfFulfilTemplateBo bo) {
        return toAjax(iConfFulfilTemplateService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改履约范例配置
     */
    @ApiOperation("修改履约范例配置")
    @SaCheckPermission("conf:fulfilTemplate:edit")
    @Log(title = "履约范例配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfFulfilTemplateBo bo) {
        return toAjax(iConfFulfilTemplateService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除履约范例配置
     */
    @ApiOperation("删除履约范例配置")
    @SaCheckPermission("conf:fulfilTemplate:remove")
    @Log(title = "履约范例配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable Long[] ids) {
        return toAjax(iConfFulfilTemplateService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
