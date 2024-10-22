package com.ruoyi.contract.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.bo.ContractChangeFormBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.model.ContractUseSealModel;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.IContractReviewService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同变更单Controller
 *
 * @author fanhuibin
 * @date 2022-09-16
 */
@Validated
@Api(value = "合同变更单控制器", tags = {"合同变更单管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/changeForm")
public class ContractChangeFormController extends BaseController {

    private final IContractChangeFormService iContractChangeFormService;
    private final ContractDraftMapper draftMapper;
    private final IContractAuditService iContractAuditService;
    private final IContractReviewService iContractReviewService;

    /**
     * 查询可以变更的合同列表
     */
    @ApiOperation("查询可变更的合同列表")
    @SaCheckPermission("contract:changeForm:list")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftVo> list(ContractDraftBo bo, PageQuery pageQuery) {

        List<String> searchStatus = new ArrayList<String>();
        searchStatus.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        searchStatus.add(ContractEnums.ContractStatusEnums.suspend.getIndex());

        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.in(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotEmpty(bo.getContractStatus()), "a.contract_status", bo.getContractStatus());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.in("a.contract_status", searchStatus);
        lqw.eq("a.del_flag", "0");

        lqw.orderByDesc("a.create_time");
        Page<ContractDraftVo> result = draftMapper.pageContractWidthForm(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询可以变更的合同列表
     */
    @ApiOperation("查询我的变更单")
    @GetMapping("/changeList")
    public TableDataInfo<ContractChangeFormVo> list(ContractChangeFormBo bo, PageQuery pageQuery) {
        return iContractChangeFormService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取合同草拟详细信息
     */
    @ApiOperation("获取合同草拟详细信息")
    @SaCheckPermission("contract:changeForm:list")
    @GetMapping("/contract/{id}")
    public R<ContractDraftVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractChangeFormService.queryContractById(id));
    }

    /**
     * 获取变更明细
     */
    @ApiOperation("通过流程id获取变更明细")
    @GetMapping("/instance/{id}")
    public R<Map> getDetailByInstance(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractChangeFormService.queryByInstanceId(Long.valueOf(id)));
    }

    /**
     * 获取变更明细
     */
    @ApiOperation("移动端获取变更明细")
    @GetMapping("/mobile/{id}")
    public R<Map> getMobileDetail(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractChangeFormService.getMobileDetail(Long.valueOf(id)));
    }

    /**
     * 获取合同变更单详细信息
     */
    @ApiOperation("获取合同变更单详细信息")
    @SaCheckPermission("contract:changeForm:list")
    @GetMapping("/{id}")
    public R<ContractChangeFormVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractChangeFormService.queryById(id));
    }

    /**
     * 新增合同变更单
     */
    @ApiOperation("新增合同变更单")
    @SaCheckPermission("contract:changeForm:add")
    @Log(title = "合同变更单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractChangeFormBo bo) {
        return toAjax(iContractChangeFormService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改合同变更单
     */
    @ApiOperation("修改合同变更单")
    @SaCheckPermission("contract:changeForm:edit")
    @Log(title = "合同变更单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractChangeFormBo bo) {
        return toAjax(iContractChangeFormService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 审批成功
     */
    @ApiOperation("审批成功")
    @Log(title = "审批成功", businessType = BusinessType.INSERT)
    @SaCheckPermission("contract:contractDraft:add")
    @RepeatSubmit()
    @PostMapping("/auditSuccess")
    public R<Void> auditSuccess(@RequestBody ContractDraft draft) {
        iContractChangeFormService.auditSuccess(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 审批失败
     */
    @ApiOperation("审批失败")
    @Log(title = "审批失败", businessType = BusinessType.INSERT)
    @SaCheckPermission("contract:contractDraft:add")
    @RepeatSubmit()
    @PostMapping("/auditFail")
    public R<Void> auditFail(@RequestBody ContractDraft draft) {
        iContractChangeFormService.auditFail(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 撤销申请
     */
    @ApiOperation("撤销申请")
    @Log(title = "撤销申请", businessType = BusinessType.INSERT)
    @SaCheckPermission("contract:contractDraft:add")
    @RepeatSubmit()
    @PostMapping("/auditCancel")
    public R<Void> backToDraft(@RequestBody ContractDraftVo draft) {
        iContractChangeFormService.auditCancel(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 查询合同变更用章明细
     */
    @ApiOperation("查询变更用章明细")
    @SaCheckPermission("contract:contractDraft:add")
    @GetMapping("/getSeal/{id}")
    public R<List<ContractUseSealModel>> list(@PathVariable("id") String id) {
        List<ContractUseSealModel> result = iContractChangeFormService.queryUseSealByAuditId(id);
        return R.ok(result);
    }

    /**
     * 发起合同用印申请审批
     */
    @ApiOperation("提交变更用印审批单")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "提交变更用印审批单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/applyStamp")
    public R<Void> applyStamp(@RequestBody ContractChangeFormBo bo) {
        ContractChangeForm form = BeanUtil.toBean(bo, ContractChangeForm.class);
        iContractChangeFormService.applyStamp(form, LoginHelper.getLoginUser().getUserId().toString(),
            LoginHelper.getLoginUser().getNickName());
        return R.ok();
    }

    /**
     * 上传双章合同
     */
    @ApiOperation("上传双章合同")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "上传双章合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/uploadSealContract")
    public R<Void> uploadSealContract(@RequestBody ContractReviewBo bo) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CHANGE);
        iContractAuditService.uploadSealContract(bo);
        return R.ok();
    }

    /**
     * 复核通过
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同变更复核-通过")
    @PostMapping("/reviewPass")
    public R<Void> reviewPass(@RequestBody ContractReviewBo bo) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CHANGE);
        return toAjax(iContractReviewService.reviewPass(bo) ? 1 : 0);
    }

    /**
     * 复核不通过
     * 
     * @param bo
     * @return
     */
    @ApiOperation("合同变更复核-不通过")
    @PostMapping("/reviewRefuse")
    public R<Void> reviewRefuse(@RequestBody ContractReviewBo bo) {
        bo.setApplyType(ContractReview.APPLY_TYPE_CHANGE);
        return toAjax(iContractReviewService.reviewRefuse(bo) ? 1 : 0);
    }
}
