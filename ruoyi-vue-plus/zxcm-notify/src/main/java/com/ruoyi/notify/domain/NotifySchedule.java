package com.ruoyi.notify.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 消息推送计划任务对象 notify_schedule
 *
 * @author ruoyi
 * @date 2023-06-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("notify_schedule")
public class NotifySchedule extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private String id;
    /**
     * 业务类型
     */
    private String bizType;

    private String toUsers;
    /**
     * 消息模板code
     */
    private String templateCode;
    /**
     * 时间，比如是30天前，7天前等
     */
    private Long spanTime;
    /**
     */
    @TableLogic
    private String delFlag;
    /**
     */
    private String remarks;
    /**
     */
    private String tenantId;

}
