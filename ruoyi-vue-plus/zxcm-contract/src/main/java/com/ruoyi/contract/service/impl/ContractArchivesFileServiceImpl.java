package com.ruoyi.contract.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfArchives;
import com.ruoyi.conf.mapper.ConfArchivesMapper;
import com.ruoyi.contract.domain.ContractArchivesFile;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractDraftFiles;
import com.ruoyi.contract.domain.ContractFulfilTaskMessage;
import com.ruoyi.contract.domain.bo.ContractArchivesFileBo;
import com.ruoyi.contract.domain.bo.ContractBatchArchiveBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractArchivesFileVo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskMessageVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractArchivesFileMapper;
import com.ruoyi.contract.mapper.ContractAuditFormMapper;
import com.ruoyi.contract.mapper.ContractDraftFilesMapper;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMessageMapper;
import com.ruoyi.contract.service.IContractArchivesFileService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同归档文档Service业务层处理
 *
 * @author xiaolei
 * @date 2022-08-26
 */
@RequiredArgsConstructor
@Service
public class ContractArchivesFileServiceImpl implements IContractArchivesFileService {

    private final ContractArchivesFileMapper baseMapper;
    @Autowired
    private final ContractDraftMapper contractDraftMapper;
    @Autowired
    private final ContractDraftFilesMapper contractDraftFilesMapper;
    @Autowired
    private final ContractFulfilTaskMessageMapper contractFulfilTaskMessageMapper;
    @Autowired
    private IContractDraftFilesService iContractDraftFilesService;
    private final ContractAuditFormMapper contractAuditFormMapper;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private ConfArchivesMapper confArchiveMapper;
    @Autowired
    private ISysConfigService sysConfigService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    /**
     * 查询合同归档文档
     */
    @Override
    public ContractArchivesFileVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同归档文档列表
     */
    @Override
    public List<ContractArchivesFileVo> queryList(ContractArchivesFileBo bo) {
        LambdaQueryWrapper<ContractArchivesFile> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractArchivesFile> buildQueryWrapper(ContractArchivesFileBo bo) {

        LambdaQueryWrapper<ContractArchivesFile> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractArchivesFile::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(StringUtils.isNotBlank(bo.getContractFileType()), ContractArchivesFile::getContractFileType,
            bo.getContractFileType());
        lqw.eq(StringUtils.isNotBlank(bo.getContractArchiveType()), ContractArchivesFile::getContractArchiveType,
            bo.getContractArchiveType());
        lqw.eq(bo.getFileId() != null, ContractArchivesFile::getFileId, bo.getFileId());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ContractArchivesFile::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractArchivesFile::getTenantId, bo.getTenantId());
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), ContractArchivesFile::getFileName, bo.getFileName());
        lqw.eq(bo.getUploadUserId() != null, ContractArchivesFile::getUploadUserId, bo.getUploadUserId());
        lqw.like(StringUtils.isNotBlank(bo.getUploadUserName()), ContractArchivesFile::getUploadUserName,
            bo.getUploadUserName());
        lqw.eq(bo.getArchiveTime() != null, ContractArchivesFile::getArchiveTime, bo.getArchiveTime());
        lqw.eq(bo.getArchiveUserId() != null, ContractArchivesFile::getArchiveUserId, bo.getArchiveUserId());
        return lqw;
    }

    /**
     * 新增合同归档文档
     */
    @Override
    public Boolean insertByBo(ContractArchivesFileBo bo) {
        ContractArchivesFile add = BeanUtil.toBean(bo, ContractArchivesFile.class);
        add.setUploadUserId(LoginHelper.getUserId());
        add.setUploadUserName(LoginHelper.getLoginUser().getNickName());
        add.setStatus("1");
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同归档文档
     */
    @Override
    public Boolean updateByBo(ContractArchivesFileBo bo) {
        ContractArchivesFile update = BeanUtil.toBean(bo, ContractArchivesFile.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractArchivesFile entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同归档文档
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Map<String, Integer> getArchiveStatusByIds(List<String> ids) {
        Map<String, Integer> result = new HashMap<>();
        LambdaQueryWrapper<ContractArchivesFile> lqw = Wrappers.lambdaQuery();
        lqw.in(ContractArchivesFile::getContractDraftId, ids);
        List<ContractArchivesFileVo> list = baseMapper.selectVoList(lqw, ContractArchivesFileVo.class);

        List<String> existFileIds = new ArrayList<>();
        for (String id : ids) {
            Integer mainFileNum = 0;
            for (ContractArchivesFileVo vo : list) {
                if (StringUtils.equals(vo.getContractDraftId(), id)) {
                    if (StringUtils.equals(vo.getContractFileType(), "1")
                        && StringUtils.equals(vo.getContractArchiveType(), "1")) {
                        mainFileNum++;
                    }
                }
                existFileIds.add(vo.getFileId().toString());
            }
            result.put(id + "_main", mainFileNum > 0 ? 1 : 0);
        }
        // 查询双章文件
        QueryWrapper<ContractDraftFiles> filesLqw = Wrappers.query();
        filesLqw.in("DRAFT.ID", ids);
        filesLqw.eq("f.FILE_TYPE", ContractDraftFilesBo.FILE_TYPE_SEAL);
        List<ContractDraftFilesVo> filesList = contractDraftFilesMapper.listFiles(filesLqw);

        // 查询审批单文件
        QueryWrapper<ContractDraftFiles> auditLqw = Wrappers.query();
        auditLqw.in("DRAFT.ID", ids);
        List<ContractAuditForm> auditFilesList = contractAuditFormMapper.listAuditFiles(auditLqw);

        // 查询履约
        QueryWrapper<ContractFulfilTaskMessage> messageLwq = Wrappers.query();
        messageLwq.in("task.CONTRACT_ID", ids);
        messageLwq.eq("message.TYPE", 2);
        List<ContractFulfilTaskMessageVo> messageVos = contractFulfilTaskMessageMapper.listByContract(messageLwq);

        for (String id : ids) {
            List<String> fileIds = new ArrayList<>();// 其他文件的所有目录
            for (ContractDraftFilesVo vo : filesList) {
                if (StringUtils.equals(vo.getContractDraftId(), id)) {
                    JSONArray array = JSONUtil.parseArray(vo.getFileGroupsJson());
                    for (int i = 0; i < array.size(); i++) {
                        JSONObject jo = (JSONObject)array.get(i);
                        String uid = jo.getStr("uid");
                        fileIds.add(uid);
                    }
                }
            }
            for (ContractAuditForm form : auditFilesList) {
                if (StringUtils.equals("" + form.getContractId(), id)) {
                    JSONArray array = JSONUtil.parseArray(form.getUploadFile());
                    for (int i = 0; i < array.size(); i++) {
                        JSONObject jo = (JSONObject)array.get(i);
                        String uid = jo.getStr("uid");
                        fileIds.add(uid);
                    }
                }
            }
            for (ContractFulfilTaskMessageVo vo : messageVos) {
                if (StringUtils.equals(vo.getContractId(), id)) {
                    fileIds.add(vo.getFileId().toString());
                }
            }
            fileIds.removeAll(existFileIds);// 如果存在没 进archivesFile目录
            if (fileIds.size() > 0) {
                result.put(id + "_noArchive", 1);
            } else {
                Integer noArchiveNum = 0;
                for (ContractArchivesFileVo vo : list) {
                    if (StringUtils.equals(vo.getContractDraftId(), id)) {
                        if (!StringUtils.equals(vo.getStatus(), "2")) {
                            noArchiveNum++;
                        }
                    }
                }
                result.put(id + "_noArchive", noArchiveNum > 0 ? 1 : 0);
            }
        }
        // 查询合同文件
        return result;
    }

    @Override
    public Boolean updateArchive(ContractDraftBo bo) {
        ContractDraft draft = this.contractDraftMapper.selectById(bo.getId());
        draft.setId(bo.getId());
        draft.setContractArchivesId(bo.getArchivesId());
        draft.setContractArchivesTime(new Date());
        draft.setContractArchivesUserId(LoginHelper.getUserId());

        // 合同归档
        ContractEvent event = new ContractEvent(this, draft.getId(), ContractEventEnum.archive);
        applicationEventPublisher.publishEvent(event);

        return contractDraftMapper.updateById(draft) > 0 ? true : false;
    }

    @Override
    public List<ContractArchivesFileVo> listArchiveInfos(String contractDraftId, String fileType) {
        if (StringUtils.equals(fileType, "1")) {
            LambdaQueryWrapper<ContractArchivesFile> lqw = Wrappers.lambdaQuery();
            lqw.eq(StringUtils.isNotBlank(contractDraftId), ContractArchivesFile::getContractDraftId, contractDraftId);
            lqw.eq(true, ContractArchivesFile::getContractFileType, "1");// 合同
            List<ContractArchivesFileVo> list = baseMapper.selectVoList(lqw);

            // 获取合同双章附件
            ContractDraftVo draftVo = contractDraftMapper.selectVoById(contractDraftId);
            ContractDraftFilesVo draftFilesVo = iContractDraftFilesService.queryById("" + draftVo.getSealFilesId());
            // 获取审批单的文件
            ContractAuditForm form = contractAuditFormMapper.selectById(draftVo.getAuditId());

            if (draftFilesVo != null) {
                JSONArray array = JSONUtil.parseArray(draftFilesVo.getFileGroupsJson());
                JSONArray auditArray = JSONUtil.parseArray(form.getUploadFile());

                for (int i = 0; i < array.size(); i++) {
                    JSONObject jo = (JSONObject)array.get(i);
                    String uid = jo.getStr("uid");
                    String name = jo.getStr("name");
                    String type = jo.getStr("type");
                    if (!isArchiveFileContain(list, uid)) {
                        ContractArchivesFileVo fileVo = new ContractArchivesFileVo();
                        fileVo.setContractFileType("1");
                        fileVo.setContractArchiveType(StringUtils.equals(type, "0") ? "1" : "2");
                        fileVo.setContractDraftId(contractDraftId);
                        fileVo.setFileId(Long.valueOf(uid));
                        fileVo.setFileName(name);
                        fileVo.setUploadUserName(sysUserService.getNameByLoginName(draftFilesVo.getCreateBy()));
                        fileVo.setStatus("1");
                        fileVo.setOtherId(draftFilesVo.getId());
                        list.add(fileVo);
                    }
                }

                for (int i = 0; i < auditArray.size(); i++) {
                    JSONObject jo = (JSONObject)auditArray.get(i);
                    String uid = jo.getStr("uid");
                    String name = jo.getStr("name");
                    String type = "1";
                    if (!isArchiveFileContain(list, uid)) {
                        ContractArchivesFileVo fileVo = new ContractArchivesFileVo();
                        fileVo.setContractFileType("1");
                        fileVo.setContractArchiveType(StringUtils.equals(type, "0") ? "1" : "2");
                        fileVo.setContractDraftId(contractDraftId);
                        fileVo.setFileId(Long.valueOf(uid));
                        fileVo.setFileName(name);
                        fileVo.setUploadUserName(sysUserService.getNameByLoginName(draftFilesVo.getCreateBy()));
                        fileVo.setStatus("1");
                        fileVo.setOtherId(draftFilesVo.getId());
                        list.add(fileVo);
                    }
                }
            }
            return list;
        } else {
            LambdaQueryWrapper<ContractArchivesFile> lqw = Wrappers.lambdaQuery();
            lqw.eq(StringUtils.isNotBlank(contractDraftId), ContractArchivesFile::getContractDraftId, contractDraftId);
            lqw.eq(true, ContractArchivesFile::getContractFileType, "2");//
            List<ContractArchivesFileVo> list = baseMapper.selectVoList(lqw);

            QueryWrapper<ContractFulfilTaskMessage> messageLwq = Wrappers.query();
            messageLwq.eq("task.CONTRACT_ID", contractDraftId);
            messageLwq.eq("message.TYPE", 2);
            List<ContractFulfilTaskMessageVo> messageVos = contractFulfilTaskMessageMapper.listByContract(messageLwq);
            if (messageVos != null && messageVos.size() > 0) {
                for (ContractFulfilTaskMessageVo messageVo : messageVos) {
                    if (!isArchiveFileContain(list, messageVo.getFileId().toString())) {
                        ContractArchivesFileVo fileVo = new ContractArchivesFileVo();
                        fileVo.setContractFileType("2");
                        fileVo.setContractArchiveType(messageVo.getFileType());
                        fileVo.setContractDraftId(contractDraftId);
                        fileVo.setFileId(messageVo.getFileId());
                        fileVo.setFileName(messageVo.getFileName());
                        fileVo.setStatus("1");
                        fileVo.setUploadUserName(sysUserService.getNameByLoginName(messageVo.getCreateBy()));
                        fileVo.setOtherId(messageVo.getId().toString());
                        list.add(fileVo);
                    }
                }
            }
            return list;
        }
    }

    private boolean isArchiveFileContain(List<ContractArchivesFileVo> list, String fileId) {
        for (ContractArchivesFileVo vo : list) {
            if (StringUtils.equals(vo.getFileId().toString(), fileId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Boolean updateArchiveFile(ContractArchivesFileBo bo) {
        ContractArchivesFile archivesFile = BeanUtil.toBean(bo, ContractArchivesFile.class);
        archivesFile.setArchiveTime(new Date());
        archivesFile.setArchiveUserId(LoginHelper.getUserId());
        archivesFile.setStatus("2");
        if (bo.getId() == null) {
            return baseMapper.insert(archivesFile) > 0;
        } else {
            return baseMapper.updateById(archivesFile) > 0;
        }
    }

    @Override
    public TableDataInfo<ContractDraftVo> pageContractJoinArchives(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.like(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getArchivesName()), "a.archives_name", bo.getArchivesName());
        lqw.like(StringUtils.isNotBlank(bo.getArchivesId()), "a.CONTRACT_ARCHIVES_ID", bo.getArchivesId());
        lqw.in("a.contract_status", Arrays.asList("6", "7", "8"));
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");
        Page<ContractDraftVo> result = contractDraftMapper.pageContractJoinArchives(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    // 隐藏合同
    @Override
    public void hideContract() {
        String archives = sysConfigService.selectConfigByKey("archive.important");
        if (StringUtils.isEmpty(archives)) {
            throw new ServiceException("请先设置隐私档案库");
        }
        String[] archiveCodes = archives.split(",");
        LambdaQueryWrapper<ConfArchives> query = new LambdaQueryWrapper<ConfArchives>();
        query.in(ConfArchives::getArchivesCode, archiveCodes);

        List<ConfArchives> confArchives = confArchiveMapper.selectList(query);
        List<String> archiveIds = confArchives.stream().map(ConfArchives::getId).collect(Collectors.toList());
        List<String> contractIds = this.confArchiveMapper.selectContractByArchive(archiveIds);

        StringBuffer idsStr = new StringBuffer();
        for (int i = 0; i < contractIds.size(); i++) {
            if (i > 0) {
                idsStr.append(",");
            }
            idsStr.append("'").append(contractIds.get(i)).append("'");
        }

        // 隐藏合同
        String sql1 = "update contract_draft set del_flag='2' where id in (" + idsStr + ")";

        // 隐藏用印记录
        String sql2 = "update contract_seal set del_flag='2' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        String sql3 = "update CONTRACT_SEAL_NOTES set del_flag='2' where CONTRACT_DRAFT_ID in (" + idsStr + ")";

        // 隐藏资质记录
        String sql4 = "update contract_certificate set del_flag='2' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        String sql5 = "update contract_certificate_notes set del_flag='2' where CONTRACT_DRAFT_ID in (" + idsStr + ")";

        // 隐藏复核记录
        String sql6 = "update contract_review set del_flag='2' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        this.confArchiveMapper.runSql(sql1);
        this.confArchiveMapper.runSql(sql2);
        this.confArchiveMapper.runSql(sql3);
        this.confArchiveMapper.runSql(sql4);
        this.confArchiveMapper.runSql(sql5);
        this.confArchiveMapper.runSql(sql6);

    }

    // 显示合同
    @Override
    public void showContract() {
        // 还原删除的数据
        String archives = sysConfigService.selectConfigByKey("archive.important");
        if (StringUtils.isEmpty(archives)) {
            throw new ServiceException("请先设置隐私档案库");
        }
        String[] archiveCodes = archives.split(",");
        LambdaQueryWrapper<ConfArchives> query = new LambdaQueryWrapper<ConfArchives>();
        query.in(ConfArchives::getArchivesCode, archiveCodes);

        List<ConfArchives> confArchives = confArchiveMapper.selectList(query);
        List<String> archiveIds = confArchives.stream().map(ConfArchives::getId).collect(Collectors.toList());
        List<String> contractIds = this.confArchiveMapper.selectContractByArchive(archiveIds);

        StringBuffer idsStr = new StringBuffer();
        for (int i = 0; i < contractIds.size(); i++) {
            if (i > 0) {
                idsStr.append(",");
            }
            idsStr.append("'").append(contractIds.get(i)).append("'");
        }

        // 隐藏合同
        String sql1 = "update contract_draft set del_flag='0' where id in (" + idsStr + ")";

        // 隐藏用印记录
        String sql2 = "update contract_seal set del_flag='0' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        String sql3 = "update CONTRACT_SEAL_NOTES set del_flag='0' where CONTRACT_DRAFT_ID in (" + idsStr + ")";

        // 隐藏资质记录
        String sql4 = "update contract_certificate set del_flag='0' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        String sql5 = "update contract_certificate_notes set del_flag='0' where CONTRACT_DRAFT_ID in (" + idsStr + ")";

        // 隐藏复核记录
        String sql6 = "update contract_review set del_flag='0' where CONTRACT_DRAFT_ID in (" + idsStr + ")";
        this.confArchiveMapper.runSql(sql1);
        this.confArchiveMapper.runSql(sql2);
        this.confArchiveMapper.runSql(sql3);
        this.confArchiveMapper.runSql(sql4);
        this.confArchiveMapper.runSql(sql5);
        this.confArchiveMapper.runSql(sql6);
    }

    @EventListener
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_ARCHIVE)) {
            // 删除档案库
            LambdaQueryWrapper<ContractDraft> lqw = Wrappers.lambdaQuery();
            lqw.eq(ContractDraft::getContractArchivesId, event.getId());
            lqw.eq(ContractDraft::getDelFlag, "0");
            long count = this.contractDraftMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该档案库已经在使用中。");
            }
        }
    }

    @Override
    public Object batchArchiveStep1(ContractBatchArchiveBo bo) {
        boolean hasType = true;

        if (bo.getContractTypeArray() == null || bo.getContractTypeArray().size() == 0) {
            hasType = false;
        }
        if (!hasType && StringUtils.isEmpty(bo.getDrafterDepartId())) {
            throw new ServiceException("合同归属部门、合同类型至少需要选择一项");
        }

        LambdaQueryWrapper<ContractDraft> lqw = new LambdaQueryWrapper<ContractDraft>();
        if (bo.getContractTypeArray() != null) {
            List<String> searchArray = new ArrayList<String>();
            for (String s : bo.getContractTypeArray()) {
                List<String> sList = JsonUtils.parseArray("[" + s + "]", String.class);
                searchArray.add(JsonUtils.toJsonString(sList));
            }
            lqw.in(ContractDraft::getContractType, searchArray);
        }
        if (bo.getEffectiveTimeRange() != null && bo.getEffectiveTimeRange().size() == 2) {
            lqw.between(ContractDraft::getEffectiveTime, new Date(bo.getEffectiveTimeRange().get(0)),
                new Date(bo.getEffectiveTimeRange().get(1)));
        }
        lqw.eq(StringUtils.isNotEmpty(bo.getDrafterDepartId()), ContractDraft::getDrafterDepartId,
            bo.getDrafterDepartId());
        lqw.eq(ContractDraft::getDelFlag, "0");
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());

        lqw.in(ContractDraft::getContractStatus, status);
        lqw.isNull(ContractDraft::getContractArchivesId);
        List<ContractDraft> totalContract = this.contractDraftMapper.selectList(lqw);
        if (totalContract.size() == 0) {
            throw new ServiceException("没有匹配的合同需要归档,请检查筛选条件");
        }
        return totalContract;
    }

    /**
     * 合同批量归档操作，实现合同和合同的
     */
    @Override
    public Object batchArchiveStep2(ContractBatchArchiveBo bo) {
        if (StringUtils.isEmpty(bo.getArchiveId())) {
            throw new ServiceException("档案分类不能为空");
        }
        if (bo.getArchiveContractIds() == null || bo.getArchiveContractIds().size() == 0) {
            throw new ServiceException("请选择要归档的合同");
        }

        LambdaUpdateWrapper<ContractDraft> lqw = new LambdaUpdateWrapper<ContractDraft>();
        LambdaQueryWrapper<ContractDraft> query = new LambdaQueryWrapper<ContractDraft>();

        lqw.eq(ContractDraft::getDelFlag, "0");
        query.eq(ContractDraft::getDelFlag, "0");
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());

        lqw.in(ContractDraft::getContractStatus, status);
        query.in(ContractDraft::getContractStatus, status);

        lqw.in(ContractDraft::getId, bo.getArchiveContractIds());
        query.in(ContractDraft::getId, bo.getArchiveContractIds());

        lqw.isNull(ContractDraft::getContractArchivesId);
        query.isNull(ContractDraft::getContractArchivesId);
        lqw.set(ContractDraft::getContractArchivesId, bo.getArchiveId());
        lqw.set(ContractDraft::getContractArchivesTime, new Date());
        lqw.set(ContractDraft::getContractArchivesUserId, LoginHelper.getLoginUser().getUserId());
        List<ContractDraft> drafts = this.contractDraftMapper.selectList(query);
        this.contractDraftMapper.update(null, lqw);

        // 查询合同的附件，批量实现附件归档
        List<Long> sealFilesIds = drafts.stream() // 将List转换为Stream
            .map(ContractDraft::getSealFilesId) // 提取每个ContractDraft对象的sealFilesId
            .collect(Collectors.toList()); // 将结果收集到新的List中

        List<ContractDraftFiles> draftFilesVos = contractDraftFilesMapper.selectBatchIds(sealFilesIds);
        List<ContractArchivesFile> list = new ArrayList<ContractArchivesFile>();
        for (ContractDraftFiles draftFilesVo : draftFilesVos) {
            JSONArray array = JSONUtil.parseArray(draftFilesVo.getFileGroupsJson());

            for (int i = 0; i < array.size(); i++) {
                JSONObject jo = (JSONObject)array.get(i);
                String uid = jo.getStr("uid");
                String name = jo.getStr("name");
                String type = jo.getStr("type");
                ContractArchivesFile fileVo = new ContractArchivesFile();
                fileVo.setContractFileType("1");
                fileVo.setContractArchiveType(StringUtils.equals(type, "0") ? "1" : "2");
                fileVo.setContractDraftId(draftFilesVo.getContractDraftId());
                fileVo.setFileId(Long.valueOf(uid));
                fileVo.setFileName(name);
                fileVo.setUploadUserName(sysUserService.getNameByLoginName(draftFilesVo.getCreateBy()));
                fileVo.setStatus("1");
                fileVo.setOtherId(draftFilesVo.getId());
                fileVo.setArchiveTime(new Date());
                fileVo.setArchiveUserId(LoginHelper.getUserId());
                fileVo.setStatus("2");
                list.add(fileVo);
            }
        }
        baseMapper.insertBatch(list);
        return null;
    }
}
