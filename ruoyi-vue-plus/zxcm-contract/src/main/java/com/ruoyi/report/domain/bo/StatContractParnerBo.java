package com.ruoyi.report.domain.bo;

import java.util.List;

import lombok.Data;

@Data
public class StatContractParnerBo {

    private String contractType;

    private String currency;
    /**
     * 拟稿人部门id
     */
    private String drafterDepartId;

    private String partnerNames;

    private List<Long> dates;

}
