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

package com.ruoyi.contract.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.BankInfo;
import com.ruoyi.conf.domain.vo.ContactInfo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractDraftPartnerids;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.bo.ContractSealUploadBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.enums.ContractEnums.StampStatusEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractDraftPartneridsMapper;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.event.AuditFlowEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.report.domain.bo.ContractDraftDetailSign;
import com.ruoyi.report.domain.bo.TContractCounterpartExBo;
import com.ruoyi.report.domain.bo.TSigningSubjectExBo;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.ContractDraftDetailClause;
import com.ruoyi.util.officeUtil.DocContent;
import com.ruoyi.util.officeUtil.DocMergeUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import io.netty.util.internal.StringUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ContractAuditServiceImpl implements IContractAuditService {

    private final ContractAuditFormMapper baseMapper;
    private final ContractDraftMapper draftMapper;
    private final ContractDraftMapper contractDraftMapper;
    private final ITContractCounterpartService iTContractCounterpartService;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final ContractAuditFormMapper contractAuditFormMapper;
    private final IContractDraftFilesService contractDraftFilesService;
    public static final String BILL_CODE = "APPROVE_ORDER_RULE";
    private final IConfBillRuleService confBillRuleService;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private final ISysUserService iSysUserService;
    private final ContractDraftPartneridsMapper contractDraftPartneridsMapper;
    private final ISysDeptService sysDeptService;
    /**
     * 用户可用状态为“不可用”
     */
    private static final String USER_STATUS = "1";
    private final IConfBillRuleService iConfBillRuleService;
    private static final String CODE = "CODE_RULE";
    private static final String CODE_SUB = "SUB_CODE_RULE";
    private static final String CODE_SP = "SP_CODE_RULE";
    private final IFormService formService;
    private final IContractDraftService contractDraftService;

    /**
     * 查询我的合同。
     * 仅展示当前登录人提交后的全部状态合同；全局数据权限视角由合同台账承担。
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = new QueryWrapper<ContractDraft>();

        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getSubjectNames()), "a.subject_names", bo.getSubjectNames());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), "a.contract_type", bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractStatus()), "a.contract_status", bo.getContractStatus());
        lqw.in(bo.getContractStatusArray() != null && !bo.getContractStatusArray().isEmpty(), "a.contract_status",
            bo.getContractStatusArray());
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), "a.inouttype", bo.getInouttype());
        lqw.like(StringUtils.isNotEmpty(bo.getDrafterName()), "a.drafter_name", bo.getDrafterName());
        between(lqw, "b.create_time", bo.getCreateTimeRange());
        between(lqw, "a.effective_time", bo.getEffectiveTimeRange());
        between(lqw, "a.end_time", bo.getEndTimeRange());
        applyMyContractOrder(lqw, pageQuery);
        lqw.orderByAsc("a.id");

        lqw.eq("a.drafter_id", LoginHelper.getUserId().toString());
        lqw.ne("a.contract_status", ContractEnums.ContractStatusEnums.draft.getIndex());
        lqw.eq("a.del_flag", "0");
        Page<ContractDraft> page = pageQuery.build();
        page.orders().clear();
        Page<ContractDraftVo> result = draftMapper.selectDraftAuditPage(page, lqw);

        return TableDataInfo.build(result);
    }

    private void between(QueryWrapper<ContractDraft> lqw, String column, List<Long> range) {
        if (range != null && range.size() == 2 && range.get(0) != null && range.get(1) != null) {
            lqw.between(column, new Date(range.get(0)), new Date(range.get(1)));
        }
    }

    private void applyMyContractOrder(QueryWrapper<ContractDraft> lqw, PageQuery pageQuery) {
        String column = myContractOrderColumn(pageQuery.getOrderByColumn());
        String order = pageQuery.getIsAsc();
        if (column != null && ("ascending".equals(order) || "asc".equalsIgnoreCase(order))) {
            lqw.orderByAsc(column);
            return;
        }
        if (column != null && ("descending".equals(order) || "desc".equalsIgnoreCase(order))) {
            lqw.orderByDesc(column);
            return;
        }
        lqw.orderByDesc("b.create_time");
    }

    private String myContractOrderColumn(String prop) {
        if (StringUtils.isBlank(prop)) {
            return null;
        }
        switch (prop) {
            case "contractName":
                return "a.contract_name";
            case "contractCode":
                return "a.contract_code";
            case "subjectNames":
                return "a.subject_names";
            case "partnerNames":
                return "a.partner_names";
            case "contractTypeName":
                return "a.contract_type_name";
            case "contractStatus":
                return "a.contract_status";
            case "inouttype":
                return "a.inouttype";
            case "auditCreateTime":
                return "b.create_time";
            case "effectiveTime":
                return "a.effective_time";
            case "endTime":
                return "a.end_time";
            default:
                return null;
        }
    }
    
    @Override
    @Transactional
    public boolean saveForm(ContractAuditForm form) {
        ContractDraft contract = contractDraftMapper.selectById("" + form.getContractId());
        ContractAuditForm add = BeanUtil.toBean(form, ContractAuditForm.class);

        // 判断当前的合同是否又审批单，如果有审批单，并且审批单未提交，沿用当前审批单
        if (contract.getAuditId() != null) {
            ContractAuditForm oldForm = this.contractAuditFormMapper.selectById(contract.getAuditId());
            if (oldForm.getAuditStatus().equals(ContractEnums.ApproveStatusEnums.none.getIndex())) {
                add.setId(oldForm.getId());
            }
        }

        // 解析签约方
        if (StringUtils.isNotEmpty(form.getMerchant())) {
            ContractDraftDetailSign sign = JsonUtil.getJsonToBean(form.getMerchant(), ContractDraftDetailSign.class);
            if (sign.getSfs() != null) {
                List<String> names =
                    sign.getSfs().stream().map(TSigningSubjectExBo::getSigningSubjectName).collect(Collectors.toList());
                List<String> ids = sign.getSfs().stream().map(TSigningSubjectExBo::getId).collect(Collectors.toList());
                add.setSubjects(JsonUtil.getObjectToString(ids));
                add.setSubjectNames(StringUtils.join(names, "、"));
                contract.setSubjects(JsonUtil.getObjectToString(ids));
                contract.setSubjectNames(StringUtils.join(names, "、"));
            }
            // 相对方的信息
            if (sign.getCfs() != null) {
                List<String> names = sign.getCfs().stream().map(TContractCounterpartBo::getContractCounterpartName)
                    .collect(Collectors.toList());
                List<String> ids =
                    sign.getCfs().stream().map(TContractCounterpartBo::getId).collect(Collectors.toList());
                add.setPartnerNames(StringUtils.join(names, "、"));
                add.setPartners(JsonUtil.getObjectToString(ids));
                contract.setPartnerNames(StringUtils.join(names, "、"));
                contract.setPartners(JsonUtil.getObjectToString(ids));
            }
        }
        contract.setMerchant(form.getMerchant());

        // 解析条款
        String clauseStr = form.getClauses();
        List<ContractDraftDetailClause> clauses = JSON.parseArray(clauseStr, ContractDraftDetailClause.class);
        if (clauses != null && clauses.size() > 0) {
            add.setClauses(form.getClauses());
            contract.setClauses(add.getClauses());
        }

        // 验证签约主体不能为空
        if (StringUtils.isEmpty(add.getSubjects()) || add.getSubjects().equals("[]")) {
            throw new ServiceException("签约主体不能为空");
        }

        // 验证相对方不能为空
        if (StringUtils.isEmpty(add.getPartners()) || add.getPartners().equals("[]")) {
            throw new ServiceException("合作方不能为空");
        }

        // 验证结束时间类型
        if (StringUtils.isEmpty(add.getEndTimeType())) {
            throw new ServiceException("结束时间类型不能为空");
        }

        // 固定期限合同必须有截止时间
        if (add.getEndTimeType().equals("fixed") && add.getEndTime() == null) {
            throw new ServiceException("合同截止时间不能为空");
        }
        // 无固定期限合同，忽略截止时间
        if (add.getEndTimeType().equals("open")) {
            add.setEndTime(null);
        }
        // 判断是否是存量合同，存量合同可以修改，审核的合同不允许修改
        if (contract.getContractStock().equals("0")) {
            // 合同状态为拟定中或者审核中才能修改
            if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())
                && !contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
                throw new ServiceException("审核之后的合同不允许修改");
            }
        }
        // 协同状态是未协同或者协同已经结束
        if (contract.getCoordinationStatus().equals(ContractEnums.CoordinationStatusEnums.progess.getIndex())) {
            throw new ServiceException("合同还在协同中，请先结束协同再发起审批");
        }

        // 审批的流程单号不能为空
        if (StringUtils.isEmpty(add.getInstanceDefKey())) {
            throw new ServiceException("请选择要使用的流程");
        }

        // 合同结束时间不为空的话，结束时间不能小于开始时间
        if (form.getEndTime() != null) {
            if (form.getEndTime().getTime() - form.getEffectiveTime().getTime() < 0) {
                throw new ServiceException("合同截止时间不能小于合同的生效时间");
            }
        }

        // 查询关联合同信息
        if (StringUtils.isNotEmpty(form.getRelatedContractId())) {
            ContractDraft related = this.draftMapper.selectById(form.getRelatedContractId());
            add.setRelatedContractCode(related.getContractCode());
            add.setRelatedContractId(related.getId());
            add.setRelatedContractName(related.getContractName());
            add.setRelatedTime(new Date());
            add.setRelatedType(contract.getRelatedType());
            contract.setRelatedContractCode(related.getContractCode());
            contract.setRelatedContractId(related.getId());
            contract.setRelatedContractName(related.getContractName());
            contract.setRelatedTime(new Date());
        }

        // 非主合同必须有关联合同
        if (!add.getRelatedType().equals("main") && StringUtils.isEmpty(add.getRelatedContractId())) {
            throw new ServiceException("子合同与补充协议必须选择关联合同");
        }

        if (StringUtils.isEmpty(form.getTax())) {
            contract.setTax(null);
            add.setTax(null);
        }
        // 校验税率数据
        if (StringUtils.isNotEmpty(form.getTax())) {
            // if (!TaxUtil.validate(form.getTax(), form.getAmount(),
            // form.getTaxAmount().toString(),
            // form.getExcludeTaxAmount().toString())) {
            // throw new ServiceException("校验税率数据失败");
            // }
            add.setTax(form.getTax());
            add.setTaxAmount(form.getTaxAmount());
            add.setExcludeTaxAmount(form.getExcludeTaxAmount());
            add.setInvoiceType(form.getInvoiceType());
            contract.setTax(form.getTax());
            contract.setTaxAmount(form.getTaxAmount());
            contract.setExcludeTaxAmount(form.getExcludeTaxAmount());
            contract.setInvoiceType(form.getInvoiceType());
        }

        // 设置发起人和发起部门信息，不能以用户提交的为主
        add.setApplyUserId("" + LoginHelper.getUserId());
        add.setApplyUserName(LoginHelper.getLoginUser().getNickName());
        add.setApplyDept(form.getApplyDept());
        SysDept dept = sysDeptService.selectDeptById(Long.valueOf(form.getApplyDept()));
        add.setApplyDeptName(dept.getDeptName());
        // 补充签约主体、相对方的名称
        List<String> subjectIds = JsonUtils.parseArray(add.getSubjects(), String.class);
        StringBuffer names = new StringBuffer();
        for (String l : subjectIds) {
            names.append(iTSigningSubjectService.queryById(l).getSigningSubjectName());
            names.append("、");
        }
        add.setSubjectNames(names.substring(0, names.length() - 1));

        // 补充相对方信息
        List<String> partnerIds = JsonUtils.parseArray(add.getPartners(), String.class);
        StringBuffer partnerNames = new StringBuffer();
        for (String l : partnerIds) {
            partnerNames.append(iTContractCounterpartService.queryById(l).getContractCounterpartName());
            partnerNames.append("、");
        }
        add.setPartnerNames(partnerNames.substring(0, partnerNames.length() - 1));

        // 如果inouttype==0，金额设置为0
        if (add.getInouttype().equals("0")) {
            add.setAmount("0");
        }

        // 判断合同是否生成了编号，如果没有就生成编号
        if (StringUtils.isEmpty(contract.getContractCode()) && StringUtils.isEmpty(form.getContractCode())) {
            JSONArray subjectArray = JSONUtil.parseArray(contract.getSubjects());
            JSONArray contractTypeArray = JSONUtil.parseArray(contract.getContractType());
            TSigningSubjectVo subject = this.iTSigningSubjectService.queryById(subjectArray.getStr(0));
            // 起草合同用根
            FormVo formVo =
                this.formService.queryById(Long.valueOf(contractTypeArray.getStr(contractTypeArray.size() - 1)));
            // 客户要求审核通过之后生成合同编号，先禁用
            // Map<String, String> params = new HashMap<String, String>();
            // params.put("subjectCode", subject.getSigningSubjectCode());
            // params.put("contractTypeCode", formVo.getCode());
            // SysDept parentDept = sysDeptService.selectParentDeptByType(dept.getDeptId(),"dept");
            // params.put("deptCode", parentDept.getDeptCode());
            //
            // String contractCode = "";
            // //根绝合同类型决定怎么生成编号，分为主合同编号、子合同编号、关联合同编号
            // if(StringUtils.isEmpty(add.getRelatedType()) || add.getRelatedType().equals("main")) {
            // //主合同
            // contractCode = iConfBillRuleService.getBillNumber(CODE, params, false);
            // } else if (add.getRelatedType().equals("sub")) {
            // //子合同
            // //没有关联合同报错
            // if(StringUtils.isEmpty(add.getRelatedContractId())) {
            // throw new ServiceException("关联合同不能为空");
            // }
            // params.put("relatedCode", add.getRelatedContractCode());
            // contractCode = iConfBillRuleService.getBillNumber(CODE_SUB, params, false);
            // } else if (add.getRelatedType().equals("sp")) {
            // //补充协议
            // //没有关联合同报错
            // if(StringUtils.isEmpty(add.getRelatedContractId())) {
            // throw new ServiceException("关联合同不能为空");
            // }
            // params.put("relatedCode", add.getRelatedContractCode());
            // contractCode = iConfBillRuleService.getBillNumber(CODE_SP, params, false);
            // } else {
            // //其他暂不支持当主合同处理
            // contractCode = iConfBillRuleService.getBillNumber(CODE, params, false);
            // }
            // contract.setContractCode(contractCode);
            // add.setContractCode(contractCode);
        }

        boolean flag = false;
        if (add.getId() != null) {
            flag = baseMapper.updateById(add) > 0;
        } else {
            add.setAuditStatus(ContractEnums.ApproveStatusEnums.none.getIndex());
            flag = baseMapper.insert(add) > 0;
        }

        // 同步审批数据到合同主文件
        contract.setAmount(add.getAmount());
        contract.setEndTime(add.getEndTime());
        contract.setEffectiveTime(add.getEffectiveTime());
        contract.setSubjects(add.getSubjects());
        contract.setPartners(add.getPartners());
        contract.setInouttype(add.getInouttype());
        contract.setCurrency(add.getCurrency());
        contract.setAuditId(add.getId());
        contract.setSubjectNames(add.getSubjectNames());
        contract.setPartnerNames(add.getPartnerNames());
        contract.setInvoiceType(add.getInvoiceType());
        contract.setEndTimeType(add.getEndTimeType());
        contract.setIsTemplate(add.getIsTemplate());
        contract.setMoneyPeriod(add.getMoneyPeriod());
        contract.setRenewal(add.getRenewal());
        contract.setRenewalText(add.getRenewalText());
        contract.setRemarks(add.getRemarks());
        contract.setDrafterDepartId(form.getApplyDept());

        contract.setDrafterDepartName(dept.getDeptName());

        if (StringUtils.isNotEmpty(form.getContractCode())) {
            contract.setContractCode(form.getContractCode());
            // 验证合同的编号不能重复
            ContractDraftBo bo = new ContractDraftBo();
            bo.setContractCode(contract.getContractCode());
            List<ContractDraftVo> vo = contractDraftService.queryList(bo);
            if (vo.size() > 0) {
                if (vo.size() == 1 && vo.get(0).getId().equals(contract.getId())) {
                    // 重复的编号是当前合同，不处理。
                } else {
                    throw new ServiceException("合同编号'" + contract.getContractCode() + "'已经存在");
                }
            }
        }

        contractDraftMapper.updateById(contract);

        if (flag) {
            form.setId(add.getId());

            if (StringUtils.isNotBlank(contract.getPartners())) {
                contractDraftPartneridsMapper.delete(new LambdaQueryWrapper<ContractDraftPartnerids>()
                    .eq(ContractDraftPartnerids::getContractDraftId, contract.getId()));
                insertPartners(contract.getPartners(), contract.getId());
            }
        }
        return flag;
    }

    /**
     * 插入相对方关联表
     */
    public void insertPartners(String partners, String addId) {

        JSONArray jsonArray = JSONUtil.parseArray(partners);
        for (int i = 0; i < jsonArray.size(); i++) {
            ContractDraftPartnerids ids = new ContractDraftPartnerids();
            String partnerIds = jsonArray.getStr(i);
            ids.setPartnerId(partnerIds);
            ids.setContractDraftId(addId);
            contractDraftPartneridsMapper.insert(ids);
        }
    }

    @Override
    @Transactional
    public void beginAudit(String contractId) {
        ContractDraft contract = this.contractDraftMapper.selectById(contractId);
        ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());

        // 合同状态为拟定中
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
            throw new ServiceException("拟定中的合同才能发起审批");
        }
        // 协同状态可以是未协同或者协同已经结束
        if (contract.getCoordinationStatus().equals(ContractEnums.CoordinationStatusEnums.progess.getIndex())) {
            throw new ServiceException("合同还在协同中，请先结束协同再发起审批");
        }
        // 审批状态是未审批状态
        if (!contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.none.getIndex())) {
            throw new ServiceException("当前合同不能发起审批");
        }

        // 审批的流程单号不能为空
        if (StringUtils.isEmpty(form.getInstanceDefKey())) {
            throw new ServiceException("请选择要使用的流程");
        }

        // 判断合同是否生成了编号，如果没有就生成编号
        if (StringUtils.isEmpty(contract.getContractCode())) {
            JSONArray subjectArray = JSONUtil.parseArray(contract.getSubjects());
            JSONArray contractTypeArray = JSONUtil.parseArray(contract.getContractType());
            TSigningSubjectVo subject = this.iTSigningSubjectService.queryById(subjectArray.getStr(0));
            FormVo formVo =
                this.formService.queryById(Long.valueOf(contractTypeArray.getStr(contractTypeArray.size() - 1)));

            // 客户要求审批通过之后再生成合同编号，先禁用
            // Map<String, String> params = new HashMap<String, String>();
            // params.put("subjectCode", subject.getSigningSubjectCode());
            // params.put("contractTypeCode", formVo.getCode());
            // SysDept dept = sysDeptService.selectDeptById(Long.valueOf(form.getApplyDept()));
            // SysDept parentDept = sysDeptService.selectParentDeptByType(dept.getDeptId(),"dept");
            // params.put("deptCode", parentDept.getDeptCode());
            //
            // String contractCode = "";
            // //根绝合同类型决定怎么生成编号，分为主合同编号、子合同编号、关联合同编号
            // if(StringUtils.isEmpty(form.getRelatedType()) || form.getRelatedType().equals("main")) {
            // //主合同
            // contractCode = iConfBillRuleService.getBillNumber(CODE, params, false);
            // } else if (form.getRelatedType().equals("sub")) {
            // //子合同
            // //没有关联合同报错
            // if(StringUtils.isEmpty(form.getRelatedContractId())) {
            // throw new ServiceException("关联合同不能为空");
            // }
            // params.put("relatedCode", form.getRelatedContractCode());
            // contractCode = iConfBillRuleService.getBillNumber(CODE_SUB, params, false);
            // } else if (form.getRelatedType().equals("sp")) {
            // //补充协议
            // //没有关联合同报错
            // if(StringUtils.isEmpty(form.getRelatedContractId())) {
            // throw new ServiceException("关联合同不能为空");
            // }
            // params.put("relatedCode", form.getRelatedContractCode());
            // contractCode = iConfBillRuleService.getBillNumber(CODE_SP, params, false);
            // } else {
            // //其他暂不支持当主合同处理
            // contractCode = iConfBillRuleService.getBillNumber(CODE, params, true);
            // }
            // contract.setContractCode(contractCode);
        }
        if (StringUtils.isEmpty(contract.getTax())) {
            contract.setTax(null);
        }
        // if(StringUtils.isEmpty(contract.getTaxAmount())) {
        // contract.setTaxAmount(null);
        // }
        // if(StringUtils.isEmpty(contract.getTax())) {
        // contract.setTax(null);
        // }
        // 发起审批之后同步修改合同的状态、审批状态为审批中
        contract.setContractApproveStatus(ContractEnums.ApproveStatusEnums.progress.getIndex());
        contract.setContractStatus(ContractEnums.ContractStatusEnums.audit.getIndex());
        contract.setContractApproveApplyTime(new Date());
        this.contractDraftMapper.updateById(contract);

        Map<String, String> map = new HashMap<String, String>();
        SysDept dept = sysDeptService.selectDeptById(Long.valueOf(form.getApplyDept()));
        SysDept parentDept = sysDeptService.selectParentDeptByType(dept.getDeptId(), "dept");
        map.put("deptCode", parentDept.getDeptCode());
        String code = confBillRuleService.getBillNumber(BILL_CODE, map, false);
        form.setAuditCode(code);
        form.setAuditStatus(ContractEnums.ApproveStatusEnums.progress.getIndex());
        this.baseMapper.updateById(form);

        if (contract.getContractStock().equals("0")) {
            // 非存量合同，发起工作流处理
            sendBeginAuditNotify(contract);
            AuditFlowEvent event = new AuditFlowEvent(this, contract, form, AuditFlowEvent.TYPE_START);
            applicationEventPublisher.publishEvent(event);

            ContractEvent event1 = new ContractEvent(this, contract.getId(), ContractEventEnum.audit);
            applicationEventPublisher.publishEvent(event1);
        } else {
            // 存量合同，根据时间信息设置合同状态
            contract.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
            this.contractDraftMapper.updateById(contract);
        }

    }

    private void sendBeginAuditNotify(ContractDraft contract) {
        // 拟稿人发起审批后，协同人收到通知
        Map<String, String> messageMap = new HashMap<String, String>();
        messageMap.put("user", LoginHelper.getLoginUser().getNickName());
        messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
        messageMap.put("contractName", contract.getContractName());
        List<ContractCollaborators> list =
            JsonUtil.getJsonToList(contract.getContractCollaborators(), ContractCollaborators.class);
        if (list != null && list.size() > 0) {
            for (ContractCollaborators user : list) {
                pushNotifyUtil.sendMessage("CONTRACT_INITIATE_APPROVE", messageMap, user.getId());
            }
        }
    }

    @Override
    @Transactional
    public void complete(Long contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("当前合同不处于审批中的状态");
        }
        // 审批状态是审批中
        if (!contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前合同状态不正确");
        }

        ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());

        // 判断合同是否生成了合同编号，如果没有则生成
        if (StringUtils.isEmpty(contract.getContractCode())) {
            JSONArray subjectArray = JSONUtil.parseArray(contract.getSubjects());
            JSONArray contractTypeArray = JSONUtil.parseArray(contract.getContractType());
            TSigningSubjectVo subject = this.iTSigningSubjectService.queryById(subjectArray.getStr(0));
            FormVo formVo =
                this.formService.queryById(Long.valueOf(contractTypeArray.getStr(contractTypeArray.size() - 1)));

            Map<String, String> params = new HashMap<String, String>();

            params.put("subjectCode", subject.getSigningSubjectCode());
            params.put("contractTypeCode", formVo.getCode());
            
            try {
                SysDept dept = sysDeptService.selectDeptById(Long.valueOf(form.getApplyDept()));
                SysDept parentDept = sysDeptService.selectParentDeptByType(dept.getDeptId(), "dept");
                params.put("deptCode", parentDept.getDeptCode());
            }catch(Exception e) {
               throw new ServiceException("查询部门信息失败，发起部门异常");
            }

            String contractCode = "";
            // 根绝合同类型决定怎么生成编号，分为主合同编号、子合同编号、关联合同编号
            if (StringUtils.isEmpty(form.getRelatedType()) || form.getRelatedType().equals("main")) {
                // 主合同
                contractCode = iConfBillRuleService.getBillNumber(CODE, params, false);
            } else if (form.getRelatedType().equals("sub")) {
                // 子合同
                // 没有关联合同报错
                if (StringUtils.isEmpty(form.getRelatedContractId())) {
                    throw new ServiceException("关联合同不能为空");
                }
                params.put("relatedCode", form.getRelatedContractCode());
                contractCode = iConfBillRuleService.getBillNumber(CODE_SUB, params, false);
            } else if (form.getRelatedType().equals("sp")) {
                // 补充协议
                // 没有关联合同报错
                if (StringUtils.isEmpty(form.getRelatedContractId())) {
                    throw new ServiceException("关联合同不能为空");
                }
                params.put("relatedCode", form.getRelatedContractCode());
                contractCode = iConfBillRuleService.getBillNumber(CODE_SP, params, false);
            } else {
                // 其他暂不支持当主合同处理
                contractCode = iConfBillRuleService.getBillNumber(CODE, params, true);
            }
            contract.setContractCode(contractCode);
        }
        contract.setContractApproveStatus(ContractEnums.ApproveStatusEnums.pass.getIndex());
        contract.setContractApprovePassTime(new Date());
        contractDraftMapper.updateById(contract);

        // 更新审批单状态为审批通过
        form.setAuditStatus(ContractEnums.ApproveStatusEnums.pass.getIndex());
        form.setContractCode(contract.getContractCode());
        form.setCurrentTask("审批通过");
        form.setCurrentAssignee("合同草拟人");

        this.baseMapper.updateById(form);

        Map<String, String> map = new HashMap<String, String>();
        map.put("contractName", contract.getContractName());
        map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        map.put("contractCode", contract.getContractCode());
        map.put("objId", contract.getId());
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_PASS", map, "" + contract.getDrafterId());
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_PASS_EMAIL", map, "" + contract.getDrafterId());
        // SMS TODO
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_PASS_SMS", map, "" + contract.getDrafterId());

        ContractEvent event = new ContractEvent(this, contract.getId(), ContractEventEnum.auditPass);
        applicationEventPublisher.publishEvent(event);
    }

    @Override
    @Transactional
    public void reject(Long contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("当前合同不处于审批中的状态");
        }
        // 审批状态是审批中
        if (!contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前合同状态不正确");
        }
        contract.setContractApproveStatus(ContractEnums.ApproveStatusEnums.reject.getIndex());
        contractDraftMapper.updateById(contract);

        // 设置审批单状态为不通过
        ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());
        form.setAuditStatus(ContractEnums.ApproveStatusEnums.reject.getIndex());
        form.setCurrentTask("审批失败");
        form.setCurrentAssignee("合同草拟人");

        this.baseMapper.updateById(form);

        Map<String, String> map = new HashMap<String, String>();
        map.put("contractName", contract.getContractName());
        map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        map.put("contractCode", contract.getContractCode());
        map.put("objId", contract.getId());
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_NO_PASS", map, "" + contract.getDrafterId());
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_NO_PASS_EMAIL", map, "" + contract.getDrafterId());
        // SMS TODO
        pushNotifyUtil.sendMessage("CONTRACT_APPROVE_NO_PASS_SMS", map, "" + contract.getDrafterId());

        ContractEvent event1 = new ContractEvent(this, contract.getId(), ContractEventEnum.auditReject);
        applicationEventPublisher.publishEvent(event1);
    }

    @Override
    @Transactional
    public void cancel(Long contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("当前合同不处于审批中的状态");
        }
        // 审批状态是审批中
        if (!contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前合同状态不正确");
        }
        contract.setContractApproveStatus(ContractEnums.ApproveStatusEnums.cancel.getIndex());
        contractDraftMapper.updateById(contract);

        // 设置审批单状态为不通过
        ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());
        form.setAuditStatus(ContractEnums.ApproveStatusEnums.cancel.getIndex());
        form.setCurrentTask("审批取消");
        form.setCurrentAssignee("合同草拟人");

        this.baseMapper.updateById(form);

        this.backToDraft(contractId);
    }


    private LambdaQueryWrapper<ContractDraft> buildQueryWrapper(ContractDraftBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraft::getContractCollaborators,
            bo.getContractCollaborators());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(ContractDraft::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.orderByDesc(ContractDraft::getCreateTime);
        return lqw;
    }

    @Override
    @Transactional
    public void backToDraft(Long contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())
            && !contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
            throw new ServiceException("当前合同不处于审批中/待签署的状态");
        }

        contract.setContractStatus(ContractEnums.ContractStatusEnums.draft.getIndex());
        contract.setContractApproveStatus(ContractEnums.ApproveStatusEnums.none.getIndex());
        contract.setContractStampedStatus(ContractEnums.StampStatusEnums.signing.getIndex());
        this.contractDraftMapper.updateById(contract);
    }

    /**
     * 关闭合同
     * 
     * @param contractId
     */
    @Override
    @Transactional
    public void closeContract(Long contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        // 履约状态的合同才可以关闭
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {
            throw new ServiceException("当前合同状态不正确不能关闭");
        }

        // 合同的截止时间为空或者合同已经截止才能关闭
        if (contract.getEndTime() != null && contract.getEndTime().getTime() > System.currentTimeMillis()) {
            throw new ServiceException("合同还未到截止时间，不能关闭");
        }

        // 合同如果在变更，提示变更中不能关闭
        if (contract.getContractChangeStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("该合同正在变更中关闭失败");
        }

        contract.setContractStatus(ContractEnums.ContractStatusEnums.done.getIndex());
        this.contractDraftMapper.updateById(contract);

        ContractEvent event1 = new ContractEvent(this, contract.getId(), ContractEventEnum.closeContract);
        applicationEventPublisher.publishEvent(event1);
    }
    
    /**
     * 续约设置
     */
    @Override
    @Transactional
    public void applySign(ContractDraft contractDraft) {
        ContractDraft contract = contractDraftMapper.selectById(contractDraft.getId());

        contract.setRenewedStatus(contractDraft.getRenewedStatus());
        //判断合同的状态，如果当前时间超过了截止时间直接关闭
        if(contract.getEndTime()!=null && contract.getEndTime().getTime()<=System.currentTimeMillis()) {
            contract.setContractStatus(ContractEnums.ContractStatusEnums.done.getIndex());
        }
        this.contractDraftMapper.updateById(contract);
    }


    /**
     * 合同作废(用印之后作废)
     */
    @Transactional
    public void cancelContract(ContractDraftBo draft) {

        ContractDraft contract = contractDraftMapper.selectById("" + draft.getId());

        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
            if (contract.getContractStampedStatus().equals(StampStatusEnums.pass.getIndex())
                || contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.pass.getIndex())) {
            } else {
                throw new ServiceException("该合同不可作废");
            }
        }

        LambdaUpdateWrapper<ContractDraft> luw = new LambdaUpdateWrapper<ContractDraft>();

        luw.eq(ContractDraft::getId, draft.getId())
            .set(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.canceled.getIndex())
            .set(ContractDraft::getContractCancelRemark, draft.getContractCancelRemark());

        contractDraftMapper.update(null, luw);

        ContractEvent event = new ContractEvent(this, contract.getId(), ContractEventEnum.sealToCancel);
        applicationEventPublisher.publishEvent(event);
    }

    /**
     * 合同作废,存量合同
     */
    @Transactional
    public void cancelStockContract(ContractDraftBo draft) {

        ContractDraft contract = contractDraftMapper.selectById("" + draft.getId());

        // 非存量合同不允许调用
        if (contract.getContractStock().equals("0")) {
            throw new ServiceException("操作失败，当前合同不是存量合同");
        }

        LambdaUpdateWrapper<ContractDraft> luw = new LambdaUpdateWrapper<ContractDraft>();

        luw.eq(ContractDraft::getId, draft.getId())
            .set(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.canceled.getIndex())
            .set(ContractDraft::getContractCancelRemark, draft.getContractCancelRemark());

        contractDraftMapper.update(null, luw);

        ContractEvent event = new ContractEvent(this, contract.getId(), ContractEventEnum.sealToCancel);
        applicationEventPublisher.publishEvent(event);
    }

    /**
     * 发起用印（盖章）。
     *
     * <p>兼容旧流程保留。当前主流程审批通过后直接上传双章合同，不再需要单独发起盖章。</p>
     */
    @Deprecated
    @Override
    @Transactional
    public void applyStamp(String contractId) {
        ContractDraft contract = contractDraftMapper.selectById("" + contractId);
        if (contract == null) {
            throw new ServiceException("合同不存在");
        }
        // 必须是审批通过的合同才能发起盖章
        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())
            || !contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.pass.getIndex())) {
            throw new ServiceException("当前合同未审批通过，不能发起盖章");
        }

        contract.setContractStatus(ContractEnums.ContractStatusEnums.signing.getIndex());
        contract.setContractStampedStatus(StampStatusEnums.signing.getIndex());
        contractDraftMapper.updateById(contract);

        // 更新审批单当前节点信息
        if (contract.getAuditId() != null) {
            ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());
            if (form != null) {
                form.setCurrentTask("盖章中");
                form.setCurrentAssignee("合同经办人");
                this.baseMapper.updateById(form);
            }
        }

        ContractEvent event = new ContractEvent(this, contract.getId(), ContractEventEnum.seal);
        applicationEventPublisher.publishEvent(event);
    }

    /**
     * 上传双章合同。
     *
     * <p>开源版精简流程：审批通过后直接上传带双章的正式合同文件，作为合同最新版本；
     * 同时回填合同负责人、生效/截止时间，自动完成用印与复核，合同直接进入“履行中(6)”状态。</p>
     */
    @Override
    @Transactional
    public void uploadSealContract(ContractSealUploadBo bo) {
        if (StringUtils.isEmpty(bo.getFileGroupsId())) {
            throw new ServiceException("合同的文件不能为空");
        }

        ContractDraft contract = contractDraftMapper.selectById(bo.getContractDraftId());
        if (contract == null) {
            throw new ServiceException("合同不存在");
        }
        boolean approved = ContractEnums.ContractStatusEnums.audit.getIndex().equals(contract.getContractStatus())
            && ContractEnums.ApproveStatusEnums.pass.getIndex().equals(contract.getContractApproveStatus());
        boolean signing = ContractEnums.ContractStatusEnums.signing.getIndex().equals(contract.getContractStatus());
        boolean reviewFailed = ContractEnums.ContractStatusEnums.signed.getIndex().equals(contract.getContractStatus())
            && ContractEnums.ReviewStatusEnums.fail.getIndex().equals(contract.getContractReviewStatus());
        if (!approved && !signing && !reviewFailed) {
            throw new ServiceException("当前合同未审批通过，不能上传双章合同");
        }
        if (bo.getContractEffectiveTime() == null) {
            throw new ServiceException("合同生效时间不能为空");
        }
        // 固定期限合同必须有截止时间
        if ("fixed".equals(contract.getEndTimeType()) && bo.getContractEndTime() == null) {
            throw new ServiceException("合同截止时间不能为空");
        }
        // 无固定期限合同忽略截止时间
        if ("open".equals(contract.getEndTimeType())) {
            bo.setContractEndTime(null);
        }
        if (bo.getContractEndTime() != null
            && DateUtil.compare(bo.getContractEffectiveTime(), bo.getContractEndTime()) > 0) {
            throw new ServiceException("合同截止时间不能小于生效时间");
        }

        // 校验双章文件中必须包含一个正文
        List<ContractDraftFilesModel> uploadFiles =
            JsonUtil.getJsonToList(bo.getFileGroupsId(), ContractDraftFilesModel.class);
        boolean hasMainFile = false;
        String mainFileId = null;
        String mainFileName = null;
        for (ContractDraftFilesModel model : uploadFiles) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
                mainFileId = model.getUid();
                mainFileName = model.getName();
            }
        }
        if (!hasMainFile) {
            throw new ServiceException("必须选择一个合同作为双章正文");
        }

        // 将双章合同保存为独立的双章文件记录（FILE_TYPE_SEAL），并回填到合同的 sealFilesId，
        // 这样查看合同时即可看到带双章的正式文件。
        ContractDraftFilesBo filesBo = new ContractDraftFilesBo();
        filesBo.setContractDraftId(contract.getId());
        filesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_SEAL);
        filesBo.setFileGroupsJson(JSON.toJSONString(uploadFiles));
        filesBo.setMainFileId(mainFileId);
        filesBo.setMainFileName(mainFileName);
        contractDraftFilesService.insertByBo(filesBo);

        // 回填合同负责人
        if (StringUtils.isNotEmpty(bo.getContractChargeId())) {
            contract.setContractChargeId(bo.getContractChargeId());
            try {
                SysUser chargeUser = iSysUserService.selectUserById(Long.valueOf(bo.getContractChargeId()));
                if (chargeUser != null) {
                    contract.setContractChargeName(chargeUser.getNickName());
                }
            } catch (Exception e) {
                // 合同负责人昵称获取失败不影响主流程
            }
        }

        // 回填生效/截止时间
        contract.setEffectiveTime(bo.getContractEffectiveTime());
        contract.setEndTime(bo.getContractEndTime());

        // 关联双章文件、自动完成用印与复核，合同进入履行中
        contract.setSealFilesId(Long.valueOf(filesBo.getId()));
        contract.setContractStampedStatus(StampStatusEnums.pass.getIndex());
        contract.setContractStampedTime(new Date());
        contract.setContractReviewStatus(ContractEnums.ReviewStatusEnums.success.getIndex());
        contract.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        contractDraftMapper.updateById(contract);

        // 更新审批单当前节点信息
        if (contract.getAuditId() != null) {
            ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());
            if (form != null) {
                form.setCurrentTask("履行中");
                form.setCurrentAssignee("合同负责人");
                this.baseMapper.updateById(form);
            }
        }

        // 通知拟稿人用印完成
        Map<String, String> map = new HashMap<String, String>();
        map.put("contractName", contract.getContractName());
        map.put("objId", contract.getId());
        pushNotifyUtil.sendMessage("CONTRACT_USE_SEAL_FINISH", map, "" + contract.getDrafterId());

        applicationEventPublisher.publishEvent(new ContractEvent(this, contract.getId(), ContractEventEnum.uploadSeal));
        applicationEventPublisher.publishEvent(new ContractEvent(this, contract.getId(), ContractEventEnum.sealPass));
        applicationEventPublisher.publishEvent(new ContractEvent(this, contract.getId(), ContractEventEnum.reviewPass));
    }
}
