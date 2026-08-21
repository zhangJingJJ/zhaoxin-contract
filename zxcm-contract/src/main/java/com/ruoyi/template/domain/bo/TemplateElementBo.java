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

package com.ruoyi.template.domain.bo;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板合同要素业务对象 template_element
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("模板合同要素业务对象")
public class TemplateElementBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 合同要素名称
     */
    @ApiModelProperty(value = "合同要素名称", required = true)
    @NotBlank(message = "合同要素名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String elementName;

    /**
     * 合同要素类型 0 字段库 1 条款库 2签约方
     */
    @ApiModelProperty(value = "合同要素类型", required = true)
    @NotBlank(message = "合同要素类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String elementType;

    /**
     * 签约方才有 甲1、乙2 丙3 丁 4； 默认是0
     */
    @ApiModelProperty(value = "签约方甲乙丙丁")
    private String objectType;

    /**
     * 对象名
     */
    @ApiModelProperty(value = "对应名")
    private String objectName;

    /**
     * 字段库和条款库对应的对象的ID<br>
     * 签约方对应的字典中的value
     */
    @ApiModelProperty(value = "字段库和条款库对应的对象的ID")
    @NotBlank(message = "合同要素关联字段不能为空", groups = {AddGroup.class})
    private String objectCode;

    /**
     * 模板id
     */
    @ApiModelProperty(value = "模板id", required = true)
    @NotBlank(message = "模板id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String templateId;

    /**
     * contentControl的id
     */
    @ApiModelProperty(value = "contentControl的id", required = true)
    private String docId;

    /**
     * 选择的文本内容
     */
    @ApiModelProperty(value = "选择的文本内容")
    private String content;

}
