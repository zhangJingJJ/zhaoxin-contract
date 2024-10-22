package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户数据管辖功能对象 sys_user_manage
 *
 * @author yueyang
 * @date 2024-06-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user_manage")
public class SysUserManage extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 管理用户
     */
    private String managerUser;
    /**
     * 被管理用户
     */
    private String managedUsers;
    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 说明
     */
    private String title;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remark;

}
