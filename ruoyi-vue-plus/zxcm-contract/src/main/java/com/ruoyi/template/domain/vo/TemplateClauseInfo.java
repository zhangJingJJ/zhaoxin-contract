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

package com.ruoyi.template.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateClauseInfo {

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 条款名称
     */
    @ExcelProperty(value = "条款名称")
    @ApiModelProperty("条款名称")
    private String clauseName;

    /**
     * 条款编号
     */
    @ExcelProperty(value = "条款编号")
    @ApiModelProperty("条款编号")
    private String clauseCode;

    /**
     * 条款内容
     */
    @ExcelProperty(value = "条款内容")
    @ApiModelProperty("条款内容")
    private String clauseContent;

    /**
     * 使用说明
     */
    @ExcelProperty(value = "使用说明")
    @ApiModelProperty("使用说明")
    private String remarks;
}
