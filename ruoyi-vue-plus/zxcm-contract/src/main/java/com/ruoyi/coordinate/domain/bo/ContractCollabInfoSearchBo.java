package com.ruoyi.coordinate.domain.bo;

import lombok.Data;

@Data
public class ContractCollabInfoSearchBo {

    private String contractId;

    private String fileId;

    private String status;
    /**
     * 1 我的 2 我审查的
     */
    private String userType;
}
