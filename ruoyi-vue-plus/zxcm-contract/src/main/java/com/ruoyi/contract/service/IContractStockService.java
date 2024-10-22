package com.ruoyi.contract.service;

import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 存量合同Service接口
 */
public interface IContractStockService {

    /**
     * 查询存量合同列表
     */
    TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 查询存量合同列表
     */
    List<ContractDraftVo> queryList(ContractDraftBo bo);

}
