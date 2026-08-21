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

package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 岗位信息
 *
 */
@Data
@TableName("sys_position")
public class SysPosition extends BaseEntity {
    /**
     * 岗位主键
     */
    @TableId("ID")
    private String id;

    /**
     * 岗位名称
     */
    @TableField("FULL_NAME")
    private String fullName;

    /**
     * 岗位编码
     */
    @TableField("EN_CODE")
    private String enCode;
    
    /**
     * 流程编码
     */
    @TableField("FLOW_CODE")
    private String flowCode;

    /**
     * 岗位类型
     */
    @TableField("TYPE")
    private String type;

    /**
     * 扩展属性
     */
    @TableField("PROPERTY_JSON")
    private String propertyJson;

    /**
     * 描述
     */
    @TableField("DESCRIPTION")
    private String description;

    /**
     * 排序码
     */
    @TableField("SORT_CODE")
    private Long sortCode;

    /**
     * 有效标志
     */
    @TableField(value ="ENABLEDMARK",fill = FieldFill.INSERT)
    private Integer enabledMark;

    /**
     * 机构主键
     */
    @TableField("ORGANIZE_ID")
    private String organizeId;
    
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    private String tenantId;
}
