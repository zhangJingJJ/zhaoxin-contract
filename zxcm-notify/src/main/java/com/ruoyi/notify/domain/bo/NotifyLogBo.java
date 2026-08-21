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

package com.ruoyi.notify.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 消息通知记录业务对象 notify_log
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("消息通知记录业务对象")
public class NotifyLogBo extends BaseEntity {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID", required = true)
    @NotNull(message = "ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 消息标题
     */
    @ApiModelProperty(value = "消息标题", required = true)
    @NotBlank(message = "消息标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 发送方式：1短信 2邮件 3微信
     */
    @ApiModelProperty(value = "发送方式：1短信 2邮件 3微信", required = true)
    @NotBlank(message = "发送方式：1短信 2邮件 3微信不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 接收人
     */
    @ApiModelProperty(value = "接收人", required = true)
    @NotBlank(message = "接收人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String receiver;

    /**
     * 发送所需参数Json格式
     */
    @ApiModelProperty(value = "发送所需参数Json格式", required = true)
    @NotBlank(message = "发送所需参数Json格式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String param;

    /**
     * 推送内容
     */
    @ApiModelProperty(value = "推送内容", required = true)
    @NotBlank(message = "推送内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String content;

    /**
     * 推送时间
     */
    @ApiModelProperty(value = "推送时间", required = true)
    @NotNull(message = "推送时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sendTime;

    /**
     * 推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送
     */
    @ApiModelProperty(value = "推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送", required = true)
    @NotBlank(message = "推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sendStatus;

    /**
     * 发送次数 超过5次不再发送
     */
    @ApiModelProperty(value = "发送次数 超过5次不再发送", required = true)
    @NotNull(message = "发送次数 超过5次不再发送不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sendNum;

    /**
     * 推送失败原因
     */
    @ApiModelProperty(value = "推送失败原因", required = true)
    @NotBlank(message = "推送失败原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String result;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remarks;


}
