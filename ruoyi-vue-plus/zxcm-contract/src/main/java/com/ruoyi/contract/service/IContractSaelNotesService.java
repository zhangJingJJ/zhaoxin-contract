package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;

/**
 * 合同用印记录Service接口
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
public interface IContractSaelNotesService {

    /**
     * 查询合同用印记录
     */
    ContractSaelNotesVo queryById(String id);

    /**
     * 查询合同用印记录列表
     */
    TableDataInfo<ContractSaelNotesVo> queryPageList(ContractSaelNotesBo bo, PageQuery pageQuery);

    /**
     * 查询合同用印记录列表
     */
    List<ContractSaelNotesVo> queryList(ContractSaelNotesBo bo);

    /**
     * 修改合同用印记录
     */
    Boolean insertByBo(ContractSaelNotesBo bo);

    /**
     * 修改合同用印记录
     */
    Boolean updateByBo(ContractSaelNotesBo bo);

    /**
     * 校验并批量删除合同用印记录信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
