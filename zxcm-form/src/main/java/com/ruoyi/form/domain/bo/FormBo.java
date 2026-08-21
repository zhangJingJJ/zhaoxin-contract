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

package com.ruoyi.form.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import cn.hutool.json.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.TreeEntity;

/**
 * 合同类型配置业务对象 form
 *
 * @author ruoyi
 * @date 2022-07-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同类型配置业务对象")
public class FormBo extends TreeEntity<FormBo> {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 合同类型名
     */
    @ApiModelProperty(value = "合同类型名", required = true)
    @NotBlank(message = "合同类型名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 合同类型编号
     */
    @ApiModelProperty(value = "合同类型编号", required = true)
    @NotBlank(message = "合同类型编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String code;

    /**
     * 排序字段
     */
    @ApiModelProperty(value = "排序字段", required = true)
    @NotNull(message = "排序字段不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sort;
    
    /**
     * 表单字段
     */
    @ApiModelProperty(value = "表单字段")
    private JSONArray jsonArray;
    
    /**
     * 动态表单页
     */
    private String vueModule;
    
    /**
     * 流程编号
     */
    private String instanceDefKey;
    
    /**
     * 变更流程编号
     */
    private String changeInstanceDefKey;
    /**
     * 可用状态 0可用 1不可用
     */
    private String status;
}
