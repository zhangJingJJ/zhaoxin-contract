package com.ruoyi.coordinate.domain.vo;

import java.sql.Timestamp;
import java.util.Date;

import lombok.Data;

@Data
public class ContractCollabUsersVo {

    private Long id;

    /**
     * 所属合同
     */
    private String contractId;

    /**
     * 协同人
     */
    private String userId;
    /**
     * 协同人姓名
     */
    private String userName;

    /**
     * 邀请时间
     */
    private String byUserId;
    /**
     * 邀请人
     */
    private String byUserName;

    /**
     * 发起人姓名
     */
    private String createUserId;

    /**
     * 发起人姓名
     */
    private String createUserName;

    private String contractName;

    private String coordinationStatus;

    private Date createTime;

    /**
     * 协同多人姓名
     */
    private String contractCollaboratorsName;

    private String contractCode;

    private String contractStatus;
    /**
     * 合同类型
     */
    private String contractType;

    private String contractTypeName;

    private String partnerNames;

    // ==退出、、、
    private String delFlag;

    private String coorRole;

    /**
     * 是否审查过
     */
    private Integer checked;
    /**
     * 审查通过时间
     */
    private Timestamp checkTime;
    /**
     * 必须要审查的人员
     */
    private Integer mustRole;
}
