package com.ruoyi.coordinate.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协作参与人，必填，含科员，科长，部长 非固定人员，每个人员 都会有自己的科长部长
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_parter")
public class CollabParter extends BaseEntity {

    @TableId(value = "id")
    private Long id;
    /**
     * 发起人，单个
     *
     */
    private String startUserId;
    private String startUserName;

    /**
     * 科长，可以为空，如果科长是发起人，则角色科长为空 多个以逗号
     */
    private String sectorUserIds;
    private String sectorUserNames;

    /**
     * 部长，可以为空，如果部长是发起人，则角色部长为空 多个以逗号
     */
    private String ministerUserIds;
    private String ministerUserNames;

    @TableLogic
    private String delFlag;
}
