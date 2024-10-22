package com.ruoyi.coordinate.domain.vo;

import java.util.Date;

import lombok.Data;

@Data
public class ContractCollabVo {

    private Long id;

    private String contractId;

    /**
     * 发起人姓名
     */
    private String createBy;
    /**
     * 邀请时间
     */
    private Date createTime;
    /**
     * 0 未协同 1 协同中 2 协同完
     */
    private String coordinationStatus;

    /**
     * 协同人名称展示
     */
    private String contractCollaboratorsName;
}
