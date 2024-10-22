package com.ruoyi.contract.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.conf.domain.bo.WorkHandoverBo;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.domain.vo.WorkHandoverVo;
import com.ruoyi.conf.service.IConfArchivesService;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.conf.service.IConfSealService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.service.IWorkHandoverService;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractChangeFormBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractArchivesFileVo;
import com.ruoyi.contract.domain.vo.ContractBookVo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractChangeFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.model.ContractDetailSealModel;
import com.ruoyi.contract.service.IContractArchivesFileService;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractBorrowService;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.contract.service.IContractSealService;
import com.ruoyi.contract.service.impl.ContractDraftServiceImpl;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.form.domain.Form;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.verify.annotion.VLicense;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 合同Controller
 *
 * @author fanhuibin
 * @date 2022-09-03
 */
@Validated
@Api(value = "合同明细", tags = {"合同明细"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/contractDetail")
public class ContractDetailController extends BaseController {

    private final ContractDraftMapper contractDraftMapper;
    private final ContractAuditFormMapper contractAuditFormMapper;
    private final IConfProjectService iConfProjectService;
    private final IConfArchivesService iConfArchiveService;
    private final IConfSealService iConfSealService;
    private final ITContractCounterpartService iTContractCounterpartService;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final IFormService formService;
    private final DictService dictService;
    private final IContractDraftFilesService contractDraftFilesService;
    private final IContractChangeFormService contractChangeFormService;
    private final SysUserMapper userMapper;
    private final IContractAuditService iContractAuditService;
    private final IContractSealService iContractSealService;
    private final IFormService iFormService;
    private final IFormFieldService iformFieldService;
    private final IContractArchivesFileService contractArchivesFileService;
    private final IWorkHandoverService workHandoverServiceImpl;
    private final ContractChangeFormMapper contractChangeFormMapper;
    private final ISysUserService userService;
    private final IContractBorrowService contractBorrowService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    private final String REDIS_DETAIL_KEY = "CONTRACT_DETAIL_";

    /**
     * 查询合同明细
     * 
     * @return
     */
    @ApiOperation("查询合同明细")
    @GetMapping()
    @VLicense
    @Log(title = "查看合同明细", businessType = BusinessType.OTHER)
    public R<Map<String, Object>> contractDetail(Long contractId) {
        ContractDraft draft = contractDraftMapper.selectById(contractId);
        if (!this.PermissionCheck(draft)) {
            throw new ServiceException("您没有权限查阅该文档");
        }
        Map<String, Object> result = new HashMap<String, Object>();
        if (RedisUtils.hasKey(REDIS_DETAIL_KEY + contractId)) {
            result = RedisUtils.getCacheObject(REDIS_DETAIL_KEY + contractId);
        } else {

            // 最后的审批单
            ContractAuditForm form = new ContractAuditForm();
            ConfProjectVo project = new ConfProjectVo();
            // 获取印章类型
            StringBuffer stamps = new StringBuffer();
            // 档案信息
            ConfArchivesVo archive = new ConfArchivesVo();
            List<ContractArchivesFileVo> archiveContractFiles = new ArrayList<ContractArchivesFileVo>();
            List<ContractArchivesFileVo> archiveTaskFiles = new ArrayList<ContractArchivesFileVo>();
            // 合同交接记录
            TableDataInfo<WorkHandoverVo> handoverResult = new TableDataInfo<WorkHandoverVo>();

            // 获取货币名
            String currencyName = "";
            if (draft.getAuditId() != null) {
                form = contractAuditFormMapper.selectById(draft.getAuditId());
                project = iConfProjectService.queryById("" + form.getProjectId());

                for (String s : JsonUtils.parseArray(form.getStampType(), String.class)) {
                    stamps.append(dictService.getDictLabel("SEAL_TYPE", s));
                    stamps.append("、");
                }
                currencyName = dictService.getDictLabel("CONTRACT_CURRENCY", draft.getCurrency());
            }
            // 查询审批历史数据
            List<ContractAuditForm> auditForms = contractAuditFormMapper.selectList(
                new LambdaQueryWrapper<ContractAuditForm>().eq(ContractAuditForm::getContractId, contractId));

            List<Long> contractTypes = JsonUtils.parseArray(draft.getContractType(), Long.class);
            StringBuffer buffer1 = new StringBuffer();
            for (Long l : contractTypes) {
                buffer1.append(formService.queryById(l).getName());
                buffer1.append("/");
            }

            // 查询合同草稿文件
            ContractDraftFilesVo draftFiles =
                contractDraftFilesService.queryDraftFileByContractId(draft.getId(), draft.getFileGroupsVersionName());
            // 查询合同双章文件
            ContractDraftFilesVo reviewFiles = null;
            if (draft.getSealFilesId() != null) {
                reviewFiles = contractDraftFilesService.queryById("" + draft.getSealFilesId());
            }

            // 查询合同负责人信息
            SysUser user = userMapper.selectUserById(Long.valueOf(draft.getContractChargeId()));
            draft.setContractChargeName(user == null ? "-" : user.getNickName());

            // 查询合同变更信息
            ContractChangeFormBo changeBo = new ContractChangeFormBo();
            changeBo.setContractId(Long.valueOf(draft.getId()));
            List<ContractChangeFormVo> changes = contractChangeFormService.queryList(changeBo);

            List<ContractDetailSealModel> sealList =
                iContractSealService.queryUseSealByContractId(contractId.toString());

            // 解析扩展字段数据
            Form dynamicForm = JsonUtils.parseObject(draft.getExtForm(), Form.class);
            FormVo formVo = getFormDetail(dynamicForm);

            // 获取档案信息
            if (StringUtils.isNotEmpty(draft.getContractArchivesId())) {
                archive = iConfArchiveService.queryById(draft.getContractArchivesId());
                archiveContractFiles = contractArchivesFileService.listArchiveInfos(draft.getId(), "1");
                archiveTaskFiles = contractArchivesFileService.listArchiveInfos(draft.getId(), "2");
            }
            // 获取交接记录
            PageQuery page = new PageQuery();
            page.setPageNum(50);
            WorkHandoverBo bo = new WorkHandoverBo();
            bo.setContractId(draft.getId());
            handoverResult = workHandoverServiceImpl.queryPage(page, bo);

            // 获取applyUser
            SysUser applyUser = userService.selectUserById(Long.valueOf(form.getApplyUserId()));
            
            // Long end = System.currentTimeMillis();

            result.put("draft", draft);
            result.put("statusShow", ContractDraftServiceImpl.getContractStatusShow(draft));
            result.put("fulfilStatus", ContractDraftServiceImpl.getFulfilStatus(draft.getEffectiveTime(),
                draft.getEndTime(), draft.getContractChangeStatus()));
            result.put("form", form);
            result.put("applyUser", applyUser != null ? applyUser.getNickName() : "");
            result.put("auditForms", auditForms);
            result.put("changeForms", changes);
            result.put("files", reviewFiles == null ? draftFiles : reviewFiles);
            result.put("contractType", buffer1.substring(0, buffer1.length() - 1));
            result.put("project", project);
            result.put("currencyName", currencyName);
            result.put("stamps", stamps.length() != 0 ? stamps.substring(0, stamps.length() - 1) : stamps);
            result.put("sealList", sealList);
            result.put("dynamicForm", formVo);
            result.put("archive", archive);
            result.put("archiveContractFiles", archiveContractFiles);
            result.put("archiveTaskFiles", archiveTaskFiles);
            result.put("handoverResult", handoverResult);
            RedisUtils.setCacheObject(REDIS_DETAIL_KEY + contractId, result);
            RedisUtils.expire(REDIS_DETAIL_KEY + contractId, 30);
        }

        ContractEvent event =
            new ContractEvent(this, ((ContractDraft)result.get("draft")).getId(), ContractEventEnum.contractView);
        applicationEventPublisher.publishEvent(event);
        return R.ok(result);
    }

    // 合同明细的权限控制
    private boolean PermissionCheck(ContractDraft draft) {
        if (draft == null) {
            return false;
        }

        Long loginId = LoginHelper.getLoginUser().getUserId();
        // 1.合同草拟人、负责人随时可查
        if (draft.getDrafterId().equals(loginId.toString()) || draft.getContractChargeId().equals(loginId.toString())) {
            return true;
        }

        // 2.合同审批阶段不做严格权限控制（因为审批人是可变的，暂不做复杂的逻辑控制）
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())
            || draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
            return true;
        }

        // 3.变更审批阶段不做权限控制，理由同上
        if (draft.getContractChangeStatus().equals(ContractEnums.ChangeStatusEnums.doing.getIndex())) {
            return true;
        }

         // 5有盖章权限、复核权限、合同归档权限的人放行
         if (StpUtil.hasPermission("contract:archiveFile:index")
         || StpUtil.hasPermission("contract:seal:edit") || StpUtil.hasPermission("contract:review:edit")) {
             return true;
         }

        // 合同台账部分，根据权限查看是否有权限
        QueryWrapper<ContractDraft> lqw = new QueryWrapper();
        lqw.eq("a.id", draft.getId());
        Page<ContractBookVo> drafts = contractDraftMapper.bookPage(new PageQuery().build(), lqw);
        if (drafts.getRecords().size() > 0) {
            return true;
        }

        // 6.合同借阅的借阅期间借阅人可查，
        // 查询我的在借列表，查看是否有该文档
        ContractBorrowBo bo = new ContractBorrowBo();
        bo.setBorrowUserId(LoginHelper.getUserId());
        bo.setStatus("1"); // 借阅中
        bo.setBorrowType("1"); // 在线借阅
        List<ContractBorrowVo> list = contractBorrowService.queryList(bo);
        for (ContractBorrowVo vo : list) {
            if (vo.getContractDraftId().equals(draft.getId())) {
                return true;
            }
        }

        // 7.其他情况都返回权限不足
        return false;
    }

    /**
     * 查询合同审批单明细
     * 
     * @return
     */
    @ApiOperation("查询合同明细")
    @GetMapping("/audit")
    @VLicense
    public R<Map<String, Object>> contractAuditDetail(String instanceId, String contractId) {
        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractAuditForm::getInstanceId, instanceId);
        lqw.eq(ContractAuditForm::getContractId, contractId);
        //一个instanceId可能是多个合同的审批数据，因为存在合同拆分功能（一个合同拆成多个）
        ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);

        ContractDraft draft = contractDraftMapper.selectById(form.getContractId());

        // 查询合同草稿文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesService.queryDraftFileByContractId(draft.getId(), draft.getFileGroupsVersionName());

        // 解析扩展字段数据
        Form dynamicForm = JsonUtils.parseObject(draft.getExtForm(), Form.class);
        FormVo formVo = getFormDetail(dynamicForm);

        // 获取applyUser
        SysUser applyUser = userService.selectUserById(Long.valueOf(form.getApplyUserId()));

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("draft", draft);
        result.put("draftFiles", draftFiles);
        result.put("fulfilStatus", ContractDraftServiceImpl.getFulfilStatus(draft.getEffectiveTime(),
            draft.getEndTime(), draft.getContractChangeStatus()));
        result.put("form", form);
        result.put("applyUser", applyUser != null ? applyUser.getNickName() : "");
        result.put("dynamicForm", formVo);
        return R.ok(result);
    }

    /**
     * 查询合同审批单明细
     * 
     * @return
     */
    @ApiOperation("查询合同明细")
    @GetMapping("/mobileDetail")
    @VLicense
    public R<Map<String, Object>> contractMobileDetail(String id) {
        ContractDraft draft = contractDraftMapper.selectById(id);
        ContractAuditForm form = contractAuditFormMapper.selectById(draft.getAuditId());
        if (form == null) {
            throw new ServiceException("数据异常");
        }
        Map<String, Object> result = toMobileData(form, draft);
        ContractEvent event = new ContractEvent(this, draft.getId(), ContractEventEnum.contractView);
        applicationEventPublisher.publishEvent(event);
        return R.ok(result);
    }

    /**
     * 查询合同审批单明细
     * 
     * @return
     */
    @ApiOperation("查询合同明细")
    @GetMapping("/auditMobile")
    @VLicense
    public R<Map<String, Object>> contractAuditMobileDetail(String instanceId, String contractId) {
        LambdaQueryWrapper<ContractAuditForm> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractAuditForm::getInstanceId, instanceId);
        lqw.eq(ContractAuditForm::getContractId, contractId);
        ContractAuditForm form = contractAuditFormMapper.selectOne(lqw);
        ContractDraft draft = contractDraftMapper.selectById(form.getContractId());
        if (form == null) {
            throw new ServiceException("数据异常");
        }

        Map<String, Object> result = toMobileData(form, draft);
        return R.ok(result);
    }

    private Map<String, Object> toMobileData(ContractAuditForm form, ContractDraft draft) {
        // 将字典字段解析为label
        // SEAL_TYPE
        String stampTypes = "";
        JSONArray array = JSONUtil.parseArray(form.getStampType());
        for (int i = 0; i < array.size(); i++) {
            stampTypes += dictService.getDictLabel("SEAL_TYPE", array.getStr(i)) + "、";
        }
        stampTypes = stampTypes.substring(0, stampTypes.length() - 1);
        form.setStampType(stampTypes);

        // STAMP_ORDER
        form.setStampOrder(dictService.getDictLabel("CONTRACT_STAMP_ORDER", form.getStampOrder()));

        // INVOICE_TYPE
        if (StringUtils.isNotEmpty(form.getInvoiceType())) {
            form.setInvoiceType(dictService.getDictLabel("INVOICE_TYPE", form.getInvoiceType()));
            draft.setInvoiceType(dictService.getDictLabel("INVOICE_TYPE", draft.getInvoiceType()));
        }
        // CONTRACT_IN_OUT_CASH
        form.setInouttype(dictService.getDictLabel("CONTRACT_IN_OUT_CASH", form.getInouttype()));
        draft.setInouttype(dictService.getDictLabel("CONTRACT_IN_OUT_CASH", draft.getInouttype()));
        // 币种查询
        form.setCurrency(dictService.getDictLabel("CONTRACT_CURRENCY", form.getCurrency()));

        // 资质文件
        String certificate = "";
        JSONArray certificateArray = JSONUtil.parseArray(form.getCertificateType());
        for (int i = 0; i < certificateArray.size(); i++) {
            certificate += dictService.getDictLabel("CERTIFICATE_TYPE", certificateArray.getStr(i)) + "、";
        }
        if (certificate.length() > 0) {
            certificate = certificate.substring(0, certificate.length() - 1);
        }
        form.setCertificateType(certificate);

        // 是否续签
        if (StringUtils.isNotEmpty(form.getRenewal())) {
            form.setRenewal(dictService.getDictLabel("sys_yes_no", form.getRenewal()));
            draft.setRenewal(dictService.getDictLabel("sys_yes_no", draft.getRenewal()));
        }
        // 是否公司模板
        if (StringUtils.isNotEmpty(form.getIsTemplate())) {
            form.setIsTemplate(dictService.getDictLabel("sys_yes_no", form.getIsTemplate()));
            draft.setIsTemplate(dictService.getDictLabel("sys_yes_no", draft.getIsTemplate()));
        }

        // 查询合同草稿文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesService.queryDraftFileByContractId(draft.getId(), draft.getFileGroupsVersionName());

        // 查询双章文件
        ContractDraftFilesVo reviewFiles = null;
        if (draft.getSealFilesId() != null) {
            reviewFiles = contractDraftFilesService.queryById("" + draft.getSealFilesId());
        }

        // 解析扩展字段数据
        Form dynamicForm = JsonUtils.parseObject(draft.getExtForm(), Form.class);
        FormVo formVo = getFormDetail(dynamicForm);

        // 项目查询
        ConfProjectVo project = iConfProjectService.queryById("" + form.getProjectId());

        // 获取applyUser
        SysUser applyUser = userService.selectUserById(Long.valueOf(form.getApplyUserId()));
        SysUser chargeUser = userService.selectUserById(Long.valueOf(draft.getContractChargeId()));

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("draft", draft);
        result.put("draftFiles", reviewFiles != null ? reviewFiles : draftFiles);
        result.put("fulfilStatus", ContractDraftServiceImpl.getFulfilStatus(draft.getEffectiveTime(),
            draft.getEndTime(), draft.getContractChangeStatus()));
        result.put("form", form);
        result.put("applyUser", applyUser != null ? applyUser.getNickName() : "");
        result.put("dynamicForm", formVo);
        result.put("project", project);
        result.put("chargeUser", chargeUser);
        return result;
    }

    @ApiOperation("查询合同历史文件列表")
    @GetMapping("/contractFilesList")
    public R<List<ContractDraftFilesVo>> versionList(Long contractId) {
        ContractDraftFilesBo bo = new ContractDraftFilesBo();
        bo.setContractDraftId("" + contractId);
        List<ContractDraftFilesVo> files = contractDraftFilesService.queryHisFile(bo);
        return R.ok(files);
    }

    @ApiOperation("查询合同文件明细")
    @GetMapping("/contractFiles")
    @VLicense
    public R<Map<String, Object>> contractFiles(Long contractId, String versionName, String contractCode) {

        if (contractId == null && StringUtils.isEmpty(contractCode)) {
            throw new ServiceException("请求失败，参数不全");
        }

        ContractDraft draft = null;
        if (contractId != null) {
            draft = contractDraftMapper.selectById(contractId);
        } else {
            LambdaQueryWrapper<ContractDraft> search = new LambdaQueryWrapper<ContractDraft>();
            search.eq(ContractDraft::getContractCode, contractCode);
            draft = contractDraftMapper.selectOne(search);
        }

        if (!this.PermissionCheck(draft)) {
            throw new ServiceException("您没有权限查阅该文档");
        }
        ContractAuditForm form = new ContractAuditForm();
        if (draft.getAuditId() != null) {
            form = contractAuditFormMapper.selectById(draft.getAuditId());
        }

        if (StringUtils.isEmpty(versionName)) {
            versionName = draft.getFileGroupsVersionName();
        }

        // 查询合同草稿文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesService.queryDraftFileByContractId(draft.getId(), versionName);
        // 查询合同双章文件
        ContractDraftFilesVo reviewFiles = null;
        if (draft.getSealFilesId() != null) {
            reviewFiles = contractDraftFilesService.queryById("" + draft.getSealFilesId());
        }

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("draft", draft);
        result.put("form", form);
        result.put("draftFiles", draftFiles);
        result.put("files", reviewFiles == null ? draftFiles : reviewFiles);
        return R.ok(result);
    }

    @ApiOperation("查询变更单文件")
    @GetMapping("/changeFiles")
    @VLicense
    public R<Map<String, Object>> changeFiles(Long changeId) {
        // TODO 考虑权限问题
        ContractChangeForm changeForm = contractChangeFormMapper.selectById(changeId);
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("files", changeForm.getUploadFile());
        return R.ok(result);
    }

    private FormVo getFormDetail(Form form) {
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
     * 查询合同印章明细
     *
     * @return
     */
    @ApiOperation("查询合同印章明细")
    @GetMapping("sealList")
    @Log(title = "查看合同印章明细", businessType = BusinessType.OTHER)
    public R<Map<String, Object>> sealList(Long contractId) {
        ContractDraft draft = contractDraftMapper.selectById(contractId);

        if (!this.PermissionCheck(draft)) {
            throw new ServiceException("您没有权限查阅该文档");
        }

        List<ContractDetailSealModel> sealList = iContractSealService.queryUseSealByContractId(contractId.toString());

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("draft", draft);
        result.put("fulfilStatus", ContractDraftServiceImpl.getFulfilStatus(draft.getEffectiveTime(),
            draft.getEndTime(), draft.getContractChangeStatus()));
        result.put("sealList", sealList);
        return R.ok(result);
    }
}
