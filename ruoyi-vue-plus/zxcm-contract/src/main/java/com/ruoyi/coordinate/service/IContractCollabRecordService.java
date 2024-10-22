package com.ruoyi.coordinate.service;

import java.util.List;

import com.ruoyi.coordinate.domain.vo.ContractCollabRecordVo;

public interface IContractCollabRecordService {

    /**
     * 通过合同id查询协同记录
     * @param contractId
     * @return
     */
    List<ContractCollabRecordVo> listByBo(String contractId);
}
