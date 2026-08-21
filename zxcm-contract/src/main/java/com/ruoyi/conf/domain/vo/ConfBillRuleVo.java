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
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import cn.hutool.json.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 编号规则视图对象 conf_bill_rule
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@Data
@ApiModel("编号规则视图对象")
@ExcelIgnoreUnannotated
public class ConfBillRuleVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 编号名
     */
    @ExcelProperty(value = "编号名")
    @ApiModelProperty("编号名")
    private String name;

    /**
     * 编号编码
     */
    @ExcelProperty(value = "编号编码")
    @ApiModelProperty("编号编码")
    private String code;

    /**
     * 规则设置
     */
    @ExcelProperty(value = "规则设置")
    @ApiModelProperty("规则设置")
    private String rule;

    /**
     * 规则设置
     */
    @ExcelProperty(value = "规则设置")
    @ApiModelProperty("规则设置")
    private JSONArray ruleArray = new JSONArray();

    /**
     * 当前流水号
     */
    @ExcelProperty(value = "当前流水号")
    @ApiModelProperty("当前流水号")
    private Long thisNumber;

    /**
     * 开始编号
     */
    @ExcelProperty(value = "开始编号")
    @ApiModelProperty("开始编号")
    private Long startNumber;

    /**
     * 流水编号位数
     */
    @ExcelProperty(value = "流水编号位数")
    @ApiModelProperty("流水编号位数")
    private Long numberLength;

    /**
     * 编号类型(以什么为基础进行编号，比如不同主体独立编号、不同合同类型独立编号、不同的子合同根据父合同独立编号)
     * 默认为0，不为0就独立编号。
     */
    @ExcelProperty(value = "编号类型", converter = ExcelDictConvert.class)
    private String numberType;

    /**
     * 当前编号生成的时间
     */
    @ExcelProperty(value = "当前编号生成的时间")
    @ApiModelProperty("当前编号生成的时间")
    private Date thisNumberDate;

}
