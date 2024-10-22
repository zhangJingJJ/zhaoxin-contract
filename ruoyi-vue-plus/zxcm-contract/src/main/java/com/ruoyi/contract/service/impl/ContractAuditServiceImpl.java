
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
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.ConfSeal;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.BankInfo;
import com.ruoyi.conf.domain.vo.ConfSealVo;
import com.ruoyi.conf.domain.vo.ContactInfo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.ConfFileMapper;
import com.ruoyi.conf.mapper.ConfSealMapper;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractCertificateNotes;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractDraftPartnerids;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.bo.ContractCertificateBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyBo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.enums.ContractEnums.StampStatusEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractCertificateNotesMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractDraftPartneridsMapper;
import com.ruoyi.contract.mapper.ContractSaelNotesMapper;
import com.ruoyi.contract.model.ContractCertificateModel;
import com.ruoyi.contract.model.ContractCollaborators;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.model.ContractUseSealModel;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractCertificateService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.contract.service.IContractFulfilTaskService;
import com.ruoyi.contract.service.IContractQualificationApplyService;
import com.ruoyi.contract.service.IContractReviewService;
import com.ruoyi.contract.service.IContractSealService;
import com.ruoyi.event.AuditFlowEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.report.domain.bo.ContractDraftDetailSign;
import com.ruoyi.report.domain.bo.TContractCounterpartExBo;
import com.ruoyi.report.domain.bo.TSigningSubjectExBo;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysDictDataService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.ContractDraftDetailClause;
import com.ruoyi.template.domain.bo.TemplateElementBo;
import com.ruoyi.template.domain.vo.TemplateElementVo;
import com.ruoyi.template.service.ITemplateElementService;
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
    private final ConfSealMapper confSealMapper;
    private final ContractAuditFormMapper contractAuditFormMapper;
    private final IContractSealService contractSealService;
    private final ContractSaelNotesMapper contractSaelNotesMapper;
    private final IContractReviewService contractReviewService;
    private final IContractDraftFilesService contractDraftFilesService;
    private final IContractFulfilTaskService contractFulfilTaskService;
    public static final String BILL_CODE = "APPROVE_ORDER_RULE";
    private final IConfBillRuleService confBillRuleService;
    private final ContractChangeFormMapper contractChangeFormMapper;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private final ISysUserService iSysUserService;
    @Autowired
    private ISysDictDataService iSysDictDataService;
    private final IContractCertificateService contractCertificateService;
    private final ContractCertificateNotesMapper contractCertificateNotesMapper;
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
    private final ISysConfigService sysConfigService;
    @Autowired
    private ConfFileMapper confFileMapper;
    private final IConfFileService confFileServiceImpl;
    private final ITemplateElementService templateElementService;
    private final IFormFieldService formFieldService;
    private final DictService dictService;
    private final IContractDraftService contractDraftService;
    private final IContractQualificationApplyService ContractQualificationApplyService;

    /**
     * 查询我的审批中的合同
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = new QueryWrapper<ContractDraft>();

        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), "a.contract_type", bo.getContractType());
        lqw.like(StringUtils.isNotEmpty(bo.getDrafterName()), "a.drafter_name", bo.getDrafterName());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between("b.create_time", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.orderByDesc("b.create_time");
        lqw.orderByAsc("a.id");

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());

        lqw.in("a.contract_status", status);
        lqw.eq("a.del_flag", "0");
        Page<ContractDraftVo> result = draftMapper.selectDraftAuditPage(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
    }
    
    /**
     * 查询我的待上传双章的合同
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryUploadSealPageList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = new QueryWrapper<ContractDraft>();

        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), "a.contract_type", bo.getContractType());
        lqw.like(StringUtils.isNotEmpty(bo.getDrafterName()), "a.drafter_name", bo.getDrafterName());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between("b.create_time", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.orderByDesc("b.create_time");

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());

        lqw.in("a.contract_status", status);
        lqw.and(wq-> 
            wq.and( wq1 -> wq1.eq("a.contract_stamped_status", ContractEnums.StampStatusEnums.pass.getIndex())
                .eq("a.contract_status", ContractEnums.ContractStatusEnums.signing.getIndex()))
            .or( wq1 -> wq1.eq("a.contract_review_status", ContractEnums.ReviewStatusEnums.fail.getIndex())
                .eq("a.contract_status", ContractEnums.ContractStatusEnums.signed.getIndex())));
        lqw.eq("a.del_flag", "0");
        lqw.eq("a.drafter_id", LoginHelper.getLoginUser().getUserId());
        Page<ContractDraftVo> result = draftMapper.selectDraftAuditPage(pageQuery.build(), lqw);

        return TableDataInfo.build(result);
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

        // 检验资质信息，如果有资质信息提醒用户必须要选择公章
        boolean hasGZ = false;
        if (StringUtils.isNotEmpty(add.getCertificateType())) {
            JSONArray certificateArray = JSONUtil.parseArray(add.getCertificateType());
            JSONArray array = JSONUtil.parseArray(add.getStampType());
            if (certificateArray.size() > 0) {
                for (int i = 0; i < array.size(); i++) {
                    if (array.getStr(i).equals("0")) {
                        hasGZ = true;
                    }
                }
                if (hasGZ) {
                    // 跳过
                } else {
                    throw new ServiceException("资质文件需要盖公章，请在印章类型中增加公章");
                }
            }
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

        add.setCertificateType(form.getCertificateType());

        // 判断合同是否生成了编号，如果没有就生成编号
        if (StringUtils.isEmpty(contract.getContractCode()) && StringUtils.isEmpty(form.getContractCode())) {
            JSONArray subjectArray = JSONUtil.parseArray(contract.getSubjects());
            JSONArray contractTypeArray = JSONUtil.parseArray(contract.getContractType());
            TSigningSubjectVo subject = this.iTSigningSubjectService.queryById(subjectArray.getStr(0));
            // 起草合同用根
            FormVo formVo =
                this.formService.queryById(Long.valueOf(contractTypeArray.getStr(contractTypeArray.size() - 1)));
            // 客户要求审核通过之后生成合同编号，先禁用 fanhuibin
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
        contract.setExtData(add.getExtData());
        contract.setExtForm(add.getExtForm());
        contract.setAuditId(add.getId());
        contract.setSubjectNames(add.getSubjectNames());
        contract.setPartnerNames(add.getPartnerNames());
        contract.setInvoiceType(add.getInvoiceType());
        contract.setEndTimeType(add.getEndTimeType());
        if (add.getProjectId() != null) {
            contract.setProjectCode(add.getProjectCode());
            contract.setProjectId(add.getProjectId().toString());
            contract.setProjectManager(add.getProjectManager());
            contract.setProjectName(add.getProjectName());
        } else {
            // 如果合同已经有项目信息也需要清空
            contract.setProjectCode("");
            contract.setProjectId("");
            contract.setProjectManager(add.getProjectManager());
            contract.setProjectName("");
        }
        contract.setIsTemplate(add.getIsTemplate());
        contract.setMoneyPeriod(add.getMoneyPeriod());
        contract.setCertificateType(add.getCertificateType());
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

            // 客户要求审批通过之后再生成合同编号，先禁用 fanhuibin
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

    // 合同主文件合成数据生成
    @Override
    public List<Map> getContractMergeData(String contractId) {
        ContractDraft contract = contractDraftMapper.selectById(contractId);
        if (StringUtils.isNotBlank(contract.getContractTemplateId())) {
            TemplateElementBo elementBo = new TemplateElementBo();
            elementBo.setTemplateId(contract.getContractTemplateId());
            List<TemplateElementVo> list = templateElementService.queryList(elementBo);
            List<Map> result = new ArrayList<>();
            Map<Long, FormFieldVo> fields = formFieldService.getAllInputType().stream()
                .collect(Collectors.toMap(FormFieldVo::getId, FormFieldVo -> FormFieldVo));
            Map<Long, FormFieldVo> subjectFields = formFieldService.getSubjectField().stream()
                .collect(Collectors.toMap(FormFieldVo::getId, FormFieldVo -> FormFieldVo));
            for (TemplateElementVo elementVo : list) {
                if (StringUtils.equals(elementVo.getElementType(), "0")) {// 基本信息
                    String content = "";
                    FormFieldVo formField = fields.get(Long.valueOf(elementVo.getObjectCode()));
                    if (Long.valueOf(elementVo.getObjectCode()) < 100) {
                        // id小于100的是基础字段，单独处理
                        if (formField.getKeyId().equals("base_contractName")) {
                            content = contract.getContractName();
                        } else if (formField.getKeyId().equals("base_contractCode")) {
                            content = contract.getContractCode();
                        } else if (formField.getKeyId().equals("base_inouttype")) {
                            content = dictService.getDictLabel("CONTRACT_IN_OUT_CASH", contract.getInouttype());
                        } else if (formField.getKeyId().equals("base_amount")) {
                            content = contract.getAmount();
                        } else if (formField.getKeyId().equals("base_amountB")) {
                            content = Convert.digitToChinese(new Double(contract.getAmount()));
                        } else if (formField.getKeyId().equals("base_project")) {
                            content = contract.getProjectName();
                        } else if (formField.getKeyId().equals("base_effectiveTime")) {
                            content = DateUtils.parseDateToStr("yyyy-MM-dd", contract.getEffectiveTime());
                        } else if (formField.getKeyId().equals("base_deadline")) {
                            content = DateUtils.parseDateToStr("yyyy-MM-dd", contract.getEndTime());
                        }

                    } else {
                        // id大于100的是扩展字段，从json中解析
                        JSONObject extend = JSONUtil.parseObj(contract.getExtData());
                        content = extend.getStr(formField.getKeyId());
                    }

                    Map<String, String> map = new HashMap<>();
                    map.put("docId", elementVo.getDocId());
                    map.put("content", content == null ? "" : content);
                    result.add(map);
                } else if (StringUtils.equals(elementVo.getElementType(), "1")) {// 条款信息
                    String clauseStr = contract.getClauses();
                    List<ContractDraftDetailClause> clauses =
                        JSON.parseArray(clauseStr, ContractDraftDetailClause.class);
                    for (ContractDraftDetailClause clause : clauses) {
                        if (StringUtils.equals(clause.getSelect().getClauseCode(), elementVo.getObjectCode())) {
                            Map<String, String> map = new HashMap<>();
                            map.put("docId", elementVo.getDocId());
                            map.put("content", clause.getSelect().getClauseContent());
                            result.add(map);
                            break;
                        }

                        // 如果是自定义条款
                        if (elementVo.getObjectType().equals("0")) {
                            Map<String, String> map = new HashMap<>();
                            map.put("docId", elementVo.getDocId());
                            map.put("content", clause.getSelect().getClauseContent());
                            result.add(map);
                        }
                    }
                } else if (StringUtils.equals(elementVo.getElementType(), "2")) {// 签约方信息
                    replaceByQY(elementVo, contract, result);
                }
            }

            // 将包含input的content转为多段文字
            for (Map contentControl : result) {
                if (contentControl.get("content") != null) {
                    contentControl.put("contentList", DocMergeUtil.parseHTML(contentControl.get("content").toString()));
                } else {
                    contentControl.put("contentList", new ArrayList<DocContent>());
                }
            }

            return result;
        }
        return null;
    }

    /**
     * 签约方信息的文本替换
     *
     * @param elementVo
     */
    private void replaceByQY(TemplateElementVo elementVo, ContractDraft contract, List<Map> result) {
        List<FormFieldVo> list = formFieldService.getSubjectField();
        ContractDraftDetailSign sign = JsonUtil.getJsonToBean(contract.getMerchant(), ContractDraftDetailSign.class);
        Map<String, FormFieldVo> fieldVoMap =
            list.stream().collect(Collectors.toMap(FormFieldVo::getKeyId, FormFieldVo -> FormFieldVo));

        Map<String, String> map = new HashMap<>();
        map.put("docId", elementVo.getDocId());

        for (TSigningSubjectExBo s : sign.getSfs()) {
            if (StringUtils.equals(s.getSignType(), elementVo.getObjectType())) {
                FormFieldVo vo = fieldVoMap.get(elementVo.getObjectCode());
                if (vo != null) {
                    replaceBySubject(vo, s, map);
                }
                break;
            }
        }

        for (TContractCounterpartExBo cBo : sign.getCfs()) {
            if (StringUtils.equals(cBo.getSignType(), elementVo.getObjectType())) {
                FormFieldVo vo = fieldVoMap.get(elementVo.getObjectCode());
                if (vo != null) {
                    replaceByPartner(vo, cBo, map);
                }
                break;
            }
        }

        result.add(map);
    }

    private void replaceBySubject(FormFieldVo vo, TSigningSubjectExBo bo, Map map) {
        String contact = bo.getContacts();
        String bank = bo.getBankJson();
        List<ContactInfo> contactInfo = JsonUtil.getJsonToList(contact, ContactInfo.class);
        List<BankInfo> banks = JsonUtil.getJsonToList(bank, BankInfo.class);
        if (StringUtils.equals(vo.getKeyId(), "subject_name")) {// 基本信息
            map.put("content", bo.getSigningSubjectName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_uscc")) {
            map.put("content", bo.getUscc());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contactName")) {
            map.put("content", contactInfo.get(0).getName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contactTel")) {
            map.put("content", contactInfo.get(0).getTel());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_address")) {
            map.put("content", bo.getAddress());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_cardNo")) {
            map.put("content", banks.get(0).getCardNo());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_bankName")) {
            map.put("content", banks.get(0).getBankName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractLegalPerson")) {
            // 法人姓名
            map.put("content", bo.getLegalPersonName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractLegalPersonId")) {
            // 法人身份证
            map.put("content", bo.getLegalPersonIdCard());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractEmail")) {
            // 联系人邮箱
            map.put("content", contactInfo.get(0).getEmail());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractAddr")) {
            // 联系人地址,系统中现在没有联系人地址，请添加。
            // TODO 完善联系人地址
            map.put("content", contactInfo.get(0).getRemarks());
        }
    }

    private void replaceByPartner(FormFieldVo vo, TContractCounterpartExBo bo, Map map) {
        String contact = bo.getContacts();
        String bank = bo.getBankJson();
        List<ContactInfo> contactInfo = JsonUtil.getJsonToList(contact, ContactInfo.class);
        List<BankInfo> banks = JsonUtil.getJsonToList(bank, BankInfo.class);
        if (StringUtils.equals(vo.getKeyId(), "subject_name")) {// 基本信息
            map.put("content", bo.getContractCounterpartName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_uscc")) {
            map.put("content", bo.getUscc());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contactName")) {
            if (contactInfo == null || contactInfo.size() == 0) {
                map.put("content", "");
            } else {
                map.put("content", contactInfo.get(0).getName());
            }
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contactTel")) {
            if (contactInfo == null || contactInfo.size() == 0) {
                map.put("content", "");
            } else {
                map.put("content", contactInfo.get(0).getTel());
            }
        } else if (StringUtils.equals(vo.getKeyId(), "subject_address")) {
            map.put("content", bo.getAddress());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_cardNo")) {
            if (banks == null || banks.size() == 0) {
                map.put("content", "");
            } else {
                map.put("content", banks.get(0).getCardNo());
            }
        } else if (StringUtils.equals(vo.getKeyId(), "subject_bankName")) {
            if (banks == null || banks.size() == 0) {
                map.put("content", "");
            } else {
                map.put("content", banks.get(0).getBankName());
            }
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractLegalPerson")) {
            // 法人姓名
            map.put("content", bo.getLegalPersonName());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractLegalPersonId")) {
            // 法人身份证
            map.put("content", bo.getLegalPersonIdCard());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractEmail")) {
            // 联系人邮箱
            map.put("content", contactInfo.get(0).getEmail());
        } else if (StringUtils.equals(vo.getKeyId(), "subject_contractAddr")) {
            // 联系人地址,系统中现在没有联系人地址，请添加。
            // TODO 完善联系人地址
            map.put("content", contactInfo.get(0).getRemarks());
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

        // 是否自动发起盖章
        String stampApplyAuto = sysConfigService.selectConfigByKey("sys.stampApply.auto");
        if ("true".equals(stampApplyAuto)) {
            try {
                this.applyStamp(form, contract.getDrafterId(), contract.getDrafterName());
            } catch (Exception e) {
                // 发起盖章失败，不影响主流程
            }
        }
        // 发起资质申请
        String defaultDuration = sysConfigService.selectConfigByKey("qualification.default.duration");
        List<ContractQualificationApplyNotesBo> qualificationsList =
            JsonUtils.parseArray(form.getQualificationsArray(), ContractQualificationApplyNotesBo.class);
        if (!qualificationsList.isEmpty() && StringUtils.isNotEmpty(defaultDuration)) {
            ContractQualificationApplyBo bo = new ContractQualificationApplyBo();
            bo.setQualificationsArray(qualificationsList);
            bo.setQualificationApplyDays(form.getQualificationApplyDays());
            bo.setContractId(contract.getId());
            bo.setBackPreTime(DateUtil.offsetDay(new Date(), Integer.valueOf(defaultDuration)));
            bo.setQualificationApplyUser(form.getApplyUserId());
            String remarkContent = "合同编号：" + form.getContractCode() + "、合同名：" + form.getContractName();
            bo.setRemarks(remarkContent);
            ContractQualificationApplyService.insertByBo(bo, "contract");
        }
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

    /**
     * 发起签章
     * 
     * @param form
     */
    @Transactional
    @Override
    public void applyStamp(ContractAuditForm form, String applyUserId, String applyUserName) {
        ContractDraft contract = contractDraftMapper.selectById("" + form.getContractId());

        if (contract == null) {
            throw new ServiceException("未找到对应的合同信息");
        }

        // 审批状态是通过
        if (!contract.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.pass.getIndex())) {
            throw new ServiceException("当前合同状态不正确");
        }

        if (!contract.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("当前合同不处于审批中的状态");
        }

        if (contract.getAuditId() == null || StringUtils.isBlank(contract.getAuditId().toString())) {
            throw new ServiceException("当前合同不存在审批单");
        }

        validateSeal(contract.getAuditId().toString());

        // TODO 发起签署后生成用印审批数据并发送通知
        ContractSealBo sealBo = new ContractSealBo();
        Date applySealTime = new Date();
        sealBo.setContractDraftId(form.getContractId().toString());
        sealBo.setApplyType(ContractSeal.APPLY_TYPE_CONTRACT);// 合同用印
        sealBo.setApplySealTime(applySealTime);
        sealBo.setTakeEffectStatus("0");// 生效状态
        sealBo.setSealApplicant(applyUserId);// 用印申请人

        ContractAuditForm contractAuditForm = contractAuditFormMapper
            .selectOne(new LambdaQueryWrapper<ContractAuditForm>().eq(ContractAuditForm::getId, form.getId()));

        if (contractAuditForm == null) {
            throw new ServiceException("未找到对应的审批单");
        }

        List<String> subjectlist = JsonUtils.parseArray(contractAuditForm.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(contractAuditForm.getStampType(), String.class);
        List<String> certificateTypeList = JsonUtils.parseArray(contractAuditForm.getCertificateType(), String.class);

        LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
        lqw.in(ConfSeal::getSigningSubjectId, subjectlist);
        lqw.in(ConfSeal::getSealType, stampTypeList);
        lqw.eq(ConfSeal::getDelFlag, "0");
        lqw.eq(ConfSeal::getSealStatus, "0");

        List<ConfSealVo> list = confSealMapper.selectVoList(lqw);
        List<String> sealStampedList = list.stream().map(ConfSealVo::getStampedById).collect(Collectors.toList());

        sealBo.setSealStampedIds(JsonUtils.toJsonString(sealStampedList));// 盖章人
        sealBo.setSealSignStatus(ContractEnums.StampStatusEnums.signing.getIndex());// 合同印章签署状态“签署中”
        sealBo.setAuditId(contractAuditForm.getId().toString());// 审批单id

        contract.setContractStatus(ContractEnums.ContractStatusEnums.signing.getIndex());
        contract.setContractStampedStatus(ContractEnums.StampStatusEnums.signing.getIndex());

        ContractAuditForm auditForm = this.baseMapper.selectById(contract.getAuditId());
        auditForm.setCurrentTask("印章负责人审批");
        auditForm.setCurrentAssignee("印章负责人");
        this.baseMapper.updateById(auditForm);

        contractSealService.insertByBo(sealBo);
        list.forEach(seal -> {
            ContractSaelNotes contractSaelNotes = new ContractSaelNotes();
            contractSaelNotes.setContractDraftId(form.getContractId().toString());
            contractSaelNotes.setContractSealId(sealBo.getId());
            contractSaelNotes.setConfSealId(seal.getId());
            // TODO 发起盖章时,对登记时间是否进行存储？
            contractSaelNotes.setSealSignStatus(ContractEnums.StampStatusEnums.signing.getIndex());
            contractSaelNotes.setSigningSubjectName(seal.getSigningSubjectName());// TODO 使用当时的名称还是历史名称？
            contractSaelNotes.setSigningSubjectId(seal.getSigningSubjectId());
            contractSaelNotes.setSealApplicantName(applyUserName);
            contractSaelNotes.setSealApplicantId(applyUserId);
            contractSaelNotes.setSealStampedId(seal.getStampedById());
            contractSaelNotes.setApplyType(ContractSeal.APPLY_TYPE_CONTRACT);
            contractSaelNotesMapper.insert(contractSaelNotes);
        });
        contractDraftMapper.updateById(contract);

        ContractEvent event1 = new ContractEvent(this, contract.getId(), ContractEventEnum.seal);
        applicationEventPublisher.publishEvent(event1);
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

        // 合同下的任务如果未完成，则关闭
        List<ContractFulfilTask> tasks = contractFulfilTaskService.getTaskByContract(contractId);
        for (ContractFulfilTask task : tasks) {
            if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_DONE)
                || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_CLOSE)) {
                // 啥也不做
            } else {
                // 关闭任务
                contractFulfilTaskService.statusToClose(task);
            }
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
     * 根据合同中的签约主体和印章类型查询需要用印情况
     */
    @Override
    public List<ContractUseSealModel> queryUseSealByAuditId(String id) {

        ContractAuditForm contractAuditForm = contractAuditFormMapper
            .selectOne(new LambdaQueryWrapper<ContractAuditForm>().eq(ContractAuditForm::getId, id));

        List<String> subjectlist = JsonUtils.parseArray(contractAuditForm.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(contractAuditForm.getStampType(), String.class);
        // 资质类型
        List<String> certificateTypeList = JsonUtils.parseArray(contractAuditForm.getCertificateType(), String.class);
        // 资质类型
        LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
        lqw.in(ConfSeal::getSigningSubjectId, subjectlist);
        lqw.in(ConfSeal::getSealType, stampTypeList);
        lqw.eq(ConfSeal::getDelFlag, "0");
        lqw.eq(ConfSeal::getSealStatus, "0");

        List<ConfSealVo> list = confSealMapper.selectVoList(lqw);
        List<ConfSealVo> newList = new ArrayList<ConfSealVo>();
        newList.addAll(list);

        List<ContractUseSealModel> result = new ArrayList<ContractUseSealModel>();

        Map<String, List<ConfSealVo>> map =
            newList.stream().collect(Collectors.groupingBy(ConfSealVo::getSigningSubjectId));
        Map<String, List<ConfSealVo>> newMap = new HashMap<String, List<ConfSealVo>>();
        newMap.putAll(map);

        for (String s : subjectlist) {
            if (!map.containsKey(s)) {
                newMap.put(s, new ArrayList<ConfSealVo>());
            }
        }

        for (Map.Entry<String, List<ConfSealVo>> m : newMap.entrySet()) {
            ContractUseSealModel model = new ContractUseSealModel();
            model.setSigningSubjectId(m.getKey());
            TSigningSubjectVo signingSubjectVo = iTSigningSubjectService.queryById(m.getKey());
            model.setSigningSubjectName(signingSubjectVo.getSigningSubjectName());
            result.add(model);
        }

        result.forEach(model -> {

            List<ContractCertificateModel> certificateList = new ArrayList<ContractCertificateModel>();

            for (String s : stampTypeList) {
                if (!newMap.get(model.getSigningSubjectId()).stream().filter(v -> v.getSealType().equals(s)).findAny()
                    .isPresent()) {
                    ConfSealVo vo = new ConfSealVo();
                    vo.setSealType(s);
                    vo.setSigningSubjectId(model.getSigningSubjectId());
                    vo.setSigningSubjectName(model.getSigningSubjectName());
                    newMap.get(model.getSigningSubjectId()).add(vo);
                }
            }
            for (String s : certificateTypeList) {
                ContractCertificateModel vo = new ContractCertificateModel();
                String secretLabel = iSysDictDataService.selectDictLabel("CERTIFICATE_TYPE", s);
                vo.setContractCertificateName(secretLabel);
                certificateList.add(vo);
            }
            model.setCertificateList(certificateList);
            model.setSealList(newMap.get(model.getSigningSubjectId()));

        });
        return result;
    }

    /**
     * 上传双章合同
     */
    @Override
    @Transactional
    public void uploadSealContract(ContractReviewBo bo) {

        if (StringUtils.isEmpty(bo.getFileGroupsId())) {
            throw new ServiceException("合同的文件不能为空");
        }

        // 验证是否有主文件，没有主文件报错
        boolean hasMainFile = false;
        List<ContractDraftFilesModel> list =
            JsonUtil.getJsonToList(bo.getFileGroupsId(), ContractDraftFilesModel.class);
        for (ContractDraftFilesModel model : list) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
            }
        }
        if (!hasMainFile && !bo.getApplyType().equals(ContractReview.APPLY_TYPE_CHANGE)) {
            throw new ServiceException("必须选择一个合同作为双章正文");
        }

        String auditId = null;// 审批单id
        String contractDraftId = null;// 合同id
        ContractEventEnum contractEventEnum = null;
        // TODO 增加合同状态判断
        if (ContractReview.APPLY_TYPE_CONTRACT.equals(bo.getApplyType())) {
            contractEventEnum = ContractEventEnum.uploadSeal;
            ContractDraft contract = contractDraftMapper.selectById(bo.getContractDraftId());

            if (contract == null) {
                throw new ServiceException("缺少合同信息");
            }
            if (contract.getAuditId() == null) {
                throw new ServiceException("缺少双章合同归属的审批单信息");
            }
            if (bo.getContractEffectiveTime() == null) {
                throw new ServiceException("合同生效时间不能为空");
            }

            if (bo.getContractEndTime() != null
                && DateUtil.compare(bo.getContractEffectiveTime(), bo.getContractEndTime()) > 0) {
                throw new ServiceException("合同截止时间不能大于生效时间");
            }
            // 固定期限合同必须有截止时间
            if (contract.getEndTimeType().equals("fixed") && bo.getContractEndTime() == null) {
                throw new ServiceException("合同截止时间不能为空");
            }
            // 无固定期限合同，忽略截止时间
            if (contract.getEndTimeType().equals("open")) {
                bo.setContractEndTime(null);
            }

            auditId = contract.getAuditId().toString();
            contractDraftId = contract.getId();

            ContractDraft cd = this.contractDraftMapper.selectById(contract.getId());
            cd.setId(contract.getId());
            cd.setContractStatus(ContractEnums.ContractStatusEnums.signed.getIndex());
            cd.setContractReviewStatus(ContractEnums.ReviewStatusEnums.doing.getIndex());
            contractDraftMapper.updateById(cd);

            ContractAuditForm form = this.baseMapper.selectById(contract.getAuditId());
            form.setCurrentTask("待复核");
            form.setCurrentAssignee("复核负责人");
            this.baseMapper.updateById(form);
        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(bo.getApplyType())) {
            contractEventEnum = ContractEventEnum.changeUploadSeal;
            ContractChangeForm contract = contractChangeFormMapper.selectById(bo.getAuditId());

            if (contract == null) {
                throw new ServiceException("缺少双章合同归属的审批单信息");
            }
            if (contract.getContractId() == null) {
                throw new ServiceException("缺少双章合同归属的合同主体信息");
            }

            contract.setChangeStatus(ContractEnums.ContractStatusEnums.signed.getIndex());
            contract.setChangeReviewStatus(ContractEnums.ReviewStatusEnums.doing.getIndex());
            contract.setCurrentTask("待复核");
            contract.setCurrentAssignee("复核负责人");

            auditId = contract.getId().toString();
            contractDraftId = contract.getContractId().toString();

            this.contractChangeFormMapper.updateById(contract);
        }

        ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
        contractDraftFilesBo.setFileGroupsJson(bo.getFileGroupsId());
        contractDraftFilesBo.setContractDraftId(contractDraftId);
        if (!StringUtil.isNullOrEmpty(bo.getFileGroupsId())) {
            List<ContractDraftFilesModel> fileList =
                JsonUtil.getJsonToList(bo.getFileGroupsId(), ContractDraftFilesModel.class);
            fileList.stream().forEach(fileDetailed -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                    contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                    contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                }
            });
        }
        if (ContractReview.APPLY_TYPE_CONTRACT.equals(bo.getApplyType())) {
            contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_SEAL);
        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(bo.getApplyType())) {
            contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CHANGE_SEAL);
        }
        contractDraftFilesService.insertByBo(contractDraftFilesBo);

        Date date = new Date();
        bo.setFileGroupsId(contractDraftFilesBo.getId());
        if (ContractReview.APPLY_TYPE_CONTRACT.equals(bo.getApplyType())) {
            bo.setApplyType(ContractReview.APPLY_TYPE_CONTRACT);
        } else if (ContractReview.APPLY_TYPE_CHANGE.equals(bo.getApplyType())) {
            bo.setApplyType(ContractReview.APPLY_TYPE_CHANGE);
        }
        bo.setApplyReviewTime(date);
        bo.setTakeEffectStatus("0");
        bo.setReviewApplicant(LoginHelper.getUserId().toString());
        bo.setReviewSignStatus(ContractEnums.ReviewStatusEnums.doing.getIndex());
        bo.setUploadSealTime(date);
        bo.setAuditId(auditId);
        bo.setContractDraftId(contractDraftId);

        contractReviewService.insertByBo(bo);

        ContractEvent event = new ContractEvent(this, contractDraftId, contractEventEnum);
        applicationEventPublisher.publishEvent(event);
        String reviewSuccess = sysConfigService.selectConfigByKey("sys.reviewSuccess.auto");
        if ("true".equals(reviewSuccess)) {
            try {
                this.contractReviewService.reviewPass(bo);
            } catch (Exception e) {
                // 复核通过失败不影响主流程
            }
        }
    }

    public void validateSeal(String id) {
        ContractAuditForm contractAuditForm = contractAuditFormMapper
            .selectOne(new LambdaQueryWrapper<ContractAuditForm>().eq(ContractAuditForm::getId, id));

        List<String> subjectlist = JsonUtils.parseArray(contractAuditForm.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(contractAuditForm.getStampType(), String.class);

        LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
        lqw.in(ConfSeal::getSigningSubjectId, subjectlist);
        lqw.in(ConfSeal::getSealType, stampTypeList);
        lqw.eq(ConfSeal::getDelFlag, "0");
        lqw.eq(ConfSeal::getSealStatus, "0");

        List<ConfSealVo> list = confSealMapper.selectVoList(lqw);
        List<ConfSealVo> newList = new ArrayList<ConfSealVo>();
        newList.addAll(list);

        List<ContractUseSealModel> result = new ArrayList<ContractUseSealModel>();

        Map<String, List<ConfSealVo>> map =
            newList.stream().collect(Collectors.groupingBy(ConfSealVo::getSigningSubjectId));
        Map<String, List<ConfSealVo>> newMap = new HashMap<String, List<ConfSealVo>>();
        newMap.putAll(map);

        for (String s : subjectlist) {
            if (!map.containsKey(s)) {
                newMap.put(s, new ArrayList<ConfSealVo>());
                throw new ServiceException("存在无管理的印章信息，无法发起用印申请");
            }
        }

        for (Map.Entry<String, List<ConfSealVo>> m : newMap.entrySet()) {
            ContractUseSealModel model = new ContractUseSealModel();
            model.setSigningSubjectId(m.getKey());
            TSigningSubjectVo signingSubjectVo = iTSigningSubjectService.queryById(m.getKey());
            model.setSigningSubjectName(signingSubjectVo.getSigningSubjectName());
            result.add(model);
        }

        result.forEach(model -> {
            for (String s : stampTypeList) {
                if (!newMap.get(model.getSigningSubjectId()).stream().filter(v -> v.getSealType().equals(s)).findAny()
                    .isPresent()) {
                    ConfSealVo vo = new ConfSealVo();
                    vo.setSealType(s);
                    vo.setSigningSubjectId(model.getSigningSubjectId());
                    vo.setSigningSubjectName(model.getSigningSubjectName());
                    newMap.get(model.getSigningSubjectId()).add(vo);
                    throw new ServiceException("存在无管理的印章信息，无法发起用印申请");
                }
            }
            model.setSealList(newMap.get(model.getSigningSubjectId()));

        });
        StringBuffer userNames = new StringBuffer();
        for (ConfSealVo vo : list) {
            SysUser user = iSysUserService.selectUserById(Long.valueOf(vo.getStampedById()));
            if (user != null && USER_STATUS.equals(user.getStatus())) {
                userNames.append(user.getNickName() + " ");
            }
        } ;
        String userNiceNames = userNames.toString();
        if (!userNiceNames.isEmpty()) {
            throw new ServiceException(userNiceNames + "账号为不可用状态，请联系管理员修改印章负责人！");
        }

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

    @Override
    @Transactional
    public void changeSealContract(String fileGroups, String contractDraftId) {
        if (StringUtils.isEmpty(fileGroups)) {
            throw new ServiceException("合同的文件不能为空");
        }

        // 验证是否有主文件，没有主文件报错
        boolean hasMainFile = false;
        List<ContractDraftFilesModel> list = JsonUtil.getJsonToList(fileGroups, ContractDraftFilesModel.class);
        for (ContractDraftFilesModel model : list) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
            }
        }

        ContractDraft contract = contractDraftMapper.selectById(contractDraftId);

        if (contract == null) {
            throw new ServiceException("缺少合同信息");
        }

        ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
        contractDraftFilesBo.setFileGroupsJson(fileGroups);
        contractDraftFilesBo.setContractDraftId(contractDraftId);
        if (!StringUtil.isNullOrEmpty(fileGroups)) {
            List<ContractDraftFilesModel> fileList = JsonUtil.getJsonToList(fileGroups, ContractDraftFilesModel.class);
            fileList.stream().forEach(fileDetailed -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                    contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                    contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                }
            });
        }
        contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_SEAL);
        contractDraftFilesService.insertByBo(contractDraftFilesBo);
        contract.setSealFilesId(Long.valueOf(contractDraftFilesBo.getId()));
        contractDraftMapper.updateById(contract);
    }

    @Override
    public void createAuditVersion(String auditId, String fromVersion, String taskId) throws IOException {
        // 查询合同当前版本
        ContractAuditForm audit = this.contractAuditFormMapper.selectById(auditId);
        // 复制合同文件，重新构成一个modifyFiles文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesService.queryDraftFileByContractId(audit.getContractId().toString(), fromVersion);
        JSONObject modifyFiles = new JSONObject();
        JSONArray fileObject = JSONUtil.parseArray(draftFiles.getFileGroupsJson());
        for (int i = 0; i < fileObject.size(); i++) {
            ConfFile oldFile = confFileMapper.selectById(fileObject.getJSONObject(i).getStr("uid"));

            String localPath = RuoYiConfig.getProfile();
            String mainFilePath = localPath + StringUtils.substringAfter(oldFile.getUrl(), Constants.RESOURCE_PREFIX);
            ConfFile newFile = confFileServiceImpl.copyFile(new File(mainFilePath),
                fileObject.getJSONObject(i).getStr("name"), "contract");
            fileObject.getJSONObject(i).set("uid", "" + newFile.getId());
        }
        modifyFiles.put(taskId, fileObject);

        audit.setModifyFiles(modifyFiles.toString());
        this.contractAuditFormMapper.updateById(audit);
    }
    
    @Override
    public void createApplyUserVersion(String contractId) throws IOException {
        ContractDraft draft = this.contractDraftMapper.selectById(contractId);
        // 查询合同当前版本
        ContractAuditForm audit = this.contractAuditFormMapper.selectById(draft.getAuditId());
        // 复制合同文件，重新构成一个modifyFiles文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesService.queryDraftFileByContractId(audit.getContractId().toString(), draft.getFileGroupsVersionName());
        
        if(draftFiles.getCreateBy().equals(LoginHelper.getLoginUser().getUsername())) {
            //当前的最新版是草拟人发起的不创建新版本，否则创建新版本。
            return;
        }     
        JSONArray fileObject = JSONUtil.parseArray(draftFiles.getFileGroupsJson());
        for (int i = 0; i < fileObject.size(); i++) {
            ConfFile oldFile = confFileMapper.selectById(fileObject.getJSONObject(i).getStr("uid"));

            String localPath = RuoYiConfig.getProfile();
            String mainFilePath = localPath + StringUtils.substringAfter(oldFile.getUrl(), Constants.RESOURCE_PREFIX);
            ConfFile newFile = confFileServiceImpl.copyFile(new File(mainFilePath),
                fileObject.getJSONObject(i).getStr("name"), "contract");
            fileObject.getJSONObject(i).set("uid", "" + newFile.getId());
        }
        
        //创建新版本
        String mainFileName = "";
        String mainFileId = "";
        for (int i = 0; i < fileObject.size(); i++) {
            JSONObject o = fileObject.getJSONObject(i);
            String uid = o.getStr("uid");
            String name = o.getStr("name");
            String type = o.getStr("type");

            if (type.equals("0")) {
                mainFileName = name;
                mainFileId = uid;
            }
        }
        String oldVersionName = draft.getFileGroupsVersionName();
        String num = oldVersionName.split("\\.")[1];
        Integer newNum = Integer.valueOf(num) + 1;
        String newVersionName = oldVersionName.split("\\.")[0] + "." + newNum;
        ContractDraftFilesBo bo = new ContractDraftFilesBo();
        bo.setContractDraftId(draft.getId());
        bo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        bo.setMainFileId(mainFileId);
        bo.setMainFileName(mainFileName);
        bo.setFileGroupsJson(fileObject.toString());
        bo.setFileGroupsVersionName(newVersionName);

        contractDraftService.addNewVersion(bo);
    }
}
