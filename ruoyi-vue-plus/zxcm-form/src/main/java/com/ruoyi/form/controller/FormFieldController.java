package com.ruoyi.form.controller;

import java.util.List;
import java.util.ArrayList;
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
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.domain.vo.FormTableFieldVo;
import com.ruoyi.form.domain.bo.FormFieldBo;
import com.ruoyi.form.domain.bo.FormTableFieldBo;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormTableFieldService;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiOperation;

/**
 * 元素管理Controller
 *
 * @author fanhuibin
 * @date 2022-07-14
 */
@Validated
@Api(value = "元素管理控制器", tags = {"元素管理管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/field")
public class FormFieldController extends BaseController {

    private final IFormFieldService iFormFieldService;
    private final IFormTableFieldService formFieldTableService;

    /**
     * 查询元素管理列表
     */
    @ApiOperation("查询元素管理列表")
    @GetMapping("/list")
    public TableDataInfo<FormFieldVo> list(FormFieldBo bo, PageQuery pageQuery) {
        TableDataInfo<FormFieldVo> result = iFormFieldService.queryPageList(bo, pageQuery);
        List<FormTableFieldVo> tableFields = formFieldTableService.queryList(new FormTableFieldBo());
        for(FormFieldVo field : result.getRows()) {
        	List<FormTableFieldVo> children = new ArrayList<FormTableFieldVo>();
        	for(FormTableFieldVo tableField : tableFields) {
        		if(tableField.getFieldId().equals(field.getId())) {
        			children.add(tableField);
        		}
        	}

        	field.setChildren(children);
        	if(children.size() > 0) {
        		field.setHasChildren(true);
        	}
        }

        return result;
    }

    /**
     * 查询全部元素
     */
    @ApiOperation("查询全部元素管理")
    @GetMapping("/listAll")
    public R listALl(HttpServletResponse response) {
        List<FormFieldVo> list = iFormFieldService.queryList(new FormFieldBo());
        return R.ok(list);
    }
    
    @ApiOperation("查询全部签约方字段库")
    @GetMapping("/listSubjectFields")
    public R listSubjectFields(FormFieldBo bo) {
        List<FormFieldVo> list = iFormFieldService.getSubjectField();
        return R.ok(list);
    }
    
    /**
     * 查询字段库
     */
    @ApiOperation("查询全部字段库")
    @GetMapping("/listFields")
    public R listFields(FormFieldBo bo) {
        List<FormFieldVo> list = iFormFieldService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 导出元素管理列表
     */
    @ApiOperation("导出元素管理列表")
    @SaCheckPermission("system:field:export")
    @Log(title = "元素管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FormFieldBo bo, HttpServletResponse response) {
        List<FormFieldVo> list = iFormFieldService.queryList(bo);
        ExcelUtil.exportExcel(list, "元素管理", FormFieldVo.class, response);
    }

    /**
     * 获取元素管理详细信息
     */
    @ApiOperation("获取元素管理详细信息")
    @SaCheckPermission("system:field:query")
    @GetMapping("/{id}")
    public R<FormFieldVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(iFormFieldService.queryById(id));
    }

    /**
     * 新增元素管理
     */
    @ApiOperation("新增元素管理")
    @SaCheckPermission("system:field:add")
    @Log(title = "元素管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FormFieldBo bo, @RequestBody String json) {
        return toAjax(iFormFieldService.insertByBo(bo, json) ? 1 : 0);
    }

    /**
     * 修改元素管理
     */
    @ApiOperation("修改元素管理")
    @SaCheckPermission("system:field:edit")
    @Log(title = "元素管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FormFieldBo bo, @RequestBody String json) {
        return toAjax(iFormFieldService.updateByBo(bo, json) ? 1 : 0);
    }

    /**
     * 删除元素管理
     */
    @ApiOperation("删除元素管理")
    @SaCheckPermission("system:field:remove")
    @Log(title = "元素管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable Long[] ids) {
        return toAjax(iFormFieldService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

    /**
     * 关联字段下拉框
     */
    @ApiOperation("模板元素-关联字段下拉框")
    @GetMapping("/getAllInputType")
    public R<List<FormFieldVo>> getAllInputType() {
        return R.ok(iFormFieldService.getAllInputType());
    }

}
