package com.ruoyi.contract.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfSeal;
import com.ruoyi.conf.domain.vo.ConfSealVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.ConfSealMapper;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractHis;
import com.ruoyi.contract.domain.ContractHisFiles;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.ContractSaelNotes;
import com.ruoyi.contract.domain.ContractSeal;
import com.ruoyi.contract.domain.bo.ContractChangeFormBo;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ChangeEnums;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.contract.mapper.ContractHisFilesMapper;
import com.ruoyi.contract.mapper.ContractHisMapper;
import com.ruoyi.contract.mapper.ContractSaelNotesMapper;
import com.ruoyi.contract.model.ContractDetailSealModel;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.model.ContractUseSealModel;
import com.ruoyi.contract.service.IContractAuditFormService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.contract.service.IContractFulfilTaskService;
import com.ruoyi.contract.service.IContractSealService;
import com.ruoyi.event.ChangeFlowEvent;
import com.ruoyi.event.ChangeStatusChangeEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.form.domain.Form;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.mapper.FormMapper;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同变更审批单Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-09-16
 */
@RequiredArgsConstructor
@Service
public class ContractChangeFormServiceImpl implements IContractChangeFormService {

    private final ContractChangeFormMapper baseMapper;
    private final ContractDraftMapper draftMapper;
    private final IContractAuditFormService contractAuditFormServiceImpl;
    private final ContractAuditFormMapper contractAuditFormMapper;
    private final IFormService iFormService;
    private final IFormFieldService iformFieldService;
    private final IContractFulfilTaskService iContractFulfilTaskService;
    private final ContractFulfilTaskMapper contractFulfilTaskMapper;
    private final IConfBillRuleService confBillRuleServiceImpl;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final ConfSealMapper confSealMapper;
    private final IContractSealService contractSealService;
    private final ContractSaelNotesMapper contractSaelNotesMapper;
    private final IContractDraftFilesService contractDraftFilesService;
    private final IContractSealService icontractSealService;
    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private final DictService dictService;
    private final ContractDraftFilesServiceImpl contractDraftFilesServiceImpl;
    @Autowired
    private ContractHisMapper contractHisMapper;
    @Autowired
    private ContractHisFilesMapper contractHisFilesMapper;
    @Autowired
    private ISysConfigService sysConfigService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private FormMapper formMapper;
    private final ISysUserService iSysUserService;
    /**
     * 用户可用状态为“不可用”
     */
    private static final String USER_STATUS = "1";

    /**
     * 查询合同变更审批单
     */
    @Override
    public ContractChangeFormVo queryById(Long id) {
        ContractChangeFormVo vo = baseMapper.selectVoById(id);
        Form form = JsonUtils.parseObject(vo.getExtForm(), Form.class);
        FormVo formVo = getFormDetail(form);
        vo.setForm(formVo);

        // 查询用印记录
        List<ContractDetailSealModel> sealList = icontractSealService.queryUseSealByChangeId(vo.getId().toString());
        vo.setSealDetail(sealList);
        return vo;
    }

