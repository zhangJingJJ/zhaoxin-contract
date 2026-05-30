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
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 项目管理视图对象 conf_project
 *
 * @author zhaoxinms
 * @date 2022-07-20
 */
@Data
@ApiModel("项目管理视图对象")
@ExcelIgnoreUnannotated
public class ConfProjectVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private String id;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    @ApiModelProperty("项目名称")
    private String projectName;

    @ApiModelProperty("项目名称/编号")
    private String projectNameAndNumber;
    // /**
    // * 项目类型
    // */
    // @ExcelProperty(value = "项目类型", converter = ExcelDictConvert.class)
    // @ExcelDictFormat(dictType = "CONF_PROJECT_TYPE")
    // @ApiModelProperty("项目类型")
    // private Long projectType;

    /**
     * 项目编号
     */
    @ExcelProperty(value = "项目编号")
    @ApiModelProperty("项目编号")
    private String projectNumber;

    // /**
    // * 项目经理
    // */
    // @ExcelProperty(value = "项目经理")
    // @ApiModelProperty("项目经理")
    // private String projectManager;
    //
    // /**
    // * 项目状态
    // */
    // @ExcelProperty(value = "项目状态", converter = ExcelDictConvert.class)
    // @ExcelDictFormat(dictType = "CONF_PROJECT_STATUS")
    // @ApiModelProperty("项目状态")
    // private String projectStatus;
    //
    // /**
    // * 项目预算
    // */
    // @ExcelProperty(value = "项目预算")
    // @ApiModelProperty("项目预算")
    // private BigDecimal projectBudget;
    //
    // @ApiModelProperty("项目预算-币种")
    // private String projectBudgetWithMoneyType;
    // /**
    // * 项目预算币种
    // */
    // @ExcelProperty(value = "项目预算币种", converter = ExcelDictConvert.class)
    // @ExcelDictFormat(dictType = "CONTRACT_CURRENCY")
    // @ApiModelProperty("项目预算币种")
    // private String projectMoneyType;
    /**
     * 业务归口
     */
//    @ExcelProperty(value = "业务归口")
//    private String ywgk;
//    /**
//     * 业务类型
//     */
//    @ExcelProperty(value = "业务类型")
//    private String ywlx;
//    /**
//     * 行业类型
//     */
//    @ExcelProperty(value = "行业类型")
//    private String hylx;

//    /**
//     * 业务类型list
//     */
//    private List<String> ywlxArray;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 使用状态
     */
    private Integer status;
}
