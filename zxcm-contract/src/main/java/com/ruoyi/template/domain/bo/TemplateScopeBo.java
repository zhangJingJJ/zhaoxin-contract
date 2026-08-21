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
 * 合同模板使用范围业务对象 template_scope
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同模板使用范围业务对象")
public class TemplateScopeBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 模板id
     */
    @ApiModelProperty(value = "模板id", required = true)
    @NotBlank(message = "模板id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String templateId;

    /**
     * 适用部门
     */
    @ApiModelProperty(value = "部门id", required = true)
    private String deptId;
    /**
     * 适用用户
     */
    @ApiModelProperty(value = "员工id", required = true)
    private String userId;
    /**
     * 适用类型 0 部门 1人员
     */
    @ApiModelProperty(value = "适用类型", required = true)
    private String scopeType;
}
