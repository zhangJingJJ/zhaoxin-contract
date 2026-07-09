package com.ruoyi.sync.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 第三方账号对象 sync_account
 *
 * @author xiaolei
 * @date 2024-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sync_account")
public class SyncAccount extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 自然主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 用户id
     */
    private String userId;
    /**
     * 第三方类型
     */
    private String thirdType;
    /**
     * 第三方账号id
     */
    private String thirdId;
    /**
     * 第三方账号名
     */
    private String thirdName;
    /**
     * 排序
     */
    private Long sortCode;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;

}
