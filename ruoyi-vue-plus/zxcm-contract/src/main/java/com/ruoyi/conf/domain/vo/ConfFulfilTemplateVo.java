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

package com.ruoyi.conf.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 履约范例配置视图对象 conf_fulfil_template
 *
 * @author zhaoxinms
 * @date 2022-07-25
 */
@Data
@ApiModel("履约范例配置视图对象")
@ExcelIgnoreUnannotated
public class ConfFulfilTemplateVo {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    @ApiModelProperty("ID")
    private Long id;

    @ExcelProperty(value = "履约范例名")
    @ApiModelProperty("履约范例名")
    private String name;

    @ExcelProperty(value = "合同类型")
    @ApiModelProperty("合同类型")
    private String contractType;

    @ExcelProperty(value = "合同类型")
    @ApiModelProperty("合同类型")
    private String contractTypeId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 模板配置
     */
    @ExcelProperty(value = "模板配置")
    @ApiModelProperty("模板配置")
    private String json;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    @ApiModelProperty("更新时间")
    private Date updateTime;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新人
     */
    private String updateUser;
}
