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

package com.ruoyi.template.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同模板使用范围对象 template_scope
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_scope")
public class TemplateScope extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 模板id
     */
    private String templateId;
    /**
     * 适用部门
     */
    private String deptId;

    /**
     * 适用用户
     */
    private String userId;

    /**
     * name
     */
    private String name;
    /**
     * 用户名
     */
    private String nickName;
    /**
     * 部门名
     */
    private String deptName;
    /**
     * 适用类型 0 部门 1人员
     */
    private String scopeType;

    /**
     * 删除标识
     */
    @TableLogic
    private String delFlag;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;

}
