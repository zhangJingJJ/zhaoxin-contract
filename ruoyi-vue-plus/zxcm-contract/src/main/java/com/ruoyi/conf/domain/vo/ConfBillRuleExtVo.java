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
 * 编号扩展视图对象 conf_bill_rule_ext
 *
 * @author zhaoxinms
 * @date 2024-06-24
 */
@Data
@ApiModel("编号扩展视图对象")
@ExcelIgnoreUnannotated
public class ConfBillRuleExtVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 独立编号类型，主体、类型、父合同等
     */
    @ExcelProperty(value = "独立编号类型，主体、类型、父合同等")
    @ApiModelProperty("独立编号类型，主体、类型、父合同等")
    private String type;

    /**
     * 独立编号的key
     */
    @ExcelProperty(value = "独立编号的key")
    @ApiModelProperty("独立编号的key")
    private String typeKey;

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
     * 编号类型（自动累加、日累加、月累加、年累加）
     */
    @ExcelProperty(value = "编号类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "自=动累加、日累加、月累加、年累加")
    @ApiModelProperty("编号类型（自动累加、日累加、月累加、年累加）")
    private String numberType;

    /**
     * 当前编号生成的时间
     */
    @ExcelProperty(value = "当前编号生成的时间")
    @ApiModelProperty("当前编号生成的时间")
    private Date thisNumberDate;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @ExcelProperty(value = "删除标志", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=代表存在,2=代表删除")
    @ApiModelProperty("删除标志（0代表存在 2代表删除）")
    private String delFlag;


}
