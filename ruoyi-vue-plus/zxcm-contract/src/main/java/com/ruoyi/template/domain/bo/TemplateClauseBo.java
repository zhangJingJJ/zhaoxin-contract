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
 * 模板条款库业务对象 template_clause
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("模板条款库业务对象")
public class TemplateClauseBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 条款名称
     */
    @ApiModelProperty(value = "条款名称", required = true)
    @NotBlank(message = "条款名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String clauseName;

    /**
     * 条款编号
     */
    @ApiModelProperty(value = "条款编号", required = true)
    @NotBlank(message = "条款编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String clauseCode;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    @NotBlank(message = "合同类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractType;

    /**
     * 条款类型
     */
    @ApiModelProperty(value = "条款类型", required = true)
    @NotBlank(message = "条款类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String claustTypeId;

    /**
     * 条款内容
     */
    @ApiModelProperty(value = "条款内容", required = true)
    @NotBlank(message = "条款内容不能为空", groups = {AddGroup.class, EditGroup.class})
    private String clauseContent;

    /**
     * 来源类型
     */
    @ApiModelProperty(value = "来源类型", required = true)
    private String sourceType;

    /**
     * 来源模板id
     */
    @ApiModelProperty(value = "来源模板id", required = true)
    private String sourceTemplateId;

    /**
     * 使用说明
     */
    @ApiModelProperty(value = "使用说明", required = true)
    // @NotBlank(message = "使用说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    private String tenantId;

    /**
     * 来源文档id
     */
    @ApiModelProperty(value = "来源文档id", required = true)
    private String sourceFileId;

}
