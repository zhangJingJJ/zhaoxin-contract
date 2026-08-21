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
 * 模板条款库对象 template_clause
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_clause")
public class TemplateClause extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 条款名称
     */
    private String clauseName;
    /**
     * 条款编号
     */
    private String clauseCode;
    /**
     * 合同类型
     */
    private String contractType;
    /**
     * 条款类型
     */
    private String claustTypeId;
    /**
     * 条款内容
     */
    private String clauseContent;
    /**
     * 来源类型
     */
    private String sourceType;
    /**
     * 来源模板id
     */
    private String sourceTemplateId;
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
    /**
     * 来源文档id
     */
    private String sourceFileId;

}
