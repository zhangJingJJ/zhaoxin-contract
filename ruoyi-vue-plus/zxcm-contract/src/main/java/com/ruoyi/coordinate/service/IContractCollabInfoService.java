package com.ruoyi.coordinate.service;

import java.util.List;

import com.ruoyi.coordinate.domain.bo.ContractCollabInfoBo;
import com.ruoyi.coordinate.domain.bo.ContractCollabInfoSearchBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabInfoVo;

/**
 * 该方法是用于合同审查明细适用的，目前该功能未开放，所以不能使用。
 */
public interface IContractCollabInfoService {

    /**
     * 插入审查数据
     * @param bo
     * @return
     */
    boolean insertByBo(ContractCollabInfoBo bo);
    
    /**
     * 查询审查数据列表
     * @param bo
     * @return
     */
    List<ContractCollabInfoVo> listByBo(ContractCollabInfoSearchBo bo);

    /**
     * 完成审查
     * @param bo
     */
    void completeByBo(ContractCollabInfoBo bo);

    /**
     * 重置审查状态
     * @param bo
     */
    void resetByBo(ContractCollabInfoBo bo);

    /**
     * 通过id查询审查明细
     * @param id
     * @return
     */
    ContractCollabInfoVo get(Long id);
}