    /**
     * 查询合同变更审批单
     */
    @Override
    public Map<String, Object> queryByInstanceId(Long instanceId) {
        Map<String, Object> map = new HashMap<String, Object>();

        LambdaQueryWrapper<ContractChangeForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractChangeForm::getInstanceId, instanceId);
        ContractChangeFormVo vo = baseMapper.selectVoOne(lqw);
        parseMobileDetail(map, vo);
        return map;
    }

    /**
     * 移动端查看变更单
     * 
     * @param changeId
     * @return
     */
    @Override
    public Map<String, Object> getMobileDetail(Long changeId) {
        ContractChangeFormVo vo = this.queryById(changeId);
        Map<String, Object> map = new HashMap<String, Object>();
        parseMobileDetail(map, vo);
        return map;
    }

    private void parseMobileDetail(Map<String, Object> map, ContractChangeFormVo vo) {
        Form form = JsonUtils.parseObject(vo.getExtForm(), Form.class);
        FormVo formVo = getFormDetail(form);
        vo.setForm(formVo);
        // 查询用印记录
        List<ContractDetailSealModel> sealList = icontractSealService.queryUseSealByChangeId(vo.getId().toString());
        vo.setSealDetail(sealList);

        // 查询合同信息
        ContractDraftVo draft = draftMapper.selectVoById(vo.getContractId());

        // 查询历史合同信息
        ContractHis his = contractHisMapper.selectById(vo.getHisId());
        // 查询双章文件
        ContractHisFiles hisFiles = contractHisFilesMapper.selectById(his.getSealFilesId());

        // 移动端数据封装
        ContractChangeFormVo voMobile = BeanCopyUtils.copy(vo, ContractChangeFormVo.class);

        // 将字典字段解析为label
        // SEAL_TYPE
        String stampTypes = "";
        JSONArray array = JSONUtil.parseArray(voMobile.getStampType());
        for (int i = 0; i < array.size(); i++) {
            stampTypes += dictService.getDictLabel("SEAL_TYPE", array.getStr(i)) + "、";
        }
        if (StringUtils.isNotEmpty(stampTypes)) {
            stampTypes = stampTypes.substring(0, stampTypes.length() - 1);
        }
        voMobile.setStampType(stampTypes);

        // STAMP_ORDER
        voMobile.setStampOrder(dictService.getDictLabel("CONTRACT_STAMP_ORDER", voMobile.getStampOrder()));

        // INVOICE_TYPE
        if (StringUtils.isNotEmpty(voMobile.getInvoiceType())) {
            voMobile.setInvoiceType(dictService.getDictLabel("INVOICE_TYPE", voMobile.getInvoiceType()));
        }
        if (StringUtils.isNotEmpty(his.getInvoiceType())) {
            his.setInvoiceType(dictService.getDictLabel("INVOICE_TYPE", his.getInvoiceType()));
        }

        // CONTRACT_IN_OUT_CASH
        voMobile.setInouttype(dictService.getDictLabel("CONTRACT_IN_OUT_CASH", voMobile.getInouttype()));
        his.setInouttype(dictService.getDictLabel("CONTRACT_IN_OUT_CASH", his.getInouttype()));

        // 币种查询
        voMobile.setCurrency(dictService.getDictLabel("CONTRACT_CURRENCY", voMobile.getCurrency()));
        his.setCurrency(dictService.getDictLabel("CONTRACT_CURRENCY", his.getCurrency()));

        // 资质文件
        String certificate = "";
        JSONArray certificateArray = JSONUtil.parseArray(his.getCertificateType());
        for (int i = 0; i < certificateArray.size(); i++) {
            certificate += dictService.getDictLabel("CERTIFICATE_TYPE", certificateArray.getStr(i)) + "、";
        }
        if (certificate.length() > 0) {
            certificate = certificate.substring(0, certificate.length() - 1);
        }
        his.setCertificateType(certificate);

        if (his.getExtData() == null) {
            his.setExtData("{}");
        }

        // 是否续签
        if (StringUtils.isNotEmpty(his.getRenewal())) {
            his.setRenewal(dictService.getDictLabel("sys_yes_no", his.getRenewal()));
        }
        // 是否公司模板
        if (StringUtils.isNotEmpty(his.getIsTemplate())) {
            his.setIsTemplate(dictService.getDictLabel("sys_yes_no", his.getIsTemplate()));
        }

        vo.setForm(formVo);
        map.put("form", vo);
        map.put("contract", draft);
        map.put("formMobile", voMobile);
        map.put("his", his);
        map.put("hisFiles", hisFiles);
    }

    /**
     * 查询查询我的审批中的变更单
     */
    @Override
    public TableDataInfo<ContractChangeFormVo> queryPageList(ContractChangeFormBo bo, PageQuery pageQuery) {
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());

        QueryWrapper<ContractChangeForm> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.CONTRACT_CODE", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getChangeCode()), "a.CHANGE_CODE", bo.getChangeCode());
        lqw.like(StringUtils.isNotBlank(bo.getChangeType()), "a.CHANGE_TYPE", bo.getChangeType());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.like(StringUtils.isNotBlank(bo.getContractChargeName()), "b.contract_charge_name",
            bo.getContractChargeName());
        lqw.in("a.CHANGE_STATUS", status);
        lqw.orderByDesc("a.CREATE_TIME");
        Page<ContractChangeFormVo> result = baseMapper.pageChangeFormWithContract(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询明细
     */
    @Override
    public ContractDraftVo queryContractById(String id) {
        ContractDraftVo vo = draftMapper.selectVoById(id);

        // 查询审批数据
        ContractAuditForm auditForm = contractAuditFormMapper.selectById(vo.getAuditId());
        JSONArray array = JSONUtil.parseArray(vo.getContractType());
        String formId = (String)array.get(array.size() - 1);
        Form form = formMapper.selectById(formId);
        // 查询动态表单数据
        FormVo formVo = getFormDetail(form);
        // 始终用最新的流程信息
        formVo.setChangeInstanceDefKey(form.getChangeInstanceDefKey());
        vo.setAuditForm(auditForm);
        vo.setForm(formVo);

        return vo;
    }

    @Override
    public FormVo getFormDetail(Form form) {
        FormVo formVo = new FormVo();
        formVo.setId(form.getId());
        formVo.setCode(form.getCode());
        formVo.setName(form.getName());
        formVo.setVueModule(form.getVueModule());
        formVo.setJson(form.getJson());
        formVo.setJsonArray(JSONUtil.parseArray(form.getJson()));
        List<FormField> fields = iformFieldService.getAll();
        Map<Long, FormField> dbFields =
            fields.stream().collect(Collectors.toMap(FormField::getId, FormField -> FormField));
        List<Long> fieldIds = JsonUtils.parseArray(formVo.getJson(), Long.class);
        List<FormField> realField = new ArrayList<FormField>();
        for (Long fieldId : fieldIds) {
            realField.add(dbFields.get(fieldId));
        }
        formVo.setFields(realField);
        iFormService.getFormField(dbFields, formVo);
        return formVo;
    }

    /**
     * 查询合同变更审批单列表
     */
    @Override
    public List<ContractChangeFormVo> queryList(ContractChangeFormBo bo) {
        LambdaQueryWrapper<ContractChangeForm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 查询合同变更审批单列表
     */
    @Override
    public List<ContractChangeFormVo> queryListInAllTenant(ContractChangeFormBo bo) {
        LambdaQueryWrapper<ContractChangeForm> lqw = buildQueryWrapper(bo);
        return baseMapper.selectInAllTenant(lqw);
    }

    private LambdaQueryWrapper<ContractChangeForm> buildQueryWrapper(ContractChangeFormBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractChangeForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getContractId() != null, ContractChangeForm::getContractId, bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getSubjects()), ContractChangeForm::getSubjects, bo.getSubjects());
        lqw.eq(StringUtils.isNotBlank(bo.getPartners()), ContractChangeForm::getPartners, bo.getPartners());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrency()), ContractChangeForm::getCurrency, bo.getCurrency());
        lqw.eq(bo.getAmount() != null, ContractChangeForm::getAmount, bo.getAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getInouttype()), ContractChangeForm::getInouttype, bo.getInouttype());
        lqw.eq(bo.getProjectId() != null, ContractChangeForm::getProjectId, bo.getProjectId());
        lqw.eq(bo.getEffectiveTime() != null, ContractChangeForm::getEffectiveTime, bo.getEffectiveTime());
        lqw.eq(bo.getEndTime() != null, ContractChangeForm::getEndTime, bo.getEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getStampOrder()), ContractChangeForm::getStampOrder, bo.getStampOrder());
        lqw.eq(StringUtils.isNotBlank(bo.getStampType()), ContractChangeForm::getStampType, bo.getStampType());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractChangeForm::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getExtData()), ContractChangeForm::getExtData, bo.getExtData());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyUserId()), ContractChangeForm::getApplyUserId, bo.getApplyUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getApplyDept()), ContractChangeForm::getApplyDept, bo.getApplyDept());
        lqw.like(StringUtils.isNotBlank(bo.getApplyUserName()), ContractChangeForm::getApplyUserName,
            bo.getApplyUserName());
        lqw.like(StringUtils.isNotBlank(bo.getApplyDeptName()), ContractChangeForm::getApplyDeptName,
            bo.getApplyDeptName());
        lqw.eq(StringUtils.isNotBlank(bo.getExtForm()), ContractChangeForm::getExtForm, bo.getExtForm());
        lqw.eq(StringUtils.isNotBlank(bo.getUploadFile()), ContractChangeForm::getUploadFile, bo.getUploadFile());
        lqw.eq(StringUtils.isNotBlank(bo.getSubjectNames()), ContractChangeForm::getSubjectNames, bo.getSubjectNames());
        lqw.eq(StringUtils.isNotBlank(bo.getPartnerNames()), ContractChangeForm::getPartnerNames, bo.getPartnerNames());
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractChangeForm::getContractName,
            bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeReason()), ContractChangeForm::getChangeReason, bo.getChangeReason());
        lqw.eq(StringUtils.isNotBlank(bo.getStopTaskFlag()), ContractChangeForm::getStopTaskFlag, bo.getStopTaskFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getStampFlag()), ContractChangeForm::getStampFlag, bo.getStampFlag());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeType()), ContractChangeForm::getChangeType, bo.getChangeType());
        lqw.eq(StringUtils.isNotEmpty(bo.getChangeReviewStatus()), ContractChangeForm::getChangeReviewStatus,
            bo.getChangeReviewStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getChangeStatus()), ContractChangeForm::getChangeStatus, bo.getChangeStatus());
        lqw.orderByDesc(ContractChangeForm::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同变更审批单
     */
    @Override
    @Transactional
    public Boolean insertByBo(ContractChangeFormBo bo) {
        ContractChangeForm add = BeanUtil.toBean(bo, ContractChangeForm.class);

        ContractDraft draft = draftMapper.selectById(bo.getContractId());

        SysDept dept = sysDeptService.selectDeptById(Long.valueOf(bo.getApplyDept()));
        add.setApplyDeptName(dept.getDeptName());
        if (draft.getContractChangeStatus().equals(ContractEnums.ChangeStatusEnums.doing.getIndex())) {
            throw new ServiceException("该合同正在变更中，不能重复申请变更");
        }
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {

        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getIndex())) {
            // suspend状态只能发起合同变更、合同解除
            if (add.getChangeType().equals(ChangeEnums.ChangeTypeEnums.close.getIndex())) {
                throw new ServiceException("中止中的合同只能进行合同变更或者合同解除");
            }
            if (add.getChangeType().equals(ChangeEnums.ChangeTypeEnums.suspend.getIndex())) {
                throw new ServiceException("中止中的合同只能进行合同变更或者合同解除");
            }
        } else {
            throw new ServiceException("该合同不可发起变更，请检查数据");
        }
        // 审批的流程单号不能为空
        if (StringUtils.isEmpty(add.getInstanceDefKey())) {
            throw new ServiceException("请选择要使用的流程");
        }

        ContractAuditForm auditForm = contractAuditFormMapper.selectById(draft.getAuditId());
        add.setSubjectNames(auditForm.getSubjectNames());
        add.setSubjects(auditForm.getSubjects());
        add.setPartnerNames(auditForm.getPartnerNames());
        add.setPartners(auditForm.getPartners());
        add.setInouttype(auditForm.getInouttype());
        add.setEffectiveTime(auditForm.getEffectiveTime());
        add.setProjectId(auditForm.getProjectId());
        add.setStampOrder(auditForm.getStampOrder());
        add.setContractName(draft.getContractName());
        add.setContractCode(draft.getContractCode());
        add.setChangeAuditStatus(ChangeEnums.ApproveStatusEnums.progress.getIndex());

        // 挂起用户选择的任务
        if (bo.getStopTaskFlag().equals("1")) {
            List<JSONObject> tasks = bo.getSelectedTask();
            for (JSONObject object : tasks) {
                ContractFulfilTask task = contractFulfilTaskMapper.selectById(object.getLong("taskId"));
                if (!task.getContractId().equals(bo.getContractId())) {
                    throw new ServiceException("数据校验失败");
                }
                iContractFulfilTaskService.statusToSuspend(task);
            }
        }

        // 清除编号缓存
        confBillRuleServiceImpl.useBillNumber("CHANGE_ORDER_RULE");
        add.setChangeAuditStatus(ContractEnums.ApproveStatusEnums.progress.getIndex());
        add.setChangeStatus(ChangeEnums.ChangeStatusEnums.audit.getIndex());
        add.setContractCode(draft.getContractCode());

        createHisContract(add, draft);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }

        draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.doing.getIndex());
        draft.setChangeId(add.getId());
        draftMapper.updateById(draft);
        ChangeFlowEvent event = new ChangeFlowEvent(this, draft, add, ChangeFlowEvent.TYPE_START);
        applicationEventPublisher.publishEvent(event);

        ContractEvent event1 = new ContractEvent(this, bo.getContractId().toString(), ContractEventEnum.change);
        applicationEventPublisher.publishEvent(event1);
        return flag;
    }

    private void createHisContract(ContractChangeForm add, ContractDraft draft) {
        // 创建合同历史记录,包括合同文件记录、合同双章记录、合同主体信息记录
        ContractHis his = BeanCopyUtils.copy(draft, ContractHis.class);
        his.setId("");
        his.setDraftId(draft.getId());
        ContractDraftFilesVo contractDraftFilesVo =
            contractDraftFilesServiceImpl.queryDraftFileByContractId(draft.getId(), draft.getFileGroupsVersionName());
        ContractHisFiles hisFiles = BeanCopyUtils.copy(contractDraftFilesVo, ContractHisFiles.class);
        hisFiles.setId("");
        this.contractHisFilesMapper.insert(hisFiles);

        ContractDraftFilesVo reviewFiles = null;
        if (draft.getSealFilesId() != null) {
            reviewFiles = contractDraftFilesService.queryById("" + draft.getSealFilesId());
            ContractHisFiles sealFiles = BeanCopyUtils.copy(reviewFiles, ContractHisFiles.class);
            sealFiles.setId("");
            this.contractHisFilesMapper.insert(sealFiles);
            his.setSealFilesId(Long.valueOf(sealFiles.getId()));
        }
        this.contractHisMapper.insert(his);

        add.setHisId(Long.valueOf(his.getId()));
    }

    /**
     * 修改合同变更审批单
     */
    @Override
    public Boolean updateByBo(ContractChangeFormBo bo) {
        throw new ServiceException("该方法不支持");
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractChangeForm entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同变更审批单
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    @Transactional
    public void auditSuccess(Long changeId) {
        ContractChangeForm form = this.baseMapper.selectById(changeId);
        if (!form.getChangeAuditStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前变更单不能审批");
        }

        form.setChangeAuditStatus(ContractEnums.ApproveStatusEnums.pass.getIndex());
        form.setAuditTime(new Date());

        if (form.getStampFlag().equals("1")) {
            // 不需要盖章，直接更新合同主信息
            contractChangeSuccess(form, null);
            form.setChangeStatus(ChangeEnums.ChangeStatusEnums.done.getIndex());
        } else {
        }

        // 针对审批通过的变更单，申请人收到通知
        Map<String, String> messageMap = new HashMap<String, String>();
        messageMap.put("contractName", form.getContractName());
        messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
        messageMap.put("contractCode", form.getContractCode());
        messageMap.put("objId", form.getContractId().toString());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_PASS", messageMap, "" + form.getApplyUserId());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_PASS_EMAIL", messageMap, "" + form.getApplyUserId());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_PASS_SMS", messageMap, "" + form.getApplyUserId());

        form.setCurrentTask("审批通过");
        form.setCurrentAssignee("合同草拟人");

        this.baseMapper.updateById(form);

        ChangeStatusChangeEvent event = new ChangeStatusChangeEvent(this, form.getContractId().toString(),
            form.getId().toString(), ChangeStatusChangeEvent.ACTION_AUDIT_SUCCESS);
        applicationEventPublisher.publishEvent(event);

        // 是否自动发起盖章
        String stampApplyAuto = sysConfigService.selectConfigByKey("sys.stampApply.auto");
        if ("true".equals(stampApplyAuto)) {
            try {
                this.applyStamp(form, form.getApplyUserId(), form.getApplyUserName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 合同变更、合同中止、合同终止、合同解除 变更申请：合同的金额，截止时间可以做变更；可以挂起任务；可以添加新的变更文件；变更完成挂起的任务关闭
     * 变更中止：可以添加新的变更文件；可以挂起任务；变更完成合同整体进入中止状态；中止的合同可以通过进行合同变更、合同解除操作。 变更终止：可以添加新的变更文件；可以挂起任务；完成之后挂起的任务和未执行的任务关闭
     * 变更解除：状态变为作废
     */
    @Transactional
    @Override
    public void contractChangeSuccess(ContractChangeForm form, ContractReview review) {

        ContractDraft draft = draftMapper.selectById(form.getContractId());
        List<ContractFulfilTask> tasks = iContractFulfilTaskService.getTaskByContract(Long.valueOf(draft.getId()));

        if (form.getChangeType().equals(ChangeEnums.ChangeTypeEnums.change.getIndex())) {
            draft.setAmount(form.getAmount());
            draft.setEndTime(form.getEndTime());
            draft.setExtForm(form.getExtForm());
            draft.setExtData(form.getExtData());
            draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.success.getIndex());
            draft.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
            draft.setTax(form.getTax());
            draft.setTaxAmount(form.getTaxAmount());
            draft.setExcludeTaxAmount(form.getExcludeTaxAmount());
            draftMapper.updateById(draft);

            // 变更成功之后
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_SUSPEND)) {
                    iContractFulfilTaskService.statusToClose(task);
                }
            }
        } else if (form.getChangeType().equals(ChangeEnums.ChangeTypeEnums.suspend.getIndex())) {
            draft.setContractStatus(ContractEnums.ContractStatusEnums.suspend.getIndex());
            draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.success.getIndex());
            draftMapper.updateById(draft);

            // 变更成功之后pre和undo状态的任务都suspend
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_PRE)
                    || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_UNDO)) {
                    iContractFulfilTaskService.statusToSuspend(task);
                }
            }

        } else if (form.getChangeType().equals(ChangeEnums.ChangeTypeEnums.close.getIndex())) {
            draft.setContractStatus(ContractEnums.ContractStatusEnums.done.getIndex());
            draft.setEndTime(new Date());
            draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.success.getIndex());
            draftMapper.updateById(draft);

            // 合同终止所有未结束的任务都关闭
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_PRE)
                    || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_UNDO)
                    || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_SUSPEND)) {
                    iContractFulfilTaskService.statusToClose(task);
                }
            }
        } else if (form.getChangeType().equals(ChangeEnums.ChangeTypeEnums.close2.getIndex())) {
            draft.setContractStatus(ContractEnums.ContractStatusEnums.canceled.getIndex());
            draft.setEndTime(new Date());
            draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.success.getIndex());
            draftMapper.updateById(draft);

            // 合同解除所有未结束的任务都关闭
            for (ContractFulfilTask task : tasks) {
                if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_PRE)
                    || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_UNDO)
                    || task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_SUSPEND)) {
                    iContractFulfilTaskService.statusToClose(task);
                }
            }
        }

        // 变更文件合并到双章文件
        ContractDraftFilesVo reviewFiles = contractDraftFilesService.queryById("" + draft.getSealFilesId());
        if (form.getStampFlag().equals("1")) {
            // 不需要盖章，直接合并变更单的文件
            List<ContractDraftFilesModel> fromFiles =
                JsonUtil.getJsonToList(form.getUploadFile(), ContractDraftFilesModel.class);
            contractDraftFilesService.mergeFiles(reviewFiles.getId(), fromFiles);
        } else {
            // 已经盖章了，合并盖章后的双章文件
            contractDraftFilesService.mergeFiles(reviewFiles.getId(), review.getFileGroupsId());
        }

    }

    @Override
    @Transactional
    public void cancel(Long changeId) {
        ContractChangeForm form = this.baseMapper.selectById(changeId);
        if (!form.getChangeAuditStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前变更单不能审批");
        }

        form.setChangeAuditStatus(ChangeEnums.ApproveStatusEnums.cancel.getIndex());
        form.setAuditTime(new Date());
        form.setChangeStatus(ChangeEnums.ChangeStatusEnums.canceled.getIndex());
        // 清空审批流程数据
        form.setCurrentTask("审批取消");
        form.setCurrentAssignee("合同草拟人");
        this.baseMapper.updateById(form);

        contractChangeCancel(form);

        // 针对审批不通过的变更单，申请人收到通知
        // Map<String,String> messageMap = new HashMap<String,String>();
        // messageMap.put("contractName", form.getContractName());
        // messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
        // pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_NO_PASS", messageMap, ""+form.getApplyUserId());
    }

    @Override
    @Transactional
    public void auditFail(Long changeId) {
        ContractChangeForm form = this.baseMapper.selectById(changeId);
        if (!form.getChangeAuditStatus().equals(ContractEnums.ApproveStatusEnums.progress.getIndex())) {
            throw new ServiceException("当前变更单不能审批");
        }

        form.setChangeAuditStatus(ContractEnums.ApproveStatusEnums.reject.getIndex());
        form.setAuditTime(new Date());
        form.setCurrentTask("审批失败");
        form.setCurrentAssignee("合同草拟人");
        this.baseMapper.updateById(form);

        contractChangeFail(form);

        // 针对审批不通过的变更单，申请人收到通知
        Map<String, String> messageMap = new HashMap<String, String>();
        messageMap.put("contractName", form.getContractName());
        messageMap.put("date", DateUtils.dateTimeNow("yyyy-MM-dd HH:mm"));
        messageMap.put("contractCode", form.getContractCode());
        messageMap.put("objId", form.getContractId().toString());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_NO_PASS", messageMap, "" + form.getApplyUserId());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_NO_PASS_EMAIL", messageMap, "" + form.getApplyUserId());
        pushNotifyUtil.sendMessage("CONTRACT_CHANGE_APPROVE_NO_PASS_SMS", messageMap, "" + form.getApplyUserId());
    }

    @Transactional
    @Override
    public void contractChangeCancel(ContractChangeForm form) {
        ContractDraft draft = draftMapper.selectById(form.getContractId());
        draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.back.getIndex());
        draftMapper.updateById(draft);

        // 变更审批失败，挂起的任务要返回执行
        List<ContractFulfilTask> tasks = iContractFulfilTaskService.getTaskByContract(Long.valueOf(draft.getId()));
        for (ContractFulfilTask task : tasks) {
            if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_SUSPEND)) {
                iContractFulfilTaskService.statusToUndo(task);
            }
        }
    }

    @Transactional
    @Override
    public void contractChangeFail(ContractChangeForm form) {
        ContractDraft draft = draftMapper.selectById(form.getContractId());
        draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.fail.getIndex());
        draftMapper.updateById(draft);

        // 变更审批失败，挂起的任务要返回执行
        List<ContractFulfilTask> tasks = iContractFulfilTaskService.getTaskByContract(Long.valueOf(draft.getId()));
        for (ContractFulfilTask task : tasks) {
            if (task.getTaskStatus().equals(ContractFulfilTaskServiceImpl.STATUS_SUSPEND)) {
                iContractFulfilTaskService.statusToUndo(task);
            }
        }
    }

    @Override
    @Transactional
    public void auditCancel(Long changeId) {
        ContractChangeForm form = this.baseMapper.selectById(changeId);

        ContractDraft draft = draftMapper.selectById(form.getContractId());
        draft.setContractChangeStatus(ContractEnums.ChangeStatusEnums.fail.getIndex());
        draftMapper.updateById(draft);

        // 合同审批拒绝或者盖章拒绝可以作废
        if (form.getChangeAuditStatus().equals(ContractEnums.ApproveStatusEnums.reject.getIndex())
            || form.getChangeStampStatus().equals(ContractEnums.StampStatusEnums.refuse.getIndex())) {
            // 可以执行
        } else {
            throw new ServiceException("当前变更单不能撤回");
        }

        form.setChangeAuditStatus(ContractEnums.ApproveStatusEnums.cancel.getIndex());
        form.setChangeStatus(ChangeEnums.ChangeStatusEnums.canceled.getIndex());
        this.baseMapper.updateById(form);
    }

    /**
     * 根据合同中的签约主体和印章类型查询需要用印情况
     */
    @Override
    public List<ContractUseSealModel> queryUseSealByAuditId(String id) {

        ContractChangeForm form = this.baseMapper.selectById(id);
        List<String> subjectlist = JsonUtils.parseArray(form.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(form.getStampType(), String.class);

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
            model.setSealList(newMap.get(model.getSigningSubjectId()));

        });
        return result;
    }

    /**
     * 发起签章
     * 
     * @param form
     */
    @Transactional
    public void applyStamp(ContractChangeForm form, String applyUserId, String applyUserName) {

        ContractChangeForm contract = this.baseMapper.selectById(form.getId());

        if (!contract.getChangeStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            throw new ServiceException("当前合同不处于审批中的状态");
        }

        validateSeal(contract);

        ContractSealBo sealBo = new ContractSealBo();
        Date applySealTime = new Date();
        sealBo.setContractDraftId(contract.getContractId().toString());
        sealBo.setApplyType(ContractSeal.APPLY_TYPE_CHANGE);// 变更用印
        sealBo.setApplySealTime(applySealTime);
        sealBo.setTakeEffectStatus("0");// 生效状态
        sealBo.setSealApplicant(applyUserId);// 用印申请人

        List<String> subjectlist = JsonUtils.parseArray(contract.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(contract.getStampType(), String.class);

        LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
        lqw.in(ConfSeal::getSigningSubjectId, subjectlist);
        lqw.in(ConfSeal::getSealType, stampTypeList);
        lqw.eq(ConfSeal::getDelFlag, "0");
        lqw.eq(ConfSeal::getSealStatus, "0");

        List<ConfSealVo> list = confSealMapper.selectVoList(lqw);
        List<String> SealStampedList = list.stream().map(ConfSealVo::getStampedById).collect(Collectors.toList());

        sealBo.setSealStampedIds(JsonUtils.toJsonString(SealStampedList));// 盖章人
        sealBo.setSealSignStatus(ContractEnums.StampStatusEnums.signing.getIndex());// 合同印章签署状态“签署中”
        sealBo.setAuditId(contract.getId().toString());// 审批单id

        contract.setChangeStatus(ContractEnums.ContractStatusEnums.signing.getIndex());
        contract.setChangeStampStatus(ContractEnums.StampStatusEnums.signing.getIndex());
        contract.setCurrentTask("印章负责人审批");
        contract.setCurrentAssignee("印章负责人");
        contractSealService.insertByBo(sealBo);

        ContractEvent event =
            new ContractEvent(this, contract.getContractId().toString(), ContractEventEnum.changeSeal);
        applicationEventPublisher.publishEvent(event);

        list.forEach(seal -> {
            ContractSaelNotes contractSaelNotes = new ContractSaelNotes();
            contractSaelNotes.setContractDraftId(contract.getContractId().toString());
            contractSaelNotes.setContractSealId(sealBo.getId());
            contractSaelNotes.setConfSealId(seal.getId());
            // contractSaelNotes.setSealUseTime(applySealTime);
            contractSaelNotes.setSealSignStatus(ContractEnums.StampStatusEnums.signing.getIndex());
            contractSaelNotes.setSigningSubjectName(seal.getSigningSubjectName());// TODO 使用当时的名称还是历史名称？
            contractSaelNotes.setSigningSubjectId(seal.getSigningSubjectId());
            contractSaelNotes.setSealApplicantName(applyUserName);
            contractSaelNotes.setSealApplicantId(applyUserId);
            contractSaelNotes.setSealStampedId(seal.getStampedById());
            contractSaelNotes.setApplyType(ContractSeal.APPLY_TYPE_CHANGE);
            contractSaelNotesMapper.insert(contractSaelNotes);
        });
        this.baseMapper.updateById(contract);
    }

    public void validateSeal(ContractChangeForm form) {

        List<String> subjectlist = JsonUtils.parseArray(form.getSubjects(), String.class);
        List<String> stampTypeList = JsonUtils.parseArray(form.getStampType(), String.class);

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
}
