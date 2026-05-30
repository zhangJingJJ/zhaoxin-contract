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

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @Description: TODO
 * @author: zhaoxinms
 * @date: 2022年03月23日 20:33
 */
@Data
@TableName("sys_tenant_module")
public class SysTenantModule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 租户模块ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 删除标识（2:删除 0：正常）
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户标识
     */
    private String tenantId;

    /**
     * 模块ID
     */
    private Long moduleId;

    /**
     * 开始日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date beginTime;
    /**
     * 结束日期
     */
    private Date endTime;
}
