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

package com.ruoyi.contract.listener;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.fastjson.JSONArray;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.service.DictService;
import com.ruoyi.common.excel.ExcelListener;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.ConfDocument;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.ConfFileMapper;
import com.ruoyi.conf.service.IConfArchivesService;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.conf.service.IDocumentService;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractDraftFiles;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractStockImportVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractDraftFilesMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.service.IContractArchivesFileService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.contract.service.impl.ContractDraftFilesServiceImpl;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.report.domain.bo.ContractDraftDetailSign;
import com.ruoyi.report.domain.bo.TContractCounterpartExBo;
import com.ruoyi.report.domain.bo.TSigningSubjectExBo;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.util.ValidateUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import io.netty.util.internal.StringUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 系统用户自定义导入
 *
 */
@Slf4j
public class ContractStockImportListener extends AnalysisEventListener<ContractStockImportVo>
    implements ExcelListener<ContractStockImportVo> {

    private final IContractDraftService contractDraftService;
    private final ContractDraftMapper contractDraftMapper;
    private final IConfFileService confFileServiceImpl;
    private final ContractDraftFilesServiceImpl contractDraftFilesServiceImpl;
    private final ContractDraftFilesMapper contractDraftFilesMapper;
    private final IFormService formService;
    private final ITSigningSubjectService signingSubjectService;
    private final ITContractCounterpartService contractCounterpartService;
    private final ISysUserService sysUserService;
    private final Boolean isUpdateSupport;
    private final IConfBillRuleService confBillRuleService;
    private final DictService dictService;
    private final ContractAuditFormMapper contractAuditFormMapper;
    private final IContractArchivesFileService contractArchivesFileService;
    private final IConfArchivesService confArchivesService;
    private final IDocumentService confDocumentService;
    private final ConfFileMapper confFileMapper;
    private final IConfProjectService confProjectService;
    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();
    List<Map> succData = new ArrayList<Map>();
    List<String> contractCodes = new ArrayList<String>();
    List<SysUser> users;
    List<TSigningSubjectVo> signingSubjects;
    List<FormVo> formVos;
    List<TContractCounterpartVo> cvos;
    List<ConfDocument> documents;
    List<ConfProjectVo> projects;

    public ContractStockImportListener(Boolean isUpdateSupport) {
        this.contractDraftService = SpringUtils.getBean(IContractDraftService.class);
        this.contractDraftMapper = SpringUtils.getBean(ContractDraftMapper.class);
        this.confFileServiceImpl = SpringUtils.getBean(IConfFileService.class);
        this.contractDraftFilesServiceImpl = SpringUtils.getBean(ContractDraftFilesServiceImpl.class);
        this.contractDraftFilesMapper = SpringUtils.getBean(ContractDraftFilesMapper.class);
        this.formService = SpringUtils.getBean(IFormService.class);
        this.signingSubjectService = SpringUtils.getBean(ITSigningSubjectService.class);
        this.contractCounterpartService = SpringUtils.getBean(ITContractCounterpartService.class);
        this.sysUserService = SpringUtils.getBean(ISysUserService.class);
        this.isUpdateSupport = isUpdateSupport;
        this.confBillRuleService = SpringUtils.getBean(IConfBillRuleService.class);
        this.dictService = SpringUtils.getBean(DictService.class);
        this.contractAuditFormMapper = SpringUtils.getBean(ContractAuditFormMapper.class);
        this.contractArchivesFileService = SpringUtils.getBean(IContractArchivesFileService.class);
        this.confArchivesService = SpringUtils.getBean(IConfArchivesService.class);
        this.confDocumentService = SpringUtils.getBean(IDocumentService.class);
        this.confFileMapper = SpringUtils.getBean(ConfFileMapper.class);
        this.confProjectService = SpringUtils.getBean(IConfProjectService.class);
        // 查询全部的用户
        this.users = this.sysUserService.selectUserList(new SysUser());

        // 查询全部的签约主体
        this.signingSubjects = this.signingSubjectService.queryList(new TSigningSubjectBo());

        // 查询全部的相对方
        this.cvos = contractCounterpartService.queryList(new TContractCounterpartBo());

        // 查询全部的合同类型
        this.formVos = this.formService.queryList(new FormBo());
        // 查询全部文件
        this.documents = this.confDocumentService.getAllList("0");
        // 查询所有项目
        this.projects = this.confProjectService.queryList(new ConfProjectBo());
    }

    private ContractDraftDetailSign getSign(ContractStockImportVo vo) {
        List<TSigningSubjectExBo> sfs = new ArrayList<>();
        List<TContractCounterpartExBo> cfs = new ArrayList<>();

        ContractDraftDetailSign sign = new ContractDraftDetailSign();
        //添加一条规则，如果甲方最后判定是我方主体，其他的都列为相对方。
        //原因：存在一个情况公司自己与自己签约，有时候会在相对方中也添加我方主体，最后都变成我方主体没有相对方。
        //为了解决该问题，处理为，一个为我方一个为相对方。
        if (StringUtils.isNotEmpty(vo.getJia())) {
            getPartnerData(vo.getJia().split("、"), signingSubjects, cvos, sfs, cfs, "1");
        }

        if (StringUtils.isNotEmpty(vo.getYi())) {
            if(sfs.size() > 0) {
                getPartnerData(vo.getYi().split("、"), new ArrayList<TSigningSubjectVo>() , cvos, sfs, cfs, "2");
            } else {
                getPartnerData(vo.getYi().split("、"), signingSubjects, cvos, sfs, cfs, "2");
            }
        }

        if (StringUtils.isNotEmpty(vo.getBing())) {
            if(sfs.size() > 0) {
                getPartnerData(vo.getBing().split("、"), new ArrayList<TSigningSubjectVo>() , cvos, sfs, cfs, "3");
            } else {
                getPartnerData(vo.getBing().split("、"), signingSubjects, cvos, sfs, cfs, "3");
            }
        }

        if (StringUtils.isNotEmpty(vo.getDing())) {
            if(sfs.size() > 0) {
                getPartnerData(vo.getDing().split("、"), new ArrayList<TSigningSubjectVo>() , cvos, sfs, cfs, "4");
            } else {
                getPartnerData(vo.getDing().split("、"), signingSubjects, cvos, sfs, cfs, "4");
            }
        }
        sign.setSfs(sfs);
        sign.setCfs(cfs);
        return sign;
    }

    private void getPartnerData(String[] importData, List<TSigningSubjectVo> vos, List<TContractCounterpartVo> cvos,
        List<TSigningSubjectExBo> sfs, List<TContractCounterpartExBo> cfs, String signType) {
        String[] names = importData;
        todo:
        for (String s : names) {
            for (TSigningSubjectVo v : vos) {
                if (v.getSigningSubjectName().equals(s)) {
                    TSigningSubjectExBo bo = BeanUtil.toBean(v, TSigningSubjectExBo.class);
                    bo.setSignType(signType);
                    bo.setContacts("[]");
                    bo.setBankJson("[]");
                    sfs.add(bo);
                    continue todo;
                }
            }

            for (TContractCounterpartVo v : cvos) {
                if (v.getContractCounterpartName().equals(s)) {
                    TContractCounterpartExBo bo = BeanUtil.toBean(v, TContractCounterpartExBo.class);
                    bo.setSignType(signType);
                    bo.setContacts("[]");
                    bo.setBankJson("[]");
                    cfs.add(bo);
                    continue todo;
                }

            }

            // 签约主体和相对方都没有匹配
            // 新建相对方
            TContractCounterpartBo counterpartBo = new TContractCounterpartBo();
            counterpartBo.setContractCounterpartName(s);
            counterpartBo.setCompanyType("0");
            counterpartBo.setContractCounterpartHead(LoginHelper.getUserId().toString());
            contractCounterpartService.insertByBo(counterpartBo);
            TContractCounterpartExBo bo = BeanUtil.toBean(counterpartBo, TContractCounterpartExBo.class);
            bo.setSignType(signType);
            bo.setContacts("[]");
            bo.setBankJson("[]");
            cfs.add(bo);
            TContractCounterpartVo ccVo = BeanUtil.toBean(counterpartBo, TContractCounterpartVo.class);
            cvos.add(ccVo);
        }
    }

    @Override
    @Transactional
    public void invoke(ContractStockImportVo vo, AnalysisContext context) {
        long start = System.currentTimeMillis();
        try {
            ContractDraft part = BeanUtil.toBean(vo, ContractDraft.class);

            if (StringUtils.isEmpty(part.getContractName())) {
                throw new ServiceException("合同名称不能为空");
            }
            if (StringUtils.isEmpty(part.getContractCode())) {
                throw new ServiceException("合同编号不能为空");
            }

            for (String s : contractCodes) {
                if (part.getContractCode().equals(s)) {
                    throw new ServiceException("合同编号" + s + "在表格中有重复，请检查excel");
                } else {
                    contractCodes.add(part.getContractCode());
                }
            }

            if (StringUtils.isEmpty(part.getContractTypeName())) {
                throw new ServiceException("合同类型名称");
            }
            if (StringUtils.isEmpty(part.getInouttype())) {
                throw new ServiceException("收支类型不能为空");
            }
            if (StringUtils.isEmpty(String.valueOf(part.getEffectiveTime()))) {
                throw new ServiceException("生效时间不能为空");
            }
            if (StringUtils.isNotEmpty(part.getEndTimeType())) {
                if (part.getEndTimeType().equals("固定期限")){
                    if(part.getEndTime() == null) {
                        throw new ServiceException("合同截止时间不能为空");
                    }
                    part.setEndTimeType("fixed");
                }
                if (part.getEndTimeType().equals("无固定期限")) {
                    part.setEndTime(null);
                    part.setEndTimeType("open");                
                }
            } else {
                throw new ServiceException("合同截止时间类型不能为空");
            }
            if (StringUtils.isEmpty(part.getMoneyPeriod())) {
                // throw new ServiceException("账期不能为空");
                part.setMoneyPeriod("暂无");
            }
            if (StringUtils.isEmpty(vo.getMainFilePath())) {
                throw new ServiceException("合同正文不能为空");
            }
            if (StringUtils.isEmpty(vo.getContractChargeName())) {
                throw new ServiceException("合同负责人不能为空");
            }
            if (StringUtils.isEmpty(vo.getStampType())) {
                throw new ServiceException("印章类型不能为空");
            }
            if (StringUtils.isEmpty(vo.getContractChargeName())) {
                throw new ServiceException("合同负责人不能为空");
            }
            if (StringUtils.isEmpty(vo.getIsTemplate())) {
                throw new ServiceException("是否为公司模板不能为空");
            }
            if (StringUtils.isEmpty(vo.getInvoiceType())) {
                throw new ServiceException("开票类型为空或格式错误");
            }
            if (StringUtils.isEmpty(vo.getTax())) {
                throw new ServiceException("税率不能为空");
            }
            if (StringUtils.isEmpty(vo.getRemarks())) {
                throw new ServiceException("合同摘要不能为空");
            }
            if (vo.getEffectiveTime() == null) {
                throw new ServiceException("合同生效时间不能为空");
            }
            if (StringUtils.isEmpty(vo.getAmount())) {
                throw new ServiceException("合同金额不能为空");
            }
            if (!ValidateUtil.isJinE(vo.getAmount())) {
                throw new ServiceException("合同含税金额格式错误");
            }

            // 如果项目名不为空，验证是否存在
            if (StringUtils.isNotEmpty(vo.getProjectName())) {
                String projectId = "";
                String projectCode = "";
                for (ConfProjectVo p : projects) {
                    if (vo.getProjectName().equals(p.getProjectName())) {
                        projectId = p.getId();
                        projectCode = p.getProjectNumber();
                    }
                }

                if (StringUtils.isEmpty(projectId)) {
                    throw new ServiceException("项目名【" + vo.getProjectName() + "】不存在，点击【合同基础配置-》项目管理】可以维护项目信息。");
                }

                part.setProjectId(projectId);
                part.setProjectCode(projectCode);
                part.setProjectName(vo.getProjectName());
            }

            if (StringUtils.isEmpty(vo.getContractStatus())) {
                throw new ServiceException("合同状态不能为空");
            } else {
                if (vo.getContractStatus().equals("履约中")// ContractEnums.ContractStatusEnums.fulfil.getName()
                    || vo.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getName())
                    || vo.getContractStatus().equals("已归档")
                    || vo.getContractStatus().equals(ContractEnums.ContractStatusEnums.canceled.getName())
                    || vo.getContractStatus().equals("已终止")) {// ContractEnums.ContractStatusEnums.done.getName()
                    if (vo.getContractStatus().equals("履约中")) {// ContractEnums.ContractStatusEnums.fulfil.getName()
                        vo.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
                    } else if (vo.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getName())) {
                        vo.setContractStatus(ContractEnums.ContractStatusEnums.suspend.getIndex());
                    } else if (vo.getContractStatus().equals("已归档")) {
                        vo.setContractStatus(ContractEnums.ContractStatusEnums.fulfil.getIndex());
                    } else if (vo.getContractStatus().equals(ContractEnums.ContractStatusEnums.canceled.getName())) {
                        vo.setContractStatus(ContractEnums.ContractStatusEnums.canceled.getIndex());
                    } else if (vo.getContractStatus().equals("已终止")) {// ContractEnums.ContractStatusEnums.done.getName()
                        vo.setContractStatus(ContractEnums.ContractStatusEnums.done.getIndex());
                    }
                    // 满足条件
                } else {
                    throw new ServiceException("合同状态错误");
                }
            }

            ContractDraftDetailSign sign = getSign(vo);
            if (sign.getSfs() != null) {
                List<String> names =
                    sign.getSfs().stream().map(TSigningSubjectExBo::getSigningSubjectName).collect(Collectors.toList());
                List<String> ids = sign.getSfs().stream().map(TSigningSubjectExBo::getId).collect(Collectors.toList());
                part.setSubjects(JsonUtil.getObjectToString(ids));
                part.setSubjectNames(StringUtils.join(names, "、"));
            }
            // 相对方的信息
            if (sign.getCfs() != null) {
                List<String> names = sign.getCfs().stream().map(TContractCounterpartBo::getContractCounterpartName)
                    .collect(Collectors.toList());
                List<String> ids =
                    sign.getCfs().stream().map(TContractCounterpartBo::getId).collect(Collectors.toList());
                part.setPartnerNames(StringUtils.join(names, "、"));
                part.setPartners(JsonUtil.getObjectToString(ids));
            }
            if (StringUtils.isEmpty(part.getSubjectNames())) {
                throw new ServiceException("我方主体信息有误，点击【合同基础配置-》签约主体管理】可以维护主体信息。");
            }
            if (StringUtils.isEmpty(part.getPartnerNames())) {
                throw new ServiceException("签约方信息有误，一个合同必须同时包含我方主体和对方主体。");
            }

            // 验证文件是否存在
            ConfDocument mainFileDoc = null;
            for (ConfDocument d : documents) {
                if (d.getFullName().equals(vo.getMainFilePath())) {
                    mainFileDoc = d;
                }
            }
            if (mainFileDoc == null) {
                throw new ServiceException("合同正文不存在,请检查excel中的合同正文设置");
            }

            String[] strs = {};
            if (StringUtils.isNotEmpty(vo.getAnnexFilePath())) {
                strs = vo.getAnnexFilePath().split(";");
            }

            for (String path : strs) {
                ConfDocument childFile = null;
                for (ConfDocument d : documents) {
                    if (d.getFullName().equals(path)) {
                        childFile = d;
                    }
                }
                if (childFile == null) {
                    throw new ServiceException("文件 " + path + " 不存在,请检查excel中合同附件设置");
                }
                String filePath = RuoYiConfig.getContractStockPath() + File.separator + childFile.getFilePath();
                File sourceAnnexFile = new File(filePath);

                if (!sourceAnnexFile.exists() || sourceAnnexFile.length() == 0) {
                    throw new ServiceException("服务器查询文件 " + filePath + " 不存在或为空");
                }
            }

            FormBo formBo = new FormBo();
            formBo.setName(vo.getContractTypeName());
            if (formVos.size() == 0) {
                throw new ServiceException("合同类型 " + vo.getContractTypeName() + " 不存在,请前往【合同基础配置-》合同类型配置】中添加该类型");
            }

            // 解析合同类型
            List<String> list = new ArrayList<String>();
            for (FormVo formVo : formVos) {
                if (formVo.getName().equals(vo.getContractTypeName())) {
                    list.add(formVo.getId().toString());
                }
            }
            if (list.size() == 0) {
                throw new ServiceException("合同类型 " + vo.getContractTypeName() + " 不存在,请前往【合同基础配置-》合同类型配置】中添加该类型");
            }
            getFormParentId(formVos.get(0).getId(), list);
            List<String> orderList = new ArrayList<String>();
            for (int i = 1; i <= list.size(); i++) {
                orderList.add(list.get(list.size() - i));
            }
            part.setContractType(JSONArray.toJSONString(orderList));

            Long userId = null;
            for (SysUser user : users) {
                if (vo.getContractChargeName().equals(user.getNickName())) {
                    userId = user.getUserId();
                }
            }
            if (userId == null) {
                throw new ServiceException("负责人 " + vo.getContractChargeName() + " 不存在");
            }
            part.setMerchant(JsonUtil.getObjectToString(sign));
            part.setContractChargeId(String.valueOf(userId));
            part.setContractChargeName(vo.getContractChargeName());
            part.setDrafterId(LoginHelper.getUserId().toString());
            part.setDrafterName(LoginHelper.getLoginUser().getNickName());
            // part.setDrafterDepartId(null);
            // part.setDrafterDepartName(null);
            // Form dynamicForm = new Form();
            // List<Long> contractType = JsonUtil.getJsonToList(part.getContractType(), Long.class);
            // FormVo form = formService.queryById(contractType.get(contractType.size() - 1));
            // part.setExtForm(JSONArray.toJSONString(form));
            part.setExtForm("{}");
            part.setExtData("{}");
            part.setRemarks(vo.getRemarks());
            part.setContractStatus(vo.getContractStatus());

            Map map = new HashMap();
            map.put("vo", vo);
            map.put("part", part);
            succData.add(map);

            successNum++;
            successMsg.append("<br/>").append(successNum).append("、合同 ").append(vo.getContractName()).append(" 导入成功");
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + ("、合同编号") + vo.getContractCode() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
            // throw new ServiceException(vo.getContractCode() + " 导入失败：" + e.getMessage());
        }
    }

    private void doImport(ContractStockImportVo vo, ContractDraft part, List<ConfFile> needAddFile,
        List<ContractDraftFiles> needImportFile, List<ContractDraft> needImportContract,
        List<ContractAuditForm> needImportForm) throws IOException {
        String tax = part.getTax().replace("%", "");
        part.setTax(tax);

        // 表单数据处理 end

        // 文件处理 start
        ConfDocument mainFileDoc = null;
        for (ConfDocument d : documents) {
            if (d.getFullName().equals(vo.getMainFilePath())) {
                mainFileDoc = d;
            }
        }
        if (mainFileDoc == null) {
            throw new ServiceException("合同正文不存在");
        }
        ConfFile mainFile = confFileServiceImpl.copyFileInStock(
            new File(RuoYiConfig.getContractStockPath() + File.separator + mainFileDoc.getFilePath()),
            mainFileDoc.getFullName(), "contractStock2");
        needAddFile.add(mainFile);
        // 合同主文件
        List<ContractDraftFilesModel> uploadFiles = new ArrayList<ContractDraftFilesModel>();
        // 附件文件
        List<ContractDraftFilesModel> uploadFiles2 = new ArrayList<ContractDraftFilesModel>();
        String[] strs = {};
        if (StringUtils.isNotEmpty(vo.getAnnexFilePath())) {
            strs = vo.getAnnexFilePath().split(";");
        }
        ContractDraftFilesModel mainFileModel = new ContractDraftFilesModel();
        mainFileModel.setName(mainFileDoc.getFullName());
        mainFileModel.setUid("" + mainFile.getId());
        mainFileModel.setUrl(mainFile.getUrl());
        mainFileModel.setFrom("upload");
        mainFileModel.setType(ContractDraftFilesModel.MAIN_FILE);
        uploadFiles.add(mainFileModel);
        // 复制附件文件
        for (String path : strs) {
            ConfDocument childFile = null;
            for (ConfDocument d : documents) {
                if (d.getFullName().equals(path)) {
                    childFile = d;
                }
            }
            if (childFile == null) {
                throw new ServiceException("文件 " + path + " 不存在或为空");
            }
            String filePath = RuoYiConfig.getContractStockPath() + File.separator + childFile.getFilePath();
            File sourceAnnexFile = new File(filePath);

            if (!sourceAnnexFile.exists() || sourceAnnexFile.length() == 0) {
                throw new ServiceException("文件 " + filePath + " 不存在或为空");
            }
            ConfFile file =
                confFileServiceImpl.copyFileInStock(sourceAnnexFile, childFile.getFullName(), "contractStock2");
            needAddFile.add(file);
            ContractDraftFilesModel model = new ContractDraftFilesModel();
            model.setName(childFile.getFullName());
            model.setUid("" + file.getId());
            model.setUrl(file.getUrl());
            model.setFrom("template");
            model.setType(ContractDraftFilesModel.ATTACHMENT_FILE);
            uploadFiles.add(model);

            uploadFiles2.add(model);
        }
        // 文件处理 end
        part.setContractStock(ContractDraftBo.IS_STOCK);

        // 印章签署完成
        part.setContractStampedStatus(ContractEnums.StampStatusEnums.pass.getIndex());
        // 收支类型：无收无支
        if ("0".equals(part.getInouttype())) {
            part.setAmount("0");
        }
        part.setId(IdUtil.getSnowflake().nextIdStr());
        // 处理审批表数据 end
        ContractDraftFiles contractDraftFilesBo = new ContractDraftFiles();
        contractDraftFilesBo.setFileGroupsJson(JsonUtils.toJsonString(uploadFiles));
        contractDraftFilesBo.setContractDraftId(part.getId());
        if (!StringUtil.isNullOrEmpty(JsonUtils.toJsonString(uploadFiles))) {

            uploadFiles.stream().forEach(fileDetailed -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                    contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                    contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                }
            });
        }
        contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        contractDraftFilesBo.setId(IdUtil.getSnowflake().nextIdStr());
        needImportFile.add(contractDraftFilesBo);
        part.setFileGroupsId(contractDraftFilesBo.getId());

        ConfFile sealFile = confFileServiceImpl.copyFileInStock(
            new File(RuoYiConfig.getContractStockPath() + File.separator + mainFileDoc.getFilePath()),
            mainFileDoc.getFullName(), "contractStock2");
        needAddFile.add(sealFile);
        ContractDraftFilesModel sealFileModel = new ContractDraftFilesModel();
        sealFileModel.setName(mainFileDoc.getFullName());
        sealFileModel.setUid("" + mainFile.getId());
        sealFileModel.setUrl(sealFile.getUrl());
        sealFileModel.setFrom("upload");
        sealFileModel.setType(ContractDraftFilesModel.MAIN_FILE);
        uploadFiles2.add(sealFileModel);

        ContractDraftFiles contractDraftFilesBo2 = new ContractDraftFiles();
        String fileId = IdUtil.getSnowflake().nextIdStr();
        contractDraftFilesBo2.setId(fileId);
        contractDraftFilesBo2.setFileGroupsJson(JsonUtils.toJsonString(uploadFiles2));
        contractDraftFilesBo2.setContractDraftId(part.getId());
        if (!StringUtil.isNullOrEmpty(JsonUtils.toJsonString(uploadFiles2))) {

            uploadFiles2.stream().forEach(fileDetailed2 -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed2.getType())) {
                    contractDraftFilesBo2.setMainFileId(fileDetailed2.getUid());
                    contractDraftFilesBo2.setMainFileName(fileDetailed2.getName());
                }
            });
        }
        contractDraftFilesBo2.setFileType(ContractDraftFilesBo.FILE_TYPE_SEAL);
        needImportFile.add(contractDraftFilesBo2);
        part.setSealFilesId(Long.valueOf(fileId));

        // 处理审批表数据 start
        ContractAuditForm add = new ContractAuditForm();
        if (StringUtils.isNotEmpty(part.getTax())) {
            add.setTax(tax);
            add.setTaxAmount(part.getTaxAmount());
            add.setExcludeTaxAmount(part.getExcludeTaxAmount());
            add.setInvoiceType(part.getInvoiceType());
        }
        add.setApplyUserId("" + LoginHelper.getUserId());
        add.setApplyUserName(LoginHelper.getLoginUser().getNickName());
        add.setApplyDept("" + LoginHelper.getLoginUser().getDeptIds()[0]);
        add.setApplyDeptName(LoginHelper.getLoginUser().getDeptNames()[0]);
        add.setSubjectNames(part.getSubjectNames());
        add.setPartnerNames(part.getPartnerNames());
        add.setSubjects(part.getSubjects());
        add.setPartners(part.getPartners());
        add.setContractId(Long.valueOf(part.getId()));
        add.setContractName(part.getContractName());
        add.setContractCode(part.getContractCode());
        add.setAmount(part.getAmount());
        add.setCurrency(part.getCurrency());
        add.setInouttype(part.getInouttype());
        add.setRemarks(part.getRemarks());
        add.setMerchant(part.getMerchant());
        if (StringUtils.isNotEmpty(part.getProjectId())) {
            add.setProjectName(part.getProjectName());
            add.setProjectId(Long.valueOf(part.getProjectId()));
            add.setProjectCode(part.getProjectCode());
        }
        // 收支类型：无收无支
        if ("0".equals(add.getInouttype())) {
            add.setAmount("0");
        }
        add.setEffectiveTime(part.getEffectiveTime());
        add.setEndTime(part.getEndTime());
        add.setEndTimeType(part.getEndTimeType());
        add.setStampOrder(vo.getStampOrder());
        // 反查印章类型 start
        String[] stampTypeStrs = vo.getStampType().split("、");

        List<String> stampTypeList = new ArrayList<String>();
        for (String s : stampTypeStrs) {
            String stampTypeValue = dictService.getDictValue("SEAL_TYPE", s);
            if (StringUtil.isNullOrEmpty(stampTypeValue)) {
                throw new ServiceException("印章类型 " + s + " 不存在，如果需要添加新章请联系管理员");
            }
            stampTypeList.add(stampTypeValue);
        }
        add.setStampType(JSONArray.toJSONString(stampTypeList));
        // 反查印章类型 end

        add.setAuditCode(part.getContractCode());
        add.setAuditStatus(ContractEnums.ApproveStatusEnums.progress.getIndex());
        add.setCertificateType("[]");
        part.setCertificateType("[]");
        add.setExtForm("{}");
        add.setId(IdUtil.getSnowflake().nextId());
        add.setIsTemplate(part.getIsTemplate());
        add.setMoneyPeriod(part.getMoneyPeriod());
        needImportForm.add(add);

        part.setAuditId(add.getId());
        part.setEndTime(part.getEndTime());
        part.setCoordinationStatus(ContractEnums.CoordinationStatusEnums.none.getIndex());
        needImportContract.add(part);

        // 合同归档
        // 为了提升大数据导入性能，先去掉合同归档
        // ContractArchivesFileBo contractArchivesFileBo = new ContractArchivesFileBo();
        // ConfArchivesBo confArchivesBo = new ConfArchivesBo();
        // confArchivesBo.setArchivesCode(vo.getArchives());
        // List<ConfArchivesVo> confArchivesList = confArchivesService.queryList(confArchivesBo);
        // ContractDraftBo contractDraftBo = new ContractDraftBo();
        // contractDraftBo.setId(part.getId());
        // contractDraftBo.setArchivesId(confArchivesList.get(0).getId());
        // contractArchivesFileService.updateArchive(contractDraftBo);
    }

    @Override
    @Transactional
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 全部数据校验通过之后才执行导入操作
        if (failureNum == 0) {
            // 每500条数据执行一次导入操作
            int batchSize = 500;
            for (int i = 0; i * batchSize < succData.size(); i++) {
                List<Map> childList = new ArrayList<>();
                if ((i + 1) * batchSize < succData.size()) {
                    childList = succData.subList(i * batchSize, (i + 1) * batchSize);
                } else {
                    childList = succData.subList(i * batchSize, succData.size());
                }
                List<String> contractCodes = new ArrayList<String>();
                List<ConfFile> needAddFile = new ArrayList<>();
                List<ContractDraftFiles> needImportFile = new ArrayList<ContractDraftFiles>();
                List<ContractDraft> needImportContract = new ArrayList<ContractDraft>();
                List<ContractAuditForm> needImportForm = new ArrayList<>();

                for (Map map : childList) {
                    ContractStockImportVo vo = (ContractStockImportVo)map.get("vo");
                    ContractDraft draft = (ContractDraft)map.get("part");
                    contractCodes.add(vo.getContractCode());
                    try {
                        this.doImport(vo, draft, needAddFile, needImportFile, needImportContract, needImportForm);
                    } catch (IOException e) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + ("、合同编号") + vo.getContractCode() + " 导入失败：";
                        failureMsg.append(msg).append(e.getMessage());
                        return;
                    }
                }

                // 验证合同编号是否有冲突
                List<ContractDraft> vos = this.contractDraftService.queryListRepeat(contractCodes);
                if (vos.size() > 0) {
                    for (ContractDraft d : vos) {
                        failureNum++;
                        String msg = "<br/>" + failureNum + ("、合同编号") + d.getContractCode() + " 导入失败：";
                        failureMsg.append(msg).append("合同编号已经存在，请更换编号");
                    }
                    return;
                }

                this.confFileMapper.insertBatch(needAddFile);
                this.contractDraftFilesMapper.insertBatch(needImportFile);
                this.contractDraftMapper.insertBatch(needImportContract);
                this.contractAuditFormMapper.insertBatch(needImportForm);
            }
        }
    }

    @Override
    @Transactional
    public ExcelResult<ContractStockImportVo> getExcelResult() {
        return new ExcelResult<ContractStockImportVo>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                // return successMsg.toString();
                return "恭喜您，数据已全部导入成功！共 " + successNum + " 条";
            }

            @Override
            public List<ContractStockImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

    private List<String> getFormParentId(Long id, List<String> ids) {
        FormVo vo = null;
        for (FormVo v : formVos) {
            if (v.getId().equals(id)) {
                vo = v;
            }
        }
        if (vo == null) {
            throw new ServiceException("合同类型父节点不存在！");
        }
        if (!"0".equals(vo.getParentId().toString())) {
            ids.add(vo.getParentId().toString());
            return this.getFormParentId(vo.getParentId(), ids);
        } else {
            return ids;
        }
    }

}
