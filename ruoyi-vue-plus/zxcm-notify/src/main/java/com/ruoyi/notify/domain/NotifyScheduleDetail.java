package com.ruoyi.notify.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 消息推送计划任务对象 notify_schedule
 *
 * @author ruoyi
 * @date 2023-06-20
 */
@Data
public class NotifyScheduleDetail {

    /**
     * 业务类型
     */
    private String bizType;
    
    private NotifyTemplate template;

    private List<String> toUsers;
    /**
     * 消息模板code
     */
    private String templateCode;
    /**
     * 推送时间     */
    private Date time;
}
