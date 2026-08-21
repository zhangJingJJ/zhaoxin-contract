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

package com.ruoyi.system.domain.bo;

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
public class SysPositionBo  {
    /**
     * 岗位主键
     */
    private String id;
    
    private String Keyword;
    
    private String sort;

    /**
     * 岗位名称
     */
    private String fullName;

    /**
     * 岗位编码
     */
    private String enCode;
    
    /**
     * 流程编码
     */
    private String flowCode;

    /**
     * 岗位类型
     */
    private String type;

    /**
     * 扩展属性
     */
    private String propertyJson;

    /**
     * 描述
     */
    private String description;

    /**
     * 排序码
     */
    private Long sortCode;

    /**
     * 有效标志
     */
    private Integer enabledMark;

    /**
     * 机构主键
     */
    private String organizeId;
    
    /**
     * 备注
     */
    private String remark;

    /**
     * 租户ID
     */
    private String tenantId;
}
