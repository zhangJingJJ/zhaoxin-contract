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

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import cn.hutool.json.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 编号规则业务对象 conf_bill_rule
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("编号规则业务对象")
public class ConfBillRuleBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 编号名
     */
    @ApiModelProperty(value = "编号名", required = true)
    @NotBlank(message = "编号名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 编号编码
     */
    @ApiModelProperty(value = "编号编码", required = true)
    @NotBlank(message = "编号编码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String code;

    /**
     * 规则设置
     */
    @ApiModelProperty(value = "规则设置", required = true)
    private String rule;

    private JSONArray ruleArray;

    /**
     * 当前流水号
     */
    @ApiModelProperty(value = "当前流水号", required = true)
    @NotNull(message = "当前流水号不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long thisNumber;

    /**
     * 开始编号
     */
    @ApiModelProperty(value = "开始编号", required = true)
    @NotNull(message = "开始编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long startNumber;

    /**
     * 流水编号位数
     */
    @ApiModelProperty(value = "流水编号位数", required = true)
    @NotNull(message = "流水编号位数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long numberLength;

    /**
     * 编号类型(以什么为基础进行编号，比如不同主体独立编号、不同合同类型独立编号、不同的子合同根据父合同独立编号)
     * 默认为0，不为0就独立编号。
     */
    @ApiModelProperty(value = "编号类型", required = true)
    @NotBlank(message = "编号类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String numberType;

    /**
     * 当前编号生成的时间
     */
    @ApiModelProperty(value = "当前编号生成的时间", required = true)
    @NotNull(message = "当前编号生成的时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date thisNumberDate;

}
