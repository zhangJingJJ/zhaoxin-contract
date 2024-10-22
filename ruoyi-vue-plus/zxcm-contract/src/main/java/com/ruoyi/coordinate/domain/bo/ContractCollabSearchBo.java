package com.ruoyi.coordinate.domain.bo;

import java.util.List;

import lombok.Data;

@Data
public class ContractCollabSearchBo {

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 协同状态
     */
    private String coordinationStatus;
    /**
     * 相对方
     */
    private String partnerNames;

    private List<Long> createTimeRange;

    /**
     * 1 我参与的，包括协同和创建 2 我协同的，不包括我创建的
     */
    private String type = "1";

    private String checkedStatus;

}
