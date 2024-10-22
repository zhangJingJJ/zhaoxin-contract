package com.ruoyi.form.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.core.validate.QueryGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.form.domain.vo.FormTableFieldVo;
import com.ruoyi.form.domain.bo.FormTableFieldBo;
import com.ruoyi.form.service.IFormTableFieldService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 子表管理Controller
 *
 * @author fanhuibin
 * @date 2022-07-16
 */
@Validated
@Api(value = "子表管理控制器", tags = {"子表管理管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/tableField")
public class FormTableFieldController extends BaseController {

    private final IFormTableFieldService iFormTableFieldService;

    /**
     * 查询子表管理列表
     */
    @ApiOperation("查询子表管理列表")
    @SaCheckPermission("system:tableField:list")
    @GetMapping("/list")
    public TableDataInfo<FormTableFieldVo> list(FormTableFieldBo bo, PageQuery pageQuery) {
        return iFormTableFieldService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出子表管理列表
     */
    @ApiOperation("导出子表管理列表")
    @SaCheckPermission("system:tableField:export")
    @Log(title = "子表管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FormTableFieldBo bo, HttpServletResponse response) {
        List<FormTableFieldVo> list = iFormTableFieldService.queryList(bo);
        ExcelUtil.exportExcel(list, "子表管理", FormTableFieldVo.class, response);
    }

    /**
     * 获取子表管理详细信息
     */
    @ApiOperation("获取子表管理详细信息")
    @SaCheckPermission("system:tableField:query")
    @GetMapping("/{id}")
    public R<FormTableFieldVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iFormTableFieldService.queryById(id));
    }

    /**
     * 新增子表管理
     */
    @ApiOperation("新增子表管理")
    @SaCheckPermission("system:tableField:add")
    @Log(title = "子表管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FormTableFieldBo bo, @RequestBody String json) {
        return toAjax(iFormTableFieldService.insertByBo(bo, json) ? 1 : 0);
    }

    /**
     * 修改子表管理
     */
    @ApiOperation("修改子表管理")
    @SaCheckPermission("system:tableField:edit")
    @Log(title = "子表管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FormTableFieldBo bo, @RequestBody String json) {
        return toAjax(iFormTableFieldService.updateByBo(bo, json) ? 1 : 0);
    }

    /**
     * 删除子表管理
     */
    @ApiOperation("删除子表管理")
    @SaCheckPermission("system:tableField:remove")
    @Log(title = "子表管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iFormTableFieldService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
