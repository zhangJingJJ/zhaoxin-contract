package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractCertificateNotesBo;
import com.ruoyi.contract.domain.vo.ContractCertificateNotesVo;

/**
 * 资质申请记录Service接口
 *
 * @author xiaolei
 * @date 2023-07-26
 */
public interface IContractCertificateNotesService {

    /**
     * 查询资质申请记录
     */
    ContractCertificateNotesVo queryById(String ID);

    /**
     * 查询资质申请记录列表
     */
    TableDataInfo<ContractCertificateNotesVo> queryPageList(ContractCertificateNotesBo bo, PageQuery pageQuery);

    /**
     * 查询资质申请记录列表
     */
    List<ContractCertificateNotesVo> queryList(ContractCertificateNotesBo bo);

    /**
     * 修改资质申请记录
     */
    Boolean insertByBo(ContractCertificateNotesBo bo);

    /**
     * 修改资质申请记录
     */
    Boolean updateByBo(ContractCertificateNotesBo bo);

    /**
     * 校验并批量删除资质申请记录信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
