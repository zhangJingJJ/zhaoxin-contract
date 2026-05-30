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

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 模板条款类型视图对象 template_clause_type
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
@Data
@ApiModel("模板条款类型视图对象")
@ExcelIgnoreUnannotated
public class TemplateClauseTypeVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 条款类型名称
     */
    @ExcelProperty(value = "条款类型名称")
    @ApiModelProperty("条款类型名称")
    private String clauseTypeName;

    /**
     * 条款类型编号
     */
    @ExcelProperty(value = "条款类型编号")
    @ApiModelProperty("条款类型编号")
    private String clauseTypeCode;

    /**
     * 排序字段
     */
    @ExcelProperty(value = "排序")
    @ApiModelProperty("排序")
    private Integer sorting;

    /**
     * 创建人
     */
    private String createBy;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 创建人名
     */
    private String createByName;
}
