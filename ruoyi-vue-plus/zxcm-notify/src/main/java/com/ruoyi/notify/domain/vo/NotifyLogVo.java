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

package com.ruoyi.notify.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;



/**
 * 消息通知记录视图对象 notify_log
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
@Data
@ApiModel("消息通知记录视图对象")
@ExcelIgnoreUnannotated
public class NotifyLogVo {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    @ApiModelProperty("ID")
    private Long id;

    /**
     * 消息标题
     */
    @ExcelProperty(value = "消息标题")
    @ApiModelProperty("消息标题")
    private String title;

    /**
     * 发送方式：1短信 2邮件 3微信
     */
    @ExcelProperty(value = "发送方式：1短信 2邮件 3微信")
    @ApiModelProperty("发送方式：1短信 2邮件 3微信")
    private String type;

    /**
     * 接收人
     */
    @ExcelProperty(value = "接收人")
    @ApiModelProperty("接收人")
    private String receiver;

    /**
     * 发送所需参数Json格式
     */
    @ExcelProperty(value = "发送所需参数Json格式")
    @ApiModelProperty("发送所需参数Json格式")
    private String param;

    /**
     * 推送内容
     */
    @ExcelProperty(value = "推送内容")
    @ApiModelProperty("推送内容")
    private String content;

    /**
     * 推送时间
     */
    @ExcelProperty(value = "推送时间")
    @ApiModelProperty("推送时间")
    private Date sendTime;

    /**
     * 推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送
     */
    @ExcelProperty(value = "推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送")
    @ApiModelProperty("推送状态 0未推送 1推送成功 2推送失败 -1失败不再发送")
    private String sendStatus;

    /**
     * 发送次数 超过5次不再发送
     */
    @ExcelProperty(value = "发送次数 超过5次不再发送")
    @ApiModelProperty("发送次数 超过5次不再发送")
    private Long sendNum;

    /**
     * 推送失败原因
     */
    @ExcelProperty(value = "推送失败原因")
    @ApiModelProperty("推送失败原因")
    private String result;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;


}
