package com.ruoyi.contract.model;

import java.util.Date;

import lombok.Data;

@Data
public class ContractCollaborators {
    private String id;
    private String name;
    private String parentId;
    private String type;// 0未审批 1已审批 2无需审批
    private Date createTime;
}
