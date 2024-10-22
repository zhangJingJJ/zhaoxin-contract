package com.ruoyi.contract.service;

import com.ruoyi.contract.domain.ContractQualificationApplyNotes;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 资质申请记录Service接口
 *
 * @author ruoyi
 * @date 2024-06-18
 */
public interface IContractQualificationApplyNotesService {

    /**
     * 查询资质申请记录
     */
    ContractQualificationApplyNotesVo queryById(String id);

    /**
     * 查询资质申请记录列表
     */
    TableDataInfo<ContractQualificationApplyNotesVo> queryPageList(ContractQualificationApplyNotesBo bo, PageQuery pageQuery);

    /**
     * 查询资质申请记录列表
     */
    List<ContractQualificationApplyNotesVo> queryList(ContractQualificationApplyNotesBo bo);

    /**
     * 修改资质申请记录
     */
    Boolean insertByBo(ContractQualificationApplyNotesBo bo);

    /**
     * 修改资质申请记录
     */
    Boolean updateByBo(ContractQualificationApplyNotesBo bo);

    /**
     * 校验并批量删除资质申请记录信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
