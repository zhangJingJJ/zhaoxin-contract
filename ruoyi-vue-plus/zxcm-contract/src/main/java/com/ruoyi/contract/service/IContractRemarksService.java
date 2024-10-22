package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractRemarksBo;
import com.ruoyi.contract.domain.vo.ContractRemarksVo;

/**
 * 合同备注Service接口
 *
 * @author H
 * @date 2023-07-20
 */
public interface IContractRemarksService {

    /**
     * 查询合同备注
     */
    ContractRemarksVo queryById(Long id);

    /**
     * 查询合同备注列表
     */
    TableDataInfo<ContractRemarksVo> queryPageList(ContractRemarksBo bo, PageQuery pageQuery);

    /**
     * 查询合同备注列表
     */
    List<ContractRemarksVo> queryList(ContractRemarksBo bo);

    /**
     * 修改合同备注
     */
    Boolean insertByBo(ContractRemarksBo bo);

    /**
     * 修改合同备注
     */
    Boolean updateByBo(ContractRemarksBo bo);

    /**
     * 校验并批量删除合同备注信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
