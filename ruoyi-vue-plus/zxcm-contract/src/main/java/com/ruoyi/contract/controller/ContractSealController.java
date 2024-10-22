package com.ruoyi.contract.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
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
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.vo.ContractSealVo;
import com.ruoyi.contract.model.ContractUseSealNotesModel;
import com.ruoyi.contract.service.IContractSealService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 用印管理Controller
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Validated
@Api(value = "用印管理控制器", tags = {"用印管理管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/seal")
public class ContractSealController extends BaseController {

    private final IContractSealService iContractSealService;

    /**
     * 查询用印列表（合并变更和普通用印）
     */
    @ApiOperation("查询用印管理列表（合并）")
    @SaCheckPermission("contract:seal:list")
    @GetMapping("/allList")
    public TableDataInfo<ContractSealVo> allList(ContractSealBo bo, PageQuery pageQuery) {
        return iContractSealService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询用印管理列表
     */
    @ApiOperation("查询用印管理列表")
    @SaCheckPermission("contract:seal:list")
    @GetMapping("/list")
    public TableDataInfo<ContractSealVo> list(ContractSealBo bo, PageQuery pageQuery) {
        bo.setApplyType(ContractSeal.APPLY_TYPE_CONTRACT);
        return iContractSealService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询变更用印管理列表
     */
    @ApiOperation("查询用印管理列表")
    @SaCheckPermission("contract:seal:list")
    @GetMapping("/changeList")
    public TableDataInfo<ContractSealVo> changeList(ContractSealBo bo, PageQuery pageQuery) {
        bo.setApplyType(ContractSeal.APPLY_TYPE_CHANGE);
        return iContractSealService.queryChangePageList(bo, pageQuery);
    }

    /**
     * 导出用印管理列表
     */
    @ApiOperation("导出用印管理列表")
    @SaCheckPermission("contract:seal:export")
    @Log(title = "用印管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractSealBo bo, HttpServletResponse response) {
        List<ContractSealVo> list = iContractSealService.queryList(bo);
        ExcelUtil.exportExcel(list, "用印管理", ContractSealVo.class, response);
    }

    /**
     * 获取用印管理详细信息
     */
    @ApiOperation("获取用印管理详细信息")
    @SaCheckPermission("contract:seal:query")
    @GetMapping("/{id}")
    public R<ContractSealVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractSealService.queryById(id));
    }

    /**
     * 修改用印管理
     */
    @ApiOperation("修改用印管理")
    @SaCheckPermission("contract:seal:edit")
    @Log(title = "用印管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractSealBo bo) {
        return toAjax(iContractSealService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 确认签署
     * 
     * @param bo
     * @return
     * @throws IllegalAccessException 
     */
    @ApiOperation("合同用印登记-确认签署")
    @SaCheckPermission("contract:seal:edit")
    @PostMapping("/sealRegisterPass")
    public R<Void> sealRegisterPass(@RequestBody ContractSealBo bo) throws IllegalAccessException {

        return toAjax(iContractSealService.sealRegisterPass(bo) ? 1 : 0);
    }

    /**
     * 拒绝签署
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同用印登记-拒绝签署")
    @SaCheckPermission("contract:seal:edit")
    @PostMapping("/sealRegisterRefuse")
    public R<Void> sealRegisterRefuse(@RequestBody ContractSealBo bo) {

        return toAjax(iContractSealService.sealRegisterRefuse(bo) ? 1 : 0);
    }

    /**
     * 获取用印登记详情
     * 
     * @param id
     * @return
     */
    @ApiOperation("获取用印登记详情")
    @SaCheckPermission("contract:seal:query")
    @GetMapping("/getSeal/{id}")
    public R<Map<String, List<ContractUseSealNotesModel>>>
        getSealById(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {

        return R.ok(iContractSealService.queryUseSeal(id));
    }
}
