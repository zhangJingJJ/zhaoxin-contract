package com.ruoyi.contract.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.bo.ContractSaelNotesBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;
import com.ruoyi.contract.domain.vo.ContractSaelNotesVo;

/**
 * 我创建的合同Service接口
 *
 * @author 风轻云淡
 * @date 2022-10-11
 */
public interface IContractIParticipateInService {

    /**
     * 查询我创建的合同列表
     */
    TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 查询我用印的列表
     */
    TableDataInfo<ContractSaelNotesVo> queryPageSealList(ContractSaelNotesBo bo, PageQuery pageQuery);

    /**
     * 查询我复核的列表
     */
    TableDataInfo<ContractReviewVo> queryPageReviewList(ContractReviewBo bo, PageQuery pageQuery);

}
