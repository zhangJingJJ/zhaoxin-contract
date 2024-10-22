package com.ruoyi.coordinate.domain.bo;

import lombok.Data;

@Data
public class ContractCollabQuitBo {
    /**
     * 对应的合同ID
     */
    private String contractId;
    /**
     * 退出协同描述
     */
    private String quitRemark;
}
