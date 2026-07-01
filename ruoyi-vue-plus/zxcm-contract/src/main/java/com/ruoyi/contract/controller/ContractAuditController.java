/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.contract.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.druid.util.StringUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractAuditFormBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractRemarksBo;
import com.ruoyi.contract.domain.bo.ContractSealUploadBo;
import com.ruoyi.contract.domain.vo.ContractAuditFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractRemarksVo;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractRemarksService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 合同审批单Controller
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */
@Validated
@Api(value = "合同审批申请", tags = {"合同审批申请管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractAudit")
public class ContractAuditController extends BaseController {

    private final IContractAuditFormService iContractAuditFormService;
    private final IContractAuditService iContractAuditService;
    private final IConfProjectService iConfProjectService;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final ITContractCounterpartService iTContractCounterpartService;
    private final ContractDraftMapper contractDraftMapper;
    private final IContractRemarksService iContractRemarksService;

    /**
     * 查询合同审批列表
     */
    @ApiOperation("查询合同审批列表")
    @GetMapping("/list")
    public TableDataInfo<ContractDraftVo> list(ContractDraftBo bo, PageQuery pageQuery) {

        return iContractAuditService.queryPageList(bo, pageQuery);
    }
    
    @ApiOperation("查询签约主体")
    @PostMapping("/searchSubject")
    public R<List<TSigningSubjectVo>> searchConfig(@RequestBody JSONObject json) {
        String text = json.getStr("text");
        TSigningSubjectBo bo = new TSigningSubjectBo();
        bo.setSigningSubjectName(text);
        bo.setStatus("0"); // 可用状态
        List<TSigningSubjectVo> list = iTSigningSubjectService.queryList(bo);
        return R.ok(list);
    }

    @ApiOperation("查询相对方")
    @PostMapping("/searchPartner")
    public R<List<TContractCounterpartVo>> searchPartner(@RequestBody JSONObject json) {
        String text = json.getStr("text");
        TContractCounterpartBo bo = new TContractCounterpartBo();
        bo.setContractCounterpartName(text);
        List<TContractCounterpartVo> list = iTContractCounterpartService.queryList(bo);
        return R.ok(list);
    }

    @ApiOperation("通过id查询相对方和签约主体")
    @PostMapping("/searchMerchantById")
    public R<Map<String, Object>> searchMerchantById(@RequestBody JSONObject json) {
        String partner = json.getStr("partner");
        String subject = json.getStr("subject");

        List<TSigningSubjectVo> subjectList = new ArrayList<TSigningSubjectVo>();
        List<TContractCounterpartVo> partnerList = new ArrayList<TContractCounterpartVo>();

        JSONArray partnerIds = JSONUtil.parseArray(partner);
        JSONArray subjectIds = JSONUtil.parseArray(subject);

        for (int i = 0; i < partnerIds.size(); i++) {
            String partnerId = partnerIds.getStr(i);
            partnerList.add(this.iTContractCounterpartService.queryById(partnerId));
        }

        for (int i = 0; i < subjectIds.size(); i++) {
            String subjectId = subjectIds.getStr(i);
            subjectList.add(this.iTSigningSubjectService.queryById(subjectId));
        }
        Map<String, Object> map = new HashMap<String, Object>();
        map.put("partner", partnerList);
        map.put("subject", subjectList);

        return R.ok(map);
    }

    @ApiOperation("查询项目")
    @PostMapping("/searchProject")
    public R<List<ConfProjectVo>> searchProject(@RequestBody JSONObject json) {
        String text = json.getStr("text");
        String status = json.getStr("status");
        ConfProjectBo bo = new ConfProjectBo();
        bo.setProjectName(text);
        bo.setStatus(status);
        List<ConfProjectVo> list = iConfProjectService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 获取合同审批单详细信息
     */
    @ApiOperation("获取合同审批单详细信息")
    @SaCheckPermission("contract:contractDraft:add")
    @GetMapping("/{id}")
    public R<ContractAuditFormVo> getInfo(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") Long id) {
        return R.ok(iContractAuditFormService.queryById(id));
    }

    /**
     * 审批成功
     */
    @ApiOperation("审批成功")
    @SaCheckPermission("contract:contract:audit")
    @Log(title = "审批成功", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/auditSuccess")
    public R<Void> auditSuccess(@RequestBody ContractDraft draft) {
        iContractAuditService.complete(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 审批失败
     */
    @ApiOperation("审批失败")
    @SaCheckPermission("contract:contract:audit")
    @Log(title = "审批失败", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/auditFail")
    public R<Void> auditFail(@RequestBody ContractDraft draft) {
        iContractAuditService.reject(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 重新编辑
     */
    @ApiOperation("重新编辑")
    @SaCheckPermission("contract:contractDraft:backToDraft")
    @Log(title = "重新编辑", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/backToDraft")
    public R<Void> backToDraft(@RequestBody ContractDraft draft) {
        iContractAuditService.backToDraft(Long.valueOf(draft.getId()));
        return R.ok();
    }

    /**
     * 保存审批单
     */
    @ApiOperation("提交合同审批单")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "保存合同审批单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    // @VLicense
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractAuditFormBo bo) {
        ContractAuditForm form = BeanUtil.toBean(bo, ContractAuditForm.class);
        return toAjax(iContractAuditService.saveForm(form) ? 1 : 0);
    }

    /**
     * 发起审批
     */
    @ApiOperation("提交合同审批单")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "保存合同审批单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("beginAudit")
    // @VLicense
    public R<Void> beginAudit(@RequestBody ContractAuditFormBo bo) {
        iContractAuditService.beginAudit(bo.getContractId().toString());
        return R.ok();
    }

    /**
     * 发起用印（盖章）
     */
    @ApiOperation("发起用印")
    @SaCheckPermission("contract:contractDraft:add")
    @Log(title = "发起用印", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/applyStamp")
    public R<Void> applyStamp(@RequestBody JSONObject json) {
        String contractId = json.getStr("contractId");
        iContractAuditService.applyStamp(contractId);
        return R.ok();
    }

    /**
     * 查询用印明细（开源版精简了用印登记，返回空列表，仅用于发起盖章确认）
     */
    @ApiOperation("查询用印明细")
    @SaCheckPermission("contract:contractDraft:add")
    @GetMapping("/getSeal/{id}")
    public R<List<Object>> getSeal(@PathVariable("id") String id) {
        return R.ok(new ArrayList<Object>());
    }

    /**
     * 上传双章合同
     */
    @ApiOperation("上传双章合同")
    @SaCheckPermission("contract:contractDraft:uploadStampedContract")
    @Log(title = "上传双章合同", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/uploadSealContract")
    public R<Void> uploadSealContract(@Validated @RequestBody ContractSealUploadBo bo) {
        iContractAuditService.uploadSealContract(bo);
        return R.ok();
    }

    /**
     * 查询备注明细
     */
    @ApiOperation("查询合同备注明细")
    @SaCheckPermission("contract:contractDraft:trace")
    @GetMapping("/getRemarks/{id}")
    public R<List<ContractRemarksVo>> getRemarksList(@PathVariable("id") String id) {
        ContractRemarksBo bo = new ContractRemarksBo();
        bo.setContractId(Long.valueOf(id));
        List<ContractRemarksVo> result = iContractRemarksService.queryList(bo);
        return R.ok(result);
    }

    /**
     * 合同作废
     */
    @ApiOperation("合同作废")
    @SaCheckPermission("contract:contractDraft:stampCancel")
    @Log(title = "合同作废", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/cancelContract")
    public R<Void> cancelContract(@RequestBody ContractDraftBo draft) {
        iContractAuditService.cancelContract(draft);
        return R.ok();
    }

    /**
     * 合同续期
     */
    @ApiOperation("合同续期预览")
    @SaCheckPermission("contract:contractDraft:renewal")
    @GetMapping("/renewInfo/{contractId}")
    public R<Map<String, String>> renewInfo(@PathVariable String contractId) {
        ContractDraft draft = this.contractDraftMapper.selectById(contractId);
        if (draft.getEndTime() == null) {
            throw new ServiceException("该合同没有设置截止时间，请手动输入截止时间");
        }
        Date newEndTime = DateUtil.offset(draft.getEndTime(), DateField.YEAR, 1);
        Map<String, String> map = new HashMap<String, String>();
        map.put("newEndTime", DateUtil.format(newEndTime, "yyyy-MM-dd"));
        return R.ok(map);
    }

    /**
     * 合同续期
     */
    @ApiOperation("合同续期")
    @SaCheckPermission("contract:contractDraft:renewal")
    @PostMapping("/renew/{contractId}")
    @Log(title = "合同续期", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @Transactional
    public R<Map<String, String>> renew(@PathVariable String contractId, @RequestBody String json) {
        JSONObject object = JSONUtil.parseObj(json);
        if (!object.containsKey("newEndTime")) {
            throw new ServiceException("合同截止时间不能为空");
        }
        if (StringUtils.isEmpty(object.getStr("newEndTime"))) {
            throw new ServiceException("合同截止时间不能为空");
        }
        ContractDraft draft = this.contractDraftMapper.selectById(contractId);
        Date newEndTime = DateUtil.parse(object.getStr("newEndTime"), "yyyy-MM-dd");
        if (newEndTime.getTime() - draft.getEffectiveTime().getTime() < 0) {
            throw new ServiceException("合同截止时间不能小于合同开始时间");
        }
        draft.setEndTime(newEndTime);
        this.contractDraftMapper.updateById(draft);
        return R.ok();
    }
}
