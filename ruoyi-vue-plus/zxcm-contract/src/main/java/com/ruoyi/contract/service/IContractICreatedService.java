package com.ruoyi.contract.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 我创建的合同Service接口
 *
 * @author 风轻云淡
 * @date 2022-10-11
 */
public interface IContractICreatedService {

    /**
     * 查询我创建的合同列表
     */
    TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery);

}
