package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractReviewBo;
import com.ruoyi.contract.domain.vo.ContractReviewVo;

/**
 * 合同复核Service接口
 *
 * @author xiaolei
 * @date 2022-10-05
 */
public interface IContractReviewService {

    /**
     * 查询合同复核
     */
    ContractReviewVo queryById(String id);

    /**
     * 查询合同复核列表
     */
    TableDataInfo<ContractReviewVo> queryPageList(ContractReviewBo bo, PageQuery pageQuery);

    /**
     * 查询合同复核列表
     */
    List<ContractReviewVo> queryList(ContractReviewBo bo);

    /**
     * 修改合同复核
     */
    Boolean insertByBo(ContractReviewBo bo);

    /**
     * 修改合同复核
     */
    Boolean updateByBo(ContractReviewBo bo);

    /**
     * 校验并批量删除合同复核信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 复核通过
     * 
     * @param bo
     * @return
     */
    boolean reviewPass(ContractReviewBo bo);

    /**
     * 复核不通过
     * 
     * @param bo
     * @return
     */
    boolean reviewRefuse(ContractReviewBo bo);

    /**
     * 变更负责人
     * 
     * @param bo
     * @return
     */
    boolean contractCharge(ContractReviewBo bo);

    /**
     * 查询待复核的数量
     */
    Long getToReviewCount();
}
