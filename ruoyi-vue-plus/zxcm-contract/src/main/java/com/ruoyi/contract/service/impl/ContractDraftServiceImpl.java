package com.ruoyi.contract.service.impl;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBatchData;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractStatusBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.template.domain.bo.TemplateLinkRelationBo;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.template.domain.vo.TemplateLinkRelationVo;
import com.ruoyi.template.service.ITemplateContractService;
import com.ruoyi.template.service.impl.TemplateLinkRelationServiceImpl;
import com.ruoyi.util.TaxUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import io.netty.util.internal.StringUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同草拟Service业务层处理
 *
 * @author xiaolei
 * @date 2022-08-17
 */
@RequiredArgsConstructor
@Service
public class ContractDraftServiceImpl implements IContractDraftService {

    private final ContractDraftMapper baseMapper;
    private final ContractDraftMapper contractDrafterMapper;
    private final ContractDraftFilesServiceImpl contractDraftFilesServiceImpl;
    private final IFormService iFormService;
    private final IConfFileService confFileServiceImpl;
    private final ITemplateContractService templateContractServiceImpl;
    @Autowired
    private TemplateLinkRelationServiceImpl templateLinkRelationService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ContractAuditFormMapper contractAuditFormMapper;
    @Autowired
    private IFormFieldService iformFieldService;
    private static final String CODE = "CODE_RULE";
    private static final String CODE_SUB = "SUB_CODE_RULE";
    private static final String CODE_SP = "SP_CODE_RULE";
    private final IConfBillRuleService confBillRuleService;
    private final ITSigningSubjectService iTSigningSubjectService;
    private final ISysDeptService sysDeptService;
    private final IFormService formService;

    /**
     * 查询合同草拟
     */
    @Override
    public ContractDraftVo queryById(String id) {
        ContractDraftVo vo = baseMapper.selectVoById(id);
        getContractDetail(vo);
        return vo;
    }

    private void getContractDetail(ContractDraftVo vo) {
        ContractDraftFilesVo contractDraftFilesVo =
            contractDraftFilesServiceImpl.queryDraftFileByContractId(vo.getId(), vo.getFileGroupsVersionName());
        vo.setFileGroup(contractDraftFilesVo == null ? null : contractDraftFilesVo.getFileGroupsJson());
        List<Long> contractType = JsonUtil.getJsonToList(vo.getContractType(), Long.class);
        FormVo form = iFormService.queryById(contractType.get(contractType.size() - 1));
        vo.setForm(form);

        // 添加最后一次审批的记录
        if (vo.getAuditId() != null) {
            ContractAuditForm auditForm = contractAuditFormMapper.selectById(vo.getAuditId());
            vo.setAuditForm(auditForm);
        }
    }

    /**
     * 查询合同草拟
     */
    @Override
    public ContractDraftVo queryByCode(String contractCode) {
        LambdaQueryWrapper<ContractDraft> wrapper = new LambdaQueryWrapper<ContractDraft>();
        wrapper.eq(ContractDraft::getContractCode, contractCode);
        ContractDraftVo vo = baseMapper.selectVoOne(wrapper);
        getContractDetail(vo);
        return vo;
    }

