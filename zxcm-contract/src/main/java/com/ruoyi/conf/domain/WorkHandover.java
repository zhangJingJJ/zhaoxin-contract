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

import java.sql.Timestamp;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

/**
 * 工作交接对象 work_handover
 *
 * @author zhaoxinms
 * @date 2022-09-14
 */
@Data
@TableName("work_handover")
public class WorkHandover implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 关联的合同
     */
    private String contractId;
    /**
     * 交接发起人
     */
    private Long fromUserId;
    /**
     * 接收人
     */
    private Long toUserId;
    /**
     * 发起人姓名
     */
    private String fromUserName;
    /**
     * 发起人部门-冗余字段
     */
    private String fromUserDepart;
    /**
     * 接收人姓名
     */
    private String toUserName;
    /**
     * 接收人部门
     */
    private String toUserDepart;
    /**
     * 关联的任务ID
     */
    private Long taskId;
    /**
     * 关联的名称-冗余
     */
    private String taskName;
    /**
     * 原因
     */
    private String reason;
    /**
     * 移交身份：合同拟稿人，合同负责人
     */
    private String handoverRole;
    /**
     * 创建时间
     */
    private Timestamp createTime = new Timestamp(System.currentTimeMillis());

    /**
     * 租户id
     */
    private String tenantId;
}
