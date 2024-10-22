package com.ruoyi.contract.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.mapper.ConfFileMapper;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.domain.ContractDraftFiles;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.mapper.ContractDraftFilesMapper;
import com.ruoyi.contract.model.ContractDraftFilesModel;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.onlyoffice.ChangeFileToPDFService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.FileUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同文件Service业务层处理
 *
 * @author xiaolei
 * @date 2022-08-17
 */
@RequiredArgsConstructor
@Service
public class ContractDraftFilesServiceImpl implements IContractDraftFilesService {

    private final ContractDraftFilesMapper baseMapper;
    private final ConfFileMapper confFileMapper;
    private final ChangeFileToPDFService changeService;

    /**
     * 查询合同文件
     */
    @Override
    public ContractDraftFilesVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 将一组文件合并到另一组中
     * 
     * @param toFilesId
     * @param fromFileId
     */
    @Transactional
    @Override
    public void mergeFiles(String toFilesId, String fromFileId) {
        ContractDraftFiles from = this.baseMapper.selectById(fromFileId);
        List<ContractDraftFilesModel> fromFiles =
            JsonUtil.getJsonToList(from.getFileGroupsJson(), ContractDraftFilesModel.class);
        this.mergeFiles(toFilesId, fromFiles);
    }

    /**
     * 将一组文件合并到另一组中
     * 
     * @param toFilesId
     * @param fromFileId
     */
    @Transactional
    @Override
    public void mergeFiles(String toFilesId, List<ContractDraftFilesModel> fromFiles) {
        ContractDraftFiles to = this.baseMapper.selectById(toFilesId);
        List<ContractDraftFilesModel> toFiles =
            JsonUtil.getJsonToList(to.getFileGroupsJson(), ContractDraftFilesModel.class);
        for (ContractDraftFilesModel model : fromFiles) {
            // 目前只有变更才会合并文件
            model.setFrom("change");
            model.setType(ContractDraftFilesModel.ATTACHMENT_FILE);
            toFiles.add(model);
        }
        to.setFileGroupsJson(JsonUtil.getObjectToString(toFiles));
        this.baseMapper.updateById(to);
    }

    /**
     * 根据草拟合同id和合同版本查询合同文件
     */
    @Override
    public ContractDraftFilesVo queryDraftFileByContractId(String contractDraftId, String fileGroupsVersionName) {
        LambdaQueryWrapper<ContractDraftFiles> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractDraftFiles::getContractDraftId, contractDraftId);
        lqw.eq(ContractDraftFiles::getFileGroupsVersionName, fileGroupsVersionName);
        lqw.eq(ContractDraftFiles::getFileType, ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        return baseMapper.selectVoOne(lqw);
    }

