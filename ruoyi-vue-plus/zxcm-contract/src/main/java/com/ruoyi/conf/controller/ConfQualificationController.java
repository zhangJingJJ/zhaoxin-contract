package com.ruoyi.conf.controller;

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
import com.ruoyi.conf.domain.vo.ConfQualificationVo;
import com.ruoyi.conf.domain.bo.ConfQualificationBo;
import com.ruoyi.conf.service.IConfQualificationService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 资质信息Controller
 *
 * @author ruoyi
 * @date 2024-06-13
 */
@Validated
@Api(value = "资质信息控制器", tags = {"资质信息管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/conf/qualification")
public class ConfQualificationController extends BaseController {

    private final IConfQualificationService iConfQualificationService;

    /**
     * 查询资质信息列表
     */
    @ApiOperation("查询资质信息列表")
    @SaCheckPermission("conf:qualification:list")
    @GetMapping("/list")
    public TableDataInfo<ConfQualificationVo> list(ConfQualificationBo bo, PageQuery pageQuery) {
        return iConfQualificationService.queryPageList(bo, pageQuery);
    }


    /**
     * 获取资质信息详细信息
     */
    @ApiOperation("获取资质信息详细信息")
    @SaCheckPermission("conf:qualification:query")
    @GetMapping("/{id}")
    public R<ConfQualificationVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") String id) {
        return R.ok(iConfQualificationService.queryById(id));
    }

    /**
     * 新增资质信息
     */
    @ApiOperation("新增资质信息")
    @SaCheckPermission("conf:qualification:add")
    @Log(title = "资质信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ConfQualificationBo bo) {
        return toAjax(iConfQualificationService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改资质信息
     */
    @ApiOperation("修改资质信息")
    @SaCheckPermission("conf:qualification:edit")
    @Log(title = "资质信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ConfQualificationBo bo) {
        return toAjax(iConfQualificationService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除资质信息
     */
    @ApiOperation("删除资质信息")
    @SaCheckPermission("conf:qualification:remove")
    @Log(title = "资质信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable String[] ids) {
        return toAjax(iConfQualificationService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
