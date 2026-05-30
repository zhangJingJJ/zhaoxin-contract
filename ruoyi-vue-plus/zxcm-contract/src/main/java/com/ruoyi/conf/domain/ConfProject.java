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

package com.ruoyi.conf.domain;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目管理对象 conf_project
 *
 * @author zhaoxinms
 * @date 2022-07-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_project")
public class ConfProject extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private String id;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 项目类型
     */
    private Long projectType;
    /**
     * 项目编号
     */
    private String projectNumber;
    /**
     * 项目经理
     */
    private String projectManager;
    /**
     * 项目状态
     */
    private String projectStatus;
    /**
     * 项目预算
     */
    private BigDecimal projectBudget;
    /**
     * 项目预算币种
     */
    private String projectMoneyType;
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
     * 业务归口
     */
    private String ywgk;
    /**
     * 业务类型
     */
    private String ywlx;
    /**
     * 行业类型
     */
    private String hylx;
    /**
     * 可用状态 0可用 1不可用
     */
    private Integer status = 0;

}
