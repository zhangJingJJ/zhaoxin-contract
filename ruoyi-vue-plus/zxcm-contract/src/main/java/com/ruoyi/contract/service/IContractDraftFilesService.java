package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.model.ContractDraftFilesModel;

/**
 * 合同文件Service接口
 *
 * @author xiaolei
 * @date 2022-08-17
 */
public interface IContractDraftFilesService {

    /**
     * 查询合同文件
     */
    ContractDraftFilesVo queryById(String id);

    /**
     * 查询合同文件列表
     */
    TableDataInfo<ContractDraftFilesVo> queryPageList(ContractDraftFilesBo bo, PageQuery pageQuery);

    /**
     * 查询合同文件列表
     */
    List<ContractDraftFilesVo> queryList(ContractDraftFilesBo bo);

    /**
     * 修改合同文件
     */
    Boolean insertByBo(ContractDraftFilesBo bo);

    /**
     * 修改合同文件
     */
    Boolean updateByBo(ContractDraftFilesBo bo);

    /**
     * 校验并批量删除合同文件信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 通过合同id查询文件
     * @param contractDraftId 合同id
     * @param fileGroupsVersionName 文件组id
     * @return 文件信息
     */
    ContractDraftFilesVo queryDraftFileByContractId(String contractDraftId, String fileGroupsVersionName);

    /**
     * 将一组文件合并到另一组中
     * 
     * @param toFilesId
     * @param fromFileId
     */
    void mergeFiles(String toFilesId, String fromFileId);

    /**
     * 将一组文件合并到另一组中
     * 
     * @param toFilesId
     * @param fromFileId
     */
    void mergeFiles(String toFilesId, List<ContractDraftFilesModel> fromFiles);

    /**
     * 查询历史文件
     * @param bo
     * @return
     */
    List<ContractDraftFilesVo> queryHisFile(ContractDraftFilesBo bo);

    /**
     * 根据草拟合同id和合同版本查询合同文件
     */
    ContractDraftFilesVo queryDraftFileByContractIdInAllTenant(String contractDraftId, String fileGroupsVersionName);
}