    /**
     * 查询我的合同草拟列表
     */
    @Override
    public TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);
        lqw.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.draft.getIndex());
        Page<ContractDraft> result = baseMapper.selectDraftPage(pageQuery.build(), lqw);

        Page<ContractDraftVo> voPage = new Page<>(result.getCurrent(), result.getSize(), result.getTotal());
        if (CollUtil.isEmpty(result.getRecords())) {
        } else {
            voPage.setRecords(BeanCopyUtils.copyList(result.getRecords(), ContractDraftVo.class));
        }
        return TableDataInfo.build(voPage);
    }

    /**
     * 查询合同草拟列表
     */
    @Override
    public List<ContractDraftVo> queryList(ContractDraftBo bo) {
        LambdaQueryWrapper<ContractDraft> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractDraft> buildQueryWrapper(ContractDraftBo bo) {

        LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), ContractDraft::getContractName, bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), ContractDraft::getContractCode, bo.getContractCode());
        lqw.eq(StringUtils.isNotBlank(bo.getContractType()), ContractDraft::getContractType, bo.getContractType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraft::getContractCollaborators,
            bo.getContractCollaborators());
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between(ContractDraft::getCreateTime, new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }
        lqw.eq(StringUtils.isNotEmpty(bo.getContractStock()), ContractDraft::getContractStock, bo.getContractStock());
        lqw.eq(ContractDraft::getDelFlag, "0");
        lqw.orderByDesc(ContractDraft::getUpdateTime);
        lqw.orderByAsc(ContractDraft::getId);
        return lqw;
    }

    /**
     * 新增合同草拟
     * 
     * @throws IOException
     */
    @Override
    @Transactional
    public ContractDraft insertByBo(ContractDraftBo bo) throws IOException {

        ContractDraft add = BeanUtil.toBean(bo, ContractDraft.class);
        validEntityBeforeSave(add);
        add.setContractCode(null);
        List<ContractDraftFilesModel> uploadFiles =
            JsonUtil.getJsonToList(bo.getFileGroup(), ContractDraftFilesModel.class);

        if (StringUtils.isEmpty(bo.getFileGroup())) {
            throw new ServiceException("合同的文件不能为空");
        }

        if (StringUtils.isNotBlank(bo.getContractTemplateId())) {
            copyTemplateFile(bo, uploadFiles);
        }

        // 验证是否有主文件，没有主文件报错
        boolean hasMainFile = false;
        for (ContractDraftFilesModel model : uploadFiles) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
            }
        }
        if (!hasMainFile) {
            throw new ServiceException("合同文件必须包含一个合同正文");
        }

        if (StringUtils.isEmpty(bo.getRelatedType())) {
            // 没有设置合同关联类型，默认就是主合同
            add.setRelatedType("main");
        }

        // 非主合同必须有关联合同
        if (!add.getRelatedType().equals("main") && StringUtils.isEmpty(bo.getRelatedContractId())) {
            throw new ServiceException("子合同与补充协议必须选择关联合同");
        }

        // 查询关联合同信息
        if (StringUtils.isNotEmpty(bo.getRelatedContractId())) {
            ContractDraft related = this.contractDrafterMapper.selectById(bo.getRelatedContractId());
            add.setRelatedContractCode(related.getContractCode());
            add.setRelatedContractId(related.getId());
            add.setRelatedContractName(related.getContractName());
            add.setRelatedTime(new Date());
        }

        LoginUser loginUser = LoginHelper.getLoginUser();
        add.setContractChargeId(loginUser.getUserId().toString());
        add.setContractChargeName(loginUser.getNickName());
        add.setDrafterName(loginUser.getNickName());
        add.setDrafterId(loginUser.getUserId().toString());

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
            contractDraftFilesBo.setFileGroupsJson(JsonUtils.toJsonString(uploadFiles));
            contractDraftFilesBo.setContractDraftId(add.getId());
            if (!StringUtil.isNullOrEmpty(bo.getFileGroup())) {

                uploadFiles.stream().forEach(fileDetailed -> {
                    if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                        contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                        contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                    }
                });
            }
            contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
            contractDraftFilesServiceImpl.insertByBo(contractDraftFilesBo);

            ContractEvent event = new ContractEvent(this, add.getId(), ContractEventEnum.add);
            applicationEventPublisher.publishEvent(event);
        }
        return add;
    }

    // 复制模板文件到合同主文件
    public List<ContractDraftFilesModel> copyTemplateFile(ContractDraftBo bo, List<ContractDraftFilesModel> uploadFiles)
        throws IOException {
        // 查询合同下的文件
        String templateId = bo.getContractTemplateId();
        TemplateContractVo templateContract = templateContractServiceImpl.queryById(templateId);

        String localPath = RuoYiConfig.getProfile();
        String mainFilePath =
            localPath + StringUtils.substringAfter(templateContract.getMainFilePath(), Constants.RESOURCE_PREFIX);
        // 复制主文件
        String suffix = StringUtils.substring(templateContract.getMainFileName(),
            templateContract.getMainFileName().lastIndexOf("."), templateContract.getMainFileName().length());
        String fileName = bo.getContractName() + suffix;
        ConfFile mainFile = confFileServiceImpl.copyFile(new File(mainFilePath), fileName, "contract");
        ContractDraftFilesModel mainFileModel = new ContractDraftFilesModel();
        mainFileModel.setName(fileName);
        mainFileModel.setUid("" + mainFile.getId());
        mainFileModel.setUrl(mainFile.getUrl());
        mainFileModel.setFrom("template");
        mainFileModel.setType(ContractDraftFilesModel.MAIN_FILE);
        uploadFiles.add(mainFileModel);

        List<TemplateAttachmentVo> templateAttachmentVoList =
            JsonUtils.parseArray(templateContract.getFileGroup(), TemplateAttachmentVo.class);

        // 复制附件文件
        for (TemplateAttachmentVo vo : templateAttachmentVoList) {

            String filePath =
                localPath + StringUtils.substringAfter(vo.getAttachmentFilePath(), Constants.RESOURCE_PREFIX);
            // 保存文件到file表
            ConfFile file = confFileServiceImpl.copyFile(new File(filePath), vo.getAttachmentFileName(), "contract");

            ContractDraftFilesModel model = new ContractDraftFilesModel();
            model.setName(vo.getAttachmentFileName());
            model.setUid("" + file.getId());
            model.setUrl(file.getUrl());
            model.setFrom("template");
            model.setType(ContractDraftFilesModel.ATTACHMENT_FILE);
            uploadFiles.add(model);
        }

        // 查询关联模板的文件
        TemplateLinkRelationBo linkBo = new TemplateLinkRelationBo();
        linkBo.setParentId(templateId);
        List<TemplateLinkRelationVo> relations = templateLinkRelationService.queryList(linkBo);
        for (TemplateLinkRelationVo relation : relations) {

            TemplateContractVo childTemplate = templateContractServiceImpl.queryById(relation.getChildId());
            String childMainFilePath =
                localPath + StringUtils.substringAfter(childTemplate.getMainFilePath(), Constants.RESOURCE_PREFIX);
            // 复制关联主文件
            ConfFile childMainFile =
                confFileServiceImpl.copyFile(new File(childMainFilePath), childTemplate.getMainFileName(), "contract");
            ContractDraftFilesModel childMainFileModel = new ContractDraftFilesModel();
            childMainFileModel.setName(childTemplate.getMainFileName());
            childMainFileModel.setUid("" + childMainFile.getId());
            childMainFileModel.setUrl(childMainFile.getUrl());
            childMainFileModel.setFrom("template");
            childMainFileModel.setType(ContractDraftFilesModel.ATTACHMENT_FILE);
            uploadFiles.add(childMainFileModel);

            List<TemplateAttachmentVo> childAttachmentVoList =
                JsonUtils.parseArray(childTemplate.getFileGroup(), TemplateAttachmentVo.class);

            // 复制关联附件文件
            for (TemplateAttachmentVo vo : childAttachmentVoList) {

                String filePath =
                    localPath + StringUtils.substringAfter(vo.getAttachmentFilePath(), Constants.RESOURCE_PREFIX);
                // 保存文件到file表
                ConfFile file =
                    confFileServiceImpl.copyFile(new File(filePath), vo.getAttachmentFileName(), "contract");

                ContractDraftFilesModel model = new ContractDraftFilesModel();
                model.setName(vo.getAttachmentFileName());
                model.setUid("" + file.getId());
                model.setUrl(file.getUrl());
                model.setFrom("template");
                model.setType(ContractDraftFilesModel.ATTACHMENT_FILE);
                uploadFiles.add(model);
            }
        }
        Collections.sort(uploadFiles);
        return uploadFiles;
    }

    /**
     * 修改合同草拟
     */
    @Override
    @Transactional
    public Boolean updateByBo(ContractDraftBo bo) {
        ContractDraft update = BeanUtil.toBean(bo, ContractDraft.class);
        validEntityBeforeSave(update);

        List<ContractDraftFilesModel> uploadFiles =
            JsonUtil.getJsonToList(bo.getFileGroup(), ContractDraftFilesModel.class);

        if (StringUtils.isEmpty(bo.getFileGroup())) {
            throw new ServiceException("合同的文件不能为空");
        }

        // 验证是否有主文件，没有主文件报错
        boolean hasMainFile = false;
        for (ContractDraftFilesModel model : uploadFiles) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
            }
        }
        if (!hasMainFile) {
            throw new ServiceException("合同文件必须包含一个合同正文");
        }

        /* 修改合同基本信息时,对合同文件内容进行修改 start */
        ContractDraftFilesVo contractDraftFilesVo =
            contractDraftFilesServiceImpl.queryDraftFileByContractId(update.getId(), update.getFileGroupsVersionName());
        if (contractDraftFilesVo != null) {
            ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
            contractDraftFilesBo.setId(contractDraftFilesVo.getId());
            contractDraftFilesBo.setFileGroupsJson(bo.getFileGroup());
            if (!StringUtil.isNullOrEmpty(bo.getFileGroup())) {
                List<ContractDraftFilesModel> list =
                    JsonUtil.getJsonToList(bo.getFileGroup(), ContractDraftFilesModel.class);
                list.stream().forEach(fileDetailed -> {
                    if ("0".equals(fileDetailed.getType())) {
                        contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                        contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                    }
                });
            }
            contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);

            contractDraftFilesServiceImpl.updateByBo(contractDraftFilesBo);
        }
        /* 修改合同基本信息时,对合同文件内容进行修改 end */

        return baseMapper.updateById(update) > 0;
    }

    // /**
    // * 添加协同人，协同状态变更为“协同中”
    // */
    // @Transactional
    // public Boolean addContractCollaborators(ContractDraftBo bo) {
    //
    // if (!StringUtil.isNullOrEmpty(bo.getContractCollaborators())) {
    //
    // String contractCollaborators = "";
    // StringBuffer contractCollaboratorsName = new StringBuffer();
    //
    // List<ContractCollaborators> list = JsonUtil.getJsonToList(bo.getContractCollaborators(),
    // ContractCollaborators.class);
    // contractCollaborators = JSONArray.toJSONString(list);
    // bo.setContractCollaborators(contractCollaborators);
    // bo.setCoordinationStatus(ContractEnums.CoordinationStatusEnums.progess.getIndex());
    //
    // if (list == null || list.size() == 0) {
    // throw new ServiceException("请选择协同人");
    // }
    //
    // Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
    // contractCollaboratorsName.append(list.get(index).getName());
    // if (list.size() - 1 != index) {
    // contractCollaboratorsName.append("、");
    // }
    // });
    // ContractDraft update = BeanUtil.toBean(bo, ContractDraft.class);
    // update.setContractCollaboratorsName(contractCollaboratorsName.toString());
    //
    // ContractDraftFilesVo contractDraftFilesVo = contractDraftFilesServiceImpl
    // .queryDraftFileByContractId(update.getId(), update.getFileGroupsVersionName());
    // if (contractDraftFilesVo != null) {
    // ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
    // contractDraftFilesBo.setId(contractDraftFilesVo.getId());
    // contractDraftFilesBo.setContractCollaborators(contractCollaborators);
    // contractDraftFilesBo.setCoordinationStatus(ContractEnums.CoordinationStatusEnums.progess.getIndex());
    // contractDraftFilesServiceImpl.updateByBo(contractDraftFilesBo);
    // }
    //
    // // 清空该合同的协同表数据，重新添加协同人信息
    // coordinationService.deleteByContractId(Long.valueOf(bo.getId()));
    // for (ContractCollaborators c : list) {
    // ContractDraftCoordination cdc = new ContractDraftCoordination();
    // cdc.setContractId(Long.valueOf(bo.getId()));
    // cdc.setUserId(Long.valueOf(c.getId()));
    // cdc.setInviterId(LoginHelper.getLoginUser().getUserId());
    // cdc.setInviteTime(new Date());
    // coordinationService.insert(cdc);
    // }
    //
    // return baseMapper.updateById(update) > 0;
    //
    // } else {
    // throw new ServiceException("未添加任何协同人");
    // }
    //
    // }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractDraft entity) {}

    /**
     * 修改合同状态
     *
     * @param bo
     * @return
     */
    @Transactional
    public Boolean updateStstusByBo(ContractStatusBo bo) {
        ContractDraft update = BeanUtil.toBean(bo, ContractDraft.class);
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public List<ContractDraft> getStartingContract(Date smallDate, Date bigDate) throws ParseException {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.eq("contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());// 履行中
        lqw.between("effective_time", smallDate, bigDate);
        lqw.orderByDesc("create_time");
        List<ContractDraft> list = contractDrafterMapper.selectList(lqw);
        return list;
    }

    @Override
    public List<ContractDraft> getCloingContract(Date smallDate, Date bigDate) throws ParseException {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.eq("contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());// 履行中
        lqw.between("end_time", smallDate, bigDate);
        lqw.isNull("renewed_status");
        lqw.orderByDesc("create_time");
        List<ContractDraft> list = contractDrafterMapper.selectList(lqw);
        return list;
    }

    @Override
    public List<ContractDraft> getClosedContract() throws ParseException {
        String date = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.eq("contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());// 履行中
        lqw.lt("end_time", date);
        lqw.isNotNull("renewed_status");
        List<ContractDraft> list = contractDrafterMapper.selectList(lqw);
        return list;
    }

    /**
     * 查询盖章之后迟迟没有上传双章的合同进行提示
     */
    @Override
    public List<ContractDraft> getBackContract(Date smallDate, Date bigDate) throws ParseException {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.eq("contract_status", ContractEnums.ContractStatusEnums.signing.getIndex());// 履行中
        lqw.eq("contract_stamped_status", ContractEnums.StampStatusEnums.pass.getIndex());
        lqw.between("contract_stamped_time", smallDate, bigDate);
        lqw.orderByDesc("create_time");
        List<ContractDraft> list = contractDrafterMapper.selectList(lqw);
        return list;
    }

    public static String getFulfilStatus(Date effectiveTime, Date endTime, String changeStatus) {
        if (!StringUtils.isBlank(changeStatus)
            && changeStatus.equals(ContractEnums.ChangeStatusEnums.doing.getIndex())) {
            return ContractEnums.FulfilStatusEnums.change.getIndex();
        }
        if (effectiveTime != null) {
            if (System.currentTimeMillis() - effectiveTime.getTime() < 0) {
                return ContractEnums.FulfilStatusEnums.notEffective.getIndex();
            } else {
                if (endTime != null) {
                    if (System.currentTimeMillis() - endTime.getTime() < 0) {
                        return ContractEnums.FulfilStatusEnums.effective.getIndex();
                    } else {
                        return ContractEnums.FulfilStatusEnums.expired.getIndex();
                    }
                } else {
                    return ContractEnums.FulfilStatusEnums.effective.getIndex();
                }
            }
        } else {
            return ContractEnums.FulfilStatusEnums.none.getIndex();
        }
    }

    public static String getContractStatusShow(ContractDraftVo draft) {
        return ContractDraftServiceImpl.getContractStatusShow(BeanCopyUtils.copy(draft, ContractDraft.class));
    }

    public static String getContractStatusShow(ContractDraft draft) {
        if (StringUtils.isEmpty(draft.getContractStatus())) {
            return "";
        }
        // 合同状态不为空
        if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {
            return "拟定中";
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.canceled.getIndex())) {
            return "已作废";
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
            if (draft.getContractApproveStatus().equals("1")) {
                return "审批中";
            } else if (draft.getContractApproveStatus().equals("2")) {
                return "审批通过";
            } else if (draft.getContractApproveStatus().equals("3")) {
                return "审批不通过";
            }
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.signing.getIndex())) {
            if (draft.getContractStampedStatus().equals("1")) {
                return "盖章中";
            } else if (draft.getContractStampedStatus().equals("2")) {
                return "已盖章";
            } else if (draft.getContractStampedStatus().equals("3")) {
                return "拒绝盖章";
            }
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.signed.getIndex())) {
            if (draft.getContractReviewStatus().equals("4")) {
                return "待复核";
            } else if (draft.getContractReviewStatus().equals("5")) {
                return "复核失败";
            } else if (draft.getContractReviewStatus().equals("6")) {
                return "复核通过";
            }
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())) {
            String fulfilStatus = ContractDraftServiceImpl.getFulfilStatus(draft.getEffectiveTime(), draft.getEndTime(),
                draft.getContractChangeStatus());
            if (StringUtils.isEmpty(fulfilStatus)) {
                return "";
            } else {
                return ContractEnums.FulfilStatusEnums.findEnumByindex(fulfilStatus).getName();
            }
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getIndex())) {
            return "已中止";
        } else if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.done.getIndex())) {
            return "已结束";
        }
        return "";
    }

    @Override
    public ContractDraftFilesBo addNewVersion(ContractDraftFilesBo bo) {
        ContractDraft contract = this.baseMapper.selectById(bo.getContractDraftId());
        //批处理合同不下允许上传新版本
        if(contract.getBatch().equals("1")) {
            throw new ServiceException("合并审批的合同不允许上传新版本");
        }      
        // 验证版本号的格式 v x.x
        if (StringUtils.isEmpty(bo.getFileGroupsVersionName())) {
            throw new ServiceException("新版本号不能为空");
        }

        if (!bo.getFileGroupsVersionName().substring(0, 1).equals("V")) {
            throw new ServiceException("版本号必须以大写 V开头");
        }
        float version = 0;
        try {
            version = Float.valueOf(bo.getFileGroupsVersionName().substring(1));
        } catch (Exception e) {
            throw new ServiceException("版本号格式不正确");
        }

        float oldVersion = Float.valueOf(contract.getFileGroupsVersionName().substring(1));
        if (oldVersion >= version) {
            throw new ServiceException("新版本号必须大于上一个版本号");
        }

        List<ContractDraftFilesModel> uploadFiles =
            JsonUtil.getJsonToList(bo.getFileGroupsJson(), ContractDraftFilesModel.class);
        if (uploadFiles.size() == 0) {
            throw new ServiceException("合同的文件不能为空");
        }
        uploadFiles.stream().forEach(fileDetailed -> {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                bo.setMainFileId(fileDetailed.getUid());
                bo.setMainFileName(fileDetailed.getName());
            }
        });
        if (StringUtils.isEmpty(bo.getMainFileId())) {
            throw new ServiceException("合同文件必须选择一个主文件");
        }

        int oldVersionInt = Integer.valueOf(contract.getFileGroupsVersion());
        bo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        bo.setFileGroupsVersion(oldVersionInt + 1 + "");
        contractDraftFilesServiceImpl.insertByBo(bo);

        contract.setFileGroupsVersion(bo.getFileGroupsVersion());
        contract.setFileGroupsVersionName(bo.getFileGroupsVersionName());
        contract.setFileGroupsId(bo.getId());
        this.baseMapper.updateById(contract);
        return bo;
    }

    @Transactional
    @Override
    public void deleteContract(String contractId) {
        ContractDraft draft = this.baseMapper.selectById(contractId);
        if (!draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())) {

            // 是否存量合同，存量合同可以删除
            if (StringUtils.isNotEmpty(draft.getContractStock()) && draft.getContractStock().equals("1")) {
                // 存量合同
            } else {
                // 非存量合同
                if (draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())
                    && draft.getContractApproveStatus().equals(ContractEnums.ApproveStatusEnums.reject.getIndex())) {
                    // 可以删除
                } else {
                    throw new ServiceException("该合同不可删除或作废");
                }
            }
        }

        LambdaUpdateWrapper<ContractDraft> luw = new LambdaUpdateWrapper<ContractDraft>();

        luw.eq(ContractDraft::getId, contractId).set(ContractDraft::getDelFlag, "2")
            .set(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.canceled.getIndex());
        this.baseMapper.update(null, luw);

        DataDeleteEvent event = new DataDeleteEvent(this, DataDeleteEvent.TABLE_CONTRACT, contractId);
        applicationEventPublisher.publishEvent(event);
    }

    @EventListener
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_CONTRACT_TYPE)) {
            LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
            lqw.like(ContractDraft::getContractType, "\"" + event.getId() + "\"");
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该合同类型已被使用");
            }
        }
    }

    @Override
    public List<ContractDraft> queryListRepeat(List<String> contractCodes) {
        List<ContractDraft> list = new ArrayList<ContractDraft>();
        if (contractCodes.size() > 0) {
            QueryWrapper<ContractDraft> lqw = Wrappers.query();

            lqw.in("contract_code", contractCodes);
            list = contractDrafterMapper.selectList(lqw);
        }

        return list;
    }

    @Override
    public ContractDraft insertByBatchBo(ContractDraftBo bo) throws IOException {
        ContractDraft add = BeanUtil.toBean(bo, ContractDraft.class);
        add.setBatchJson(JSONUtil.toJsonStr(bo.getBatchJson()));
        add.setBatch("1");

        // 基于batchJson数据封装文件
        List<ContractDraftFilesModel> files = new ArrayList<ContractDraftFilesModel>();

        for (int i = 0; i < bo.getBatchJson().size(); i++) {
            ContractBatchData data = bo.getBatchJson().get(i);
            int currentIndex = i+1;
            if (i == 0) {
                data.getSelectedFiles().stream().forEach(item -> {
                    item.setIndex(currentIndex);
                    files.add(item);
                });
            } else {
                List<ContractDraftFilesModel> selectedFiles = data.getSelectedFiles();
                Collections.sort(selectedFiles);
                selectedFiles.stream().forEach(item -> {
                    ContractDraftFilesModel model = BeanUtil.toBean(item, ContractDraftFilesModel.class);
                    model.setType("1"); // 统一标为附件
                    model.setIndex(currentIndex);
                    files.add(model);
                });
            }
        }

        validEntityBeforeSave(add);
        add.setContractCode(null);

        // if (StringUtils.isEmpty(bo.getFileGroup())) {
        // throw new ServiceException("合同的文件不能为空");
        // }

        // if (StringUtils.isNotBlank(bo.getContractTemplateId())) {
        // copyTemplateFile(bo, uploadFiles);
        // }

        // 验证是否有主文件，没有主文件报错
        boolean hasMainFile = false;
        for (ContractDraftFilesModel model : files) {
            if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(model.getType())) {
                hasMainFile = true;
            }
        }
        if (!hasMainFile) {
            throw new ServiceException("合同文件必须包含一个合同正文");
        }

        if (StringUtils.isEmpty(bo.getRelatedType())) {
            // 没有设置合同关联类型，默认就是主合同
            add.setRelatedType("main");
        }

        // 非主合同必须有关联合同
        if (!add.getRelatedType().equals("main") && StringUtils.isEmpty(bo.getRelatedContractId())) {
            throw new ServiceException("子合同与补充协议必须选择关联合同");
        }

        // 查询关联合同信息
        if (StringUtils.isNotEmpty(bo.getRelatedContractId())) {
            ContractDraft related = this.contractDrafterMapper.selectById(bo.getRelatedContractId());
            add.setRelatedContractCode(related.getContractCode());
            add.setRelatedContractId(related.getId());
            add.setRelatedContractName(related.getContractName());
            add.setRelatedTime(new Date());
        }

        LoginUser loginUser = LoginHelper.getLoginUser();
        add.setContractChargeId(loginUser.getUserId().toString());
        add.setContractChargeName(loginUser.getNickName());
        add.setDrafterName(loginUser.getNickName());
        add.setDrafterId(loginUser.getUserId().toString());

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
            contractDraftFilesBo.setFileGroupsJson(JsonUtils.toJsonString(files));
            contractDraftFilesBo.setContractDraftId(add.getId());

            files.stream().forEach(fileDetailed -> {
                if (ContractEnums.FileTypeEnums.mainFile.getIndex().equals(fileDetailed.getType())) {
                    contractDraftFilesBo.setMainFileId(fileDetailed.getUid());
                    contractDraftFilesBo.setMainFileName(fileDetailed.getName());
                }
            });
            contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
            contractDraftFilesServiceImpl.insertByBo(contractDraftFilesBo);

            ContractEvent event = new ContractEvent(this, add.getId(), ContractEventEnum.add);
            applicationEventPublisher.publishEvent(event);
        }
        return add;
    }

    /**
     * 将合并提交的合同进行拆分
     * 根据预设的合同信息设置新合同的信息，从审批过的合同中拆分合同文件到各个分合同中
     * 
     * @param contractId
     * @return 
     * @throws IllegalAccessException
     */
    @Transactional
    @Override
    public List<ContractDraft> splitBatchContract(String contractId) throws IllegalAccessException {
        ContractDraft draft = this.baseMapper.selectById(contractId);
        ContractAuditForm form = this.contractAuditFormMapper.selectById(draft.getAuditId());
        // 查询合同草稿文件
        ContractDraftFilesVo draftFiles =
            contractDraftFilesServiceImpl.queryDraftFileByContractId(draft.getId(), draft.getFileGroupsVersionName());
        List<ContractBatchData> batchData = JsonUtils.parseArray(draft.getBatchJson(), ContractBatchData.class);
        JSONArray subjectArray = JSONUtil.parseArray(draft.getSubjects());
        TSigningSubjectVo subject = this.iTSigningSubjectService.queryById(subjectArray.getStr(0));
        JSONArray contractTypeArray = JSONUtil.parseArray(draft.getContractType());
        FormVo formVo =
            this.formService.queryById(Long.valueOf(contractTypeArray.getStr(contractTypeArray.size() - 1)));
        SysDept dept = sysDeptService.selectDeptById(Long.valueOf(form.getApplyDept()));
        List<ContractDraft> result = new ArrayList<ContractDraft>();
        List<ContractDraftFilesModel> latestFiles = JsonUtils.parseArray(draftFiles.getFileGroupsJson(),ContractDraftFilesModel.class);
        
        for (int i = 0; i < batchData.size(); i++) {
            ContractBatchData current = batchData.get(i);
            if (StringUtils.isEmpty(current.getAmount())) {
                current.setAmount("0");
            }
            if (i == 0) {
                draft.setContractName(current.getContractName());
                draft.setAmount(current.getAmount());

                draft.setTaxAmount(new BigDecimal(TaxUtil.getTaxAmount(draft.getTax(), current.getAmount())));
                draft.setExcludeTaxAmount(
                    new BigDecimal(TaxUtil.getExcludeTaxAmount(draft.getTax(), current.getAmount())));
                form.setContractName(current.getContractName());
                form.setAmount(current.getAmount());
                form.setTaxAmount(null);
                form.setExcludeTaxAmount(null);
                
                int currentIndex = i+1;
                List<ContractDraftFilesModel> currentFiles= new ArrayList<ContractDraftFilesModel>();
                for(ContractDraftFilesModel model:latestFiles) {
                    if (model.getIndex() == currentIndex){
                        currentFiles.add(model);
                    }
                }
                draftFiles.setFileGroupsJson(JsonUtils.toJsonString(currentFiles));
                this.baseMapper.updateById(draft);
                this.contractAuditFormMapper.updateById(form);
                contractDraftFilesServiceImpl.updateByBo(BeanUtil.toBean(draftFiles, ContractDraftFilesBo.class));
                result.add(draft);
            } else {

                ContractDraft newD = BeanUtil.toBean(draft, ContractDraft.class);
                ContractAuditForm newF = BeanUtil.toBean(form, ContractAuditForm.class);

                // 修改数据
                newD.setContractName(current.getContractName());
                newD.setAmount(current.getAmount());
                newD.setTaxAmount(new BigDecimal(TaxUtil.getTaxAmount(draft.getTax(), current.getAmount())));
                newD.setExcludeTaxAmount(
                    new BigDecimal(TaxUtil.getExcludeTaxAmount(draft.getTax(), current.getAmount())));

                if (current.getRelatedContractName().equals("合同1")) {
                    // 关联第一份合同
                    newD.setRelatedType(current.getRelatedType());
                    newD.setRelatedContractCode(draft.getContractCode());
                    newD.setRelatedContractId(draft.getId());
                    newD.setRelatedContractName(draft.getContractName());
                    newD.setRelatedTime(new Date());
                    newF.setRelatedType(current.getRelatedType());
                    newF.setRelatedContractCode(draft.getContractCode());
                    newF.setRelatedContractId(draft.getId());
                    newF.setRelatedContractName(draft.getContractName());
                    newF.setRelatedTime(new Date());
                }
                newF.setContractName(current.getContractName());
                newF.setAmount(current.getAmount());
                newF.setTaxAmount(new BigDecimal(TaxUtil.getTaxAmount(draft.getTax(), current.getAmount())));
                newF.setExcludeTaxAmount(
                    new BigDecimal(TaxUtil.getExcludeTaxAmount(draft.getTax(), current.getAmount())));


                newD.setId("");
                newD.setFileGroupsVersion("1");
                newD.setFileGroupsVersionName("V1.0");
                newF.setId(null);

                Map<String, String> params = new HashMap<String, String>();
                params.put("subjectCode", subject.getSigningSubjectCode());
                params.put("contractTypeCode", formVo.getCode());
                SysDept parentDept = sysDeptService.selectParentDeptByType(dept.getDeptId(), "dept");
                params.put("deptCode", parentDept.getDeptCode());
                // 生成新的合同编号
                String contractCode = "";
                // 根绝合同类型决定怎么生成编号，分为主合同编号、子合同编号、关联合同编号
                if (StringUtils.isEmpty(newD.getRelatedType()) || newD.getRelatedType().equals("main")) {
                    // 主合同
                    contractCode = confBillRuleService.getBillNumber(CODE, params, false);
                } else if (newD.getRelatedType().equals("sub")) {
                    // 子合同
                    // 没有关联合同报错
                    if (StringUtils.isEmpty(newD.getRelatedContractId())) {
                        throw new ServiceException("关联合同不能为空");
                    }
                    params.put("relatedCode", newD.getRelatedContractCode());
                    contractCode = confBillRuleService.getBillNumber(CODE_SUB, params, false);
                } else if (newD.getRelatedType().equals("sp")) {
                    // 补充协议
                    // 没有关联合同报错
                    if (StringUtils.isEmpty(newD.getRelatedContractId())) {
                        throw new ServiceException("关联合同不能为空");
                    }
                    params.put("relatedCode", newD.getRelatedContractCode());
                    contractCode = confBillRuleService.getBillNumber(CODE_SP, params, false);
                } else {
                    // 其他暂不支持当主合同处理
                    contractCode = confBillRuleService.getBillNumber(CODE, params, false);
                }
                newD.setContractCode(contractCode);
                newF.setContractCode(contractCode);

                this.contractDrafterMapper.insert(newD);
                this.contractAuditFormMapper.insert(newF);
                newD.setAuditId(newF.getId());
                newF.setContractId(Long.valueOf(newD.getId()));
                this.contractDrafterMapper.updateById(newD);
                this.contractAuditFormMapper.updateById(newF);

                ContractDraftFilesBo contractDraftFilesBo = new ContractDraftFilesBo();
                contractDraftFilesBo.setContractDraftId(newD.getId());

                int fileNum = 0;
                int currentIndex = i+1;
                List<ContractDraftFilesModel> currentFiles= new ArrayList<ContractDraftFilesModel>();
                for(ContractDraftFilesModel model:latestFiles) {
                    if (model.getIndex() == currentIndex){
                        if(fileNum == 0) {
                            contractDraftFilesBo.setMainFileId(model.getUid());
                            contractDraftFilesBo.setMainFileName(model.getName());
                            model.setType("0");
                           
                        }
                        currentFiles.add(model);
                        fileNum = fileNum+1;
                    }
                }
                contractDraftFilesBo.setFileGroupsJson(JsonUtils.toJsonString(currentFiles));
                contractDraftFilesBo.setFileType(ContractDraftFilesBo.FILE_TYPE_CONTRACT);
                contractDraftFilesServiceImpl.insertByBo(contractDraftFilesBo);
                result.add(newD);
            }
        }
        return result;
    }
}
