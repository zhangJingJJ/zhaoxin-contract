package com.ruoyi.coordinate.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协作审批人，必填，含法务专员，财务专员，法务科长 固定人员
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_checker")
public class CollabChecker extends BaseEntity {

    @TableId(value = "id")
    private Long id;

    /**
     * 法务专员，多个以逗号
     */
    private String fwClerkIds;
    private String fwClerkNames;

    /**
     * 财务专员，多个以逗号
     */
    private String cwClerkIds;
    private String cwClerkNames;

    /**
     * 法务科长，多个以逗号
     */
    private String fwSectorIds;
    private String fwSectorNames;
}
