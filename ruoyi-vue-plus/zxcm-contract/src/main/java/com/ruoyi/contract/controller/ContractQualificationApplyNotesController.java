package com.ruoyi.contract.controller;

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
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesExportVo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;
import com.ruoyi.contract.service.IContractQualificationApplyNotesService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 资质申请记录Controller
 *
 * @author ruoyi
 * @date 2024-06-18
 */
@Validated
@Api(value = "资质申请记录控制器", tags = {"资质申请记录管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/qualificationApplyNotes")
public class ContractQualificationApplyNotesController extends BaseController {

    private final IContractQualificationApplyNotesService iContractQualificationApplyNotesService;

    /**
     * 查询资质申请记录列表
     */
    @ApiOperation("查询资质申请记录列表")
    @SaCheckPermission("contract:qualificationApplyNotes:list")
    @GetMapping("/list")
    public TableDataInfo<ContractQualificationApplyNotesVo> list(ContractQualificationApplyNotesBo bo, PageQuery pageQuery) {
        return iContractQualificationApplyNotesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出资质申请记录列表
     */
    @ApiOperation("导出资质申请记录列表")
    @SaCheckPermission("contract:qualificationApplyNotes:export")
    @Log(title = "合同用印记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractQualificationApplyNotesBo bo, HttpServletResponse response) {
        List<ContractQualificationApplyNotesVo> list = iContractQualificationApplyNotesService.queryList(bo);
        List<ContractQualificationApplyNotesExportVo> listVo = BeanUtil.copyToList(list, ContractQualificationApplyNotesExportVo.class);
        ExcelUtil.exportExcel(listVo, "资质申请记录", ContractQualificationApplyNotesExportVo.class, response);
    }

    /**
     * 获取资质申请记录详细信息
     */
    @ApiOperation("获取资质申请记录详细信息")
    @SaCheckPermission("contract:qualificationApplyNotes:query")
    @GetMapping("/{id}")
    public R<ContractQualificationApplyNotesVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") String id) {
        return R.ok(iContractQualificationApplyNotesService.queryById(id));
    }

    /**
     * 新增资质申请记录
     */
    @ApiOperation("新增资质申请记录")
    @SaCheckPermission("contract:qualificationApplyNotes:add")
    @Log(title = "资质申请记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractQualificationApplyNotesBo bo) {
        return toAjax(iContractQualificationApplyNotesService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改资质申请记录
     */
    @ApiOperation("修改资质申请记录")
    @SaCheckPermission("contract:qualificationApplyNotes:edit")
    @Log(title = "资质申请记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractQualificationApplyNotesBo bo) {
        return toAjax(iContractQualificationApplyNotesService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除资质申请记录
     */
    @ApiOperation("删除资质申请记录")
    @SaCheckPermission("contract:qualificationApplyNotes:remove")
    @Log(title = "资质申请记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable String[] ids) {
        return toAjax(iContractQualificationApplyNotesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
