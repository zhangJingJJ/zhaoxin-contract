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

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 消息通知业务对象 notify_template
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("消息通知业务对象")
public class NotifyTemplateBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long id;

    /**
     * 模板标题
     */
    @ApiModelProperty(value = "模板标题", required = true)
    @NotBlank(message = "模板标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateName;

    /**
     * 模板CODE
     */
    @ApiModelProperty(value = "模板CODE", required = true)
    @NotBlank(message = "模板CODE不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateCode;

    /**
     * 模板类型：1短信 2邮件 3微信
     */
    @ApiModelProperty(value = "模板类型：1短信 2邮件 3微信", required = true)
    @NotBlank(message = "模板类型：1短信 2邮件 3微信不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateType;

    /**
     * 模板内容
     */
    @ApiModelProperty(value = "模板内容", required = true)
    @NotBlank(message = "模板内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateContent;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remarks;


}
