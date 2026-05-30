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

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 编号扩展对象 conf_bill_rule_ext
 *
 * @author zhaoxinms
 * @date 2024-06-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_bill_rule_ext")
public class ConfBillRuleExt extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "ID")
    private Long id;
    /**
     * 编码code
     */
    private String code;
    /**
     * 独立编号类型，主体、类型、父合同等
     */
    private String type;
    /**
     * 独立编号的key
     */
    private String typeKey;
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
     * 编号类型（自动累加、日累加、月累加、年累加）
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
