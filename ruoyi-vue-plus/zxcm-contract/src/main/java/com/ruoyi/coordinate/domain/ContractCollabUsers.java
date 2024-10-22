package com.ruoyi.coordinate.domain;

import java.sql.Timestamp;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协同人员信息表<br/>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_users")
public class ContractCollabUsers extends BaseEntity {

    @TableId(value = "id")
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
     * 邀请人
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

    @TableLogic
    private String delFlag;

    /**
     * 退出理由
     */
    private String exitRemark;
    /**
     * 退出时间
     */
    private Timestamp exitTime;
    /**
     * 协同审查角色
     * 
     * @see com.ruoyi.coordinate.enums.CoordinateEnums.CoorRoleEnums
     */
    private String coorRole;

    /**
     * 是否审查过 0未审查 1已审查
     */
    private Integer checked = 0;
    /**
     * 审查通过时间
     */
    private Timestamp checkTime;
    /**
     * 必须要审查状态 0 不是必须审查 1是必须审查
     */
    private Integer mustRole = 0;

}