    /**
     * 根据草拟合同id和合同版本查询合同文件
     */
    @Override
    public ContractDraftFilesVo queryDraftFileByContractIdInAllTenant(String contractDraftId,
        String fileGroupsVersionName) {
        LambdaQueryWrapper<ContractDraftFiles> lqw = Wrappers.lambdaQuery();
        lqw.eq(ContractDraftFiles::getContractDraftId, contractDraftId);
        lqw.eq(ContractDraftFiles::getFileGroupsVersionName, fileGroupsVersionName);
        lqw.eq(ContractDraftFiles::getFileType, ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        return baseMapper.findInAllTenant(lqw);
    }

    /**
     * 查询合同文件列表
     */
    @Override
    public TableDataInfo<ContractDraftFilesVo> queryPageList(ContractDraftFilesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractDraftFiles> lqw = buildQueryWrapper(bo);
        Page<ContractDraftFilesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同文件列表
     */
    @Override
    public List<ContractDraftFilesVo> queryList(ContractDraftFilesBo bo) {
        LambdaQueryWrapper<ContractDraftFiles> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractDraftFiles> buildQueryWrapper(ContractDraftFilesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractDraftFiles> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractDraftId()), ContractDraftFiles::getContractDraftId,
            bo.getContractDraftId());
        lqw.eq(StringUtils.isNotBlank(bo.getMainFileId()), ContractDraftFiles::getMainFileId, bo.getMainFileId());
        lqw.like(StringUtils.isNotBlank(bo.getMainFileName()), ContractDraftFiles::getMainFileName,
            bo.getMainFileName());
        lqw.eq(StringUtils.isNotBlank(bo.getFileGroupsVersion()), ContractDraftFiles::getFileGroupsVersion,
            bo.getFileGroupsVersion());
        lqw.like(StringUtils.isNotBlank(bo.getFileGroupsVersionName()), ContractDraftFiles::getFileGroupsVersionName,
            bo.getFileGroupsVersionName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCollaborators()), ContractDraftFiles::getContractCollaborators,
            bo.getContractCollaborators());
        lqw.eq(StringUtils.isNotBlank(bo.getCoordinationStatus()), ContractDraftFiles::getCoordinationStatus,
            bo.getCoordinationStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractDraftFiles::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractDraftFiles::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractDraftFiles::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同文件
     */
    @Override
    public Boolean insertByBo(ContractDraftFilesBo bo) {
        ContractDraftFiles add = BeanUtil.toBean(bo, ContractDraftFiles.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同文件
     */
    @Override
    public Boolean updateByBo(ContractDraftFilesBo bo) {
        ContractDraftFiles update = BeanUtil.toBean(bo, ContractDraftFiles.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractDraftFiles entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同文件
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public List<ContractDraftFilesVo> queryHisFile(ContractDraftFilesBo bo) {
        // TODO Auto-generated method stub
        QueryWrapper<ContractDraftFiles> query = new QueryWrapper<ContractDraftFiles>();
        query.eq("f.contract_draft_id", bo.getContractDraftId());
        query.eq("f.file_type", ContractDraftFilesBo.FILE_TYPE_CONTRACT);
        query.orderByDesc("f.create_time");
        return this.baseMapper.listFilesWithUser(query);
    }
    
    //合同文档转pdf
    public List<String> changeFileToPdf(String id) {
        ContractDraftFiles files = this.baseMapper.selectById(id);
        files.getMainFileId();
        List<ContractDraftFilesModel> uploadFiles =
            JsonUtil.getJsonToList(files.getFileGroupsJson(), ContractDraftFilesModel.class);
        
        List<String> pdfFiles = new ArrayList<String>();
        //转主文件
        ConfFile file = this.confFileMapper.selectById(files.getMainFileId());
        String destFile = changeService.covertToPdf(file);
        pdfFiles.add(destFile);
        
        for(ContractDraftFilesModel m:uploadFiles) {
            ConfFile cf = this.confFileMapper.selectById(m.getUid());
            String dest = changeService.covertToPdf(file);
            pdfFiles.add(dest);
        }
        return pdfFiles;
    }
    
    private String changeDocToPdf(ConfFile file) throws IOException {
        String ext = FileUtil.getSuffix(file.getFileName());
        String compareFile = "";
        String filePath =
            RuoYiConfig.getProfile() + StringUtils.substringAfter(file.getFileName(), Constants.RESOURCE_PREFIX);
        // 判断文件夹是否存在，不存在就创建
        File desc = new File(filePath);

        if (!desc.exists()) {
            if (!desc.getParentFile().exists()) {
                desc.getParentFile().mkdirs();
            }
        }
        // 如果文档是word或者excel文档，做文档格式转换
        // 如果文档格式不支持，直接报错
        if (ext.equals("doc") || ext.equals("docx") || ext.equals("xls") || ext.equals("xlsx")) {
            compareFile = changeService.covertToPdf(file);
        } else if (!ext.equals("pdf")) {
            throw new ServiceException("该文档无法进行比对，请先转为可比对的格式");
        } else {
            compareFile = filePath;
        }
        return compareFile;
    }
    
}
