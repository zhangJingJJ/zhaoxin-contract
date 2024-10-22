package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户管理对象 sys_tenant
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@Data
@TableName("sys_tenant")
public class SysTenant extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 删除标识(-1:删除 1：正常)
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remark;
    /**
     * 租户标识
     */
    private String tenantId;
    /**
     * 联系人
     */
    private String contact;
    /**
     * 租户账号
     */
    private String managerName;
    /**
     * 租户名称
     */
    private String name;
    /**
     *
     */
    private Long userId;

}
