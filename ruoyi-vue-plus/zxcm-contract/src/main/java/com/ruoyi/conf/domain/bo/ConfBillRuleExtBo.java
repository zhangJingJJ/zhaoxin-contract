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

package com.ruoyi.conf.domain.bo;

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
 * 编号扩展业务对象 conf_bill_rule_ext
 *
 * @author zhaoxinms
 * @date 2024-06-24
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("编号扩展业务对象")
public class ConfBillRuleExtBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 独立编号类型，主体、类型、父合同等
     */
    @ApiModelProperty(value = "独立编号类型，主体、类型、父合同等", required = true)
    @NotBlank(message = "独立编号类型，主体、类型、父合同等不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 独立编号的key
     */
    @ApiModelProperty(value = "独立编号的key", required = true)
    @NotBlank(message = "独立编号的key不能为空", groups = { AddGroup.class, EditGroup.class })
    private String typeKey;

    /**
     * 当前流水号
     */
    @ApiModelProperty(value = "当前流水号", required = true)
    @NotNull(message = "当前流水号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long thisNumber;

    /**
     * 开始编号
     */
    @ApiModelProperty(value = "开始编号", required = true)
    @NotNull(message = "开始编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long startNumber;

    /**
     * 流水编号位数
     */
    @ApiModelProperty(value = "流水编号位数", required = true)
    @NotNull(message = "流水编号位数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long numberLength;

    /**
     * 编号类型（自动累加、日累加、月累加、年累加）
     */
    @ApiModelProperty(value = "编号类型（自动累加、日累加、月累加、年累加）", required = true)
    @NotBlank(message = "编号类型（自动累加、日累加、月累加、年累加）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String numberType;

    /**
     * 当前编号生成的时间
     */
    @ApiModelProperty(value = "当前编号生成的时间", required = true)
    @NotNull(message = "当前编号生成的时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date thisNumberDate;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）", required = true)
    @NotBlank(message = "删除标志（0代表存在 2代表删除）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String delFlag;


}
