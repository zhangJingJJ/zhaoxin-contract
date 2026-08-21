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

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同模板使用范围视图对象 template_scope
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Data
@ApiModel("合同模板使用范围视图对象")
@ExcelIgnoreUnannotated
public class TemplateScopeVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 模板id
     */
    @ExcelProperty(value = "模板id")
    @ApiModelProperty("模板id")
    private String templateId;

    /**
     * 适用部门
     */
    @ApiModelProperty(value = "部门id", required = true)
    private String deptId;
    
    /**
     * 员工id
     */
    @ApiModelProperty(value = "员工id", required = true)
    private String userId;
    /**
     * 适用类型 0 部门 1人员
     */
    @ApiModelProperty(value = "适用类型", required = true)
    private String scopeType;
    
    /**
     * name
     */
    private String name;
    /**
     * 人员名
     */
    private String nickName;
    /**
     * 部门名
     */
    private String deptName;
}
