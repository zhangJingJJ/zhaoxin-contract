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
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesExportVo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;
import com.ruoyi.contract.service.IContractSaelNotesService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同用印记录Controller
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Validated
@Api(value = "合同用印记录控制器", tags = {"合同用印记录管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/saelNotes")
public class ContractSaelNotesController extends BaseController {

    private final IContractSaelNotesService iContractSaelNotesService;

    /**
     * 查询合同用印记录列表
     */
    @ApiOperation("查询合同用印记录列表")
    @SaCheckPermission("contract:saelNotes:list")
    @GetMapping("/list")
    public TableDataInfo<ContractSaelNotesVo> list(ContractSaelNotesBo bo, PageQuery pageQuery) {
        return iContractSaelNotesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同用印记录列表
     */
    @ApiOperation("导出合同用印记录列表")
    @SaCheckPermission("contract:saelNotes:export")
    @Log(title = "合同用印记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractSaelNotesBo bo, HttpServletResponse response) {
        List<ContractSaelNotesVo> list = iContractSaelNotesService.queryList(bo);
        List<ContractSaelNotesExportVo> listVo = BeanUtil.copyToList(list, ContractSaelNotesExportVo.class);
        ExcelUtil.exportExcel(listVo, "合同用印记录", ContractSaelNotesExportVo.class, response);
    }

    /**
     * 获取合同用印记录详细信息
     */
    @ApiOperation("获取合同用印记录详细信息")
    @SaCheckPermission("contract:saelNotes:query")
    @GetMapping("/{id}")
    public R<ContractSaelNotesVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractSaelNotesService.queryById(id));
    }

    /**
     * 新增合同用印记录
     */
    @ApiOperation("新增合同用印记录")
    @SaCheckPermission("contract:saelNotes:add")
    @Log(title = "合同用印记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractSaelNotesBo bo) {
        return toAjax(iContractSaelNotesService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同用印记录
     */
    @ApiOperation("修改合同用印记录")
    @SaCheckPermission("contract:saelNotes:edit")
    @Log(title = "合同用印记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractSaelNotesBo bo) {
        return toAjax(iContractSaelNotesService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除合同用印记录
     */
    @ApiOperation("删除合同用印记录")
    @SaCheckPermission("contract:saelNotes:remove")
    @Log(title = "合同用印记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String[] ids) {
        return toAjax(iContractSaelNotesService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }

}
