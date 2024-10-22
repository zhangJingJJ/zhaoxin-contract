package com.ruoyi.contract.controller;

import java.util.List;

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
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;
import com.ruoyi.contract.service.IContractReviewService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同复核Controller
 *
 * @author xiaolei
 * @date 2022-10-05
 */
@Validated
@Api(value = "合同复核控制器", tags = {"合同复核管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/review")
public class ContractReviewController extends BaseController {

    private final IContractReviewService iContractReviewService;

    /**
     * 查询所有复核列表
     */
    @ApiOperation("查询合同复核列表")
    @SaCheckPermission("contract:review:list")
    @GetMapping("/all")
    public TableDataInfo<ContractReviewVo> all(ContractReviewBo bo, PageQuery pageQuery) {
        return iContractReviewService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询合同复核列表
     */
    @ApiOperation("查询合同复核列表")
    @SaCheckPermission("contract:review:list")
    @GetMapping("/list")
    public TableDataInfo<ContractReviewVo> list(ContractReviewBo bo, PageQuery pageQuery) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CONTRACT);
        return iContractReviewService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询变更复核列表
     */
    @ApiOperation("查询合同复核列表")
    @SaCheckPermission("contract:review:list")
    @GetMapping("/changeList")
    public TableDataInfo<ContractReviewVo> changeList(ContractReviewBo bo, PageQuery pageQuery) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CHANGE);
        return iContractReviewService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出合同复核列表
     */
    @ApiOperation("导出合同复核列表")
    @SaCheckPermission("contract:review:export")
    @Log(title = "合同复核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractReviewBo bo, HttpServletResponse response) {
        List<ContractReviewVo> list = iContractReviewService.queryList(bo);
        ExcelUtil.exportExcel(list, "合同复核", ContractReviewVo.class, response);
    }

    /**
     * 获取合同复核详细信息
     */
    @ApiOperation("获取合同复核详细信息")
    @SaCheckPermission("contract:review:query")
    @GetMapping("/{id}")
    public R<ContractReviewVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractReviewService.queryById(id));
    }

    /**
     * 新增合同复核
     */
    @ApiOperation("新增合同复核")
    @SaCheckPermission("contract:review:add")
    @Log(title = "合同复核", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractReviewBo bo) {
        return toAjax(iContractReviewService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同复核
     */
    @ApiOperation("修改合同复核")
    @SaCheckPermission("contract:review:edit")
    @Log(title = "合同复核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractReviewBo bo) {
        return toAjax(iContractReviewService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 复核通过
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同复核-通过")
    @SaCheckPermission("contract:review:edit")
    @PostMapping("/reviewPass")
    public R<Void> reviewPass(@RequestBody ContractReviewBo bo) {
        return toAjax(iContractReviewService.reviewPass(bo) ? 1 : 0);
    }

    /**
     * 复核不通过
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同复核-不通过")
    @SaCheckPermission("contract:review:edit")
    @PostMapping("/reviewRefuse")
    public R<Void> reviewRefuse(@RequestBody ContractReviewBo bo) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CONTRACT);
        return toAjax(iContractReviewService.reviewRefuse(bo) ? 1 : 0);
    }

    /**
     * 变更负责人
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同复核-变更负责人")
    @SaCheckPermission("contract:review:edit")
    @PostMapping("/contractCharge")
    public R<Void> contractCharge(@RequestBody ContractReviewBo bo) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CONTRACT);
        return toAjax(iContractReviewService.contractCharge(bo) ? 1 : 0);
    }

}
