package com.ruoyi.coordinate.service;

import java.util.List;

import com.ruoyi.coordinate.domain.bo.ContractCollabCheckInfoBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabCheckInfoVo;

public interface IContractCollabCheckInfoService {

    /**
     * 插入审查意见
     */
    boolean insertByBo(ContractCollabCheckInfoBo bo);

    /**
     * 查询审核意见
     */
    List<ContractCollabCheckInfoVo> listByBo(String infoId);
}
