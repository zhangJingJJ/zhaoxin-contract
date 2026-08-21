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

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 编号规则对象 conf_bill_rule
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_bill_rule")
public class ConfBillRule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 编号名
     */
    private String name;
    /**
     * 编号编码
     */
    private String code;
    /**
     * 规则设置
     */
    private String rule;
    /**
     * 当前流水号
     */
    private Long thisNumber;
    /**
     * 开始编号
     */
    private Long startNumber;
    /**
     * 流水编号位数
     */
    private Long numberLength;
    /**
     * 编号类型(以什么为基础进行编号，比如不同主体独立编号、不同合同类型独立编号、不同的子合同根据父合同独立编号)
     * 默认为0，不为0就独立编号。
     * relatedCode
     * contractTypeCode
     * subjectCode
     */
    private String numberType;
    /**
     * 当前编号生成的时间
     */
    private Date thisNumberDate;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户id
     */
    private String tenantId;
}
