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

package com.ruoyi.form.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.ruoyi.common.core.domain.TreeEntity;

/**
 * 合同类型配置对象 form
 *
 * @author ruoyi
 * @date 2022-07-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("form")
public class Form extends TreeEntity<Form> {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 合同类型名
     */
    private String name;
    /**
     * 合同类型编号
     */
    private String code;
    /**
     * 排序字段
     */
    private Long sort;
    /**
     * 表单配置
     */
    private String json;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户id
     */
    private String tenantId;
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
     * 状态 0可用  1不可用
     */
    private Integer status = 1;
}
