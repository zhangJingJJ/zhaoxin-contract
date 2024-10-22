package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractArchivesFileBo;
import com.ruoyi.contract.domain.bo.ContractBatchArchiveBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractArchivesFileVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 合同归档文档Service接口
 *
 * @author xiaolei
 * @date 2022-08-26
 */
public interface IContractArchivesFileService {

    /**
     * 查询合同归档文档
     */
    ContractArchivesFileVo queryById(Long id);

    /**
     * 查询合同归档文档列表
     */
    List<ContractArchivesFileVo> queryList(ContractArchivesFileBo bo);

    /**
     * 修改合同归档文档
     */
    Boolean insertByBo(ContractArchivesFileBo bo);

    /**
     * 修改合同归档文档
     */
    Boolean updateByBo(ContractArchivesFileBo bo);

    /**
     * 校验并批量删除合同归档文档信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 根据ID列表 获取对应的档案文件状态
     * 
     * @param ids
     * @return
     */
    Map<String, Integer> getArchiveStatusByIds(List<String> ids);

    /**
     * 归档
     */
    Boolean updateArchive(ContractDraftBo bo);

    /**
     * 获取归档文件列表
     * 
     * @return
     */
    List<ContractArchivesFileVo> listArchiveInfos(String contractDraftId, String fileType);

    /**
     * 归档
     * 
     * @param bo
     * @return
     */
    Boolean updateArchiveFile(ContractArchivesFileBo bo);

    /**
     * 合同归档列表
     * 
     * @param pageQuery
     * @return
     */
    TableDataInfo<ContractDraftVo> pageContractJoinArchives(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 隐藏合同
     */
    void hideContract();

    /**
     * 显示合同
     */
    void showContract();

    /**
     * 批量归档第一步
     * @param bo
     * @return
     */
    Object batchArchiveStep1(ContractBatchArchiveBo bo);

    Object batchArchiveStep2(ContractBatchArchiveBo bo);

}
