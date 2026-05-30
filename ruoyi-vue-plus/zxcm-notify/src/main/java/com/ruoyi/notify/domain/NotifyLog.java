/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.notify.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 消息通知记录对象 notify_log
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("notify_log")
public class NotifyLog extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 消息标题
     */
    private String title;
    /**
     * 发送方式：1短信 2邮件 3微信
     */
    private String type;
    /**
     * 接收人
     */
    private String receiver;
    /**
     * 发送所需参数Json格式
     */
    private String param;
    /**
     * 推送内容
     */
    private String content;
    /**
     * 推送时间
     */
    private Date sendTime;
    /**
     * 推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送
     */
    private String sendStatus;
    /**
     * 发送次数 超过5次不再发送
     */
    private Long sendNum;
    /**
     * 推送失败原因
     */
    private String result;
    /**
     * 0 未删除 1 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;

}
