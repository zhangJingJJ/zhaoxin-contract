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

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户模块对象 sys_business_module
 *
 * @author zhaoxinms
 * @date 2022-03-21
 */
@Data
@TableName("sys_business_module")
public class SysBusinessModule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 模块ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 模块名称
     */
    private String moduleName;
    /**
     * 备注
     */
    private String remark;
    /**
     * 删除标识（2:删除 0：正常）
     */
    @TableLogic
    private String delFlag;

}
