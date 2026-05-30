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
 * 模板合同要素视图对象 template_element
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Data
@ApiModel("模板合同要素视图对象")
@ExcelIgnoreUnannotated
public class TemplateElementVo {

    private static final long serialVersionUID = 1L;

    /**
     * 模板要素id
     */
    private String id;

    /**
     * 合同要素名称
     */
    @ExcelProperty(value = "合同要素名称")
    @ApiModelProperty("合同要素名称")
    private String elementName;

    /**
     * 合同要素类型 0 手动输入 1 选择条款
     */
    @ExcelProperty(value = "合同要素类型 0 手动输入 1 选择条款")
    @ApiModelProperty("合同要素类型 0 手动输入 1 选择条款")
    private String elementType;

    /**
     * 签约方才有 甲1、乙2 丙3 丁 4； 默认是0 条款， 0自定义条款，1系统内置条款
     */
    @ExcelProperty(value = "签约方类型")
    @ApiModelProperty("签约方类型")
    private String objectType;

    /**
     * 字段库和条款库对应的对象的ID<br>
     * 签约方对应的字典中的value
     */
    @ExcelProperty(value = "字段和条款对象ID")
    @ApiModelProperty("字段和条款对象ID")
    private String objectCode;

    /**
     * 对象名
     */
    @ExcelProperty(value = "对应名")
    @ApiModelProperty(value = "对应名")
    private String objectName;

    /**
     * 模板id
     */
    @ExcelProperty(value = "模板id")
    @ApiModelProperty("模板id")
    private String templateId;

    /**
     * 附件id
     */
    @ExcelProperty(value = "contentControl的id")
    @ApiModelProperty("docId")
    private String docId;

    /**
     * 默认内容
     */
    @ExcelProperty(value = "默认内容")
    @ApiModelProperty("默认内容")
    private String content;

}
