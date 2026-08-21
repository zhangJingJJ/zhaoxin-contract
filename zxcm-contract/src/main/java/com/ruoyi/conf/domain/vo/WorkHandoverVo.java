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

package com.ruoyi.conf.domain.vo;

import java.sql.Timestamp;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工作交接视图对象 work_handover
 *
 * @author zhaoxinms
 * @date 2022-09-14
 */
@Data
@ApiModel("工作交接视图对象")
@ExcelIgnoreUnannotated
public class WorkHandoverVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 关联的合同
     */
    @ExcelProperty(value = "关联的合同")
    @ApiModelProperty("关联的合同")
    private String contractId;

    /**
     * 交接发起人
     */
    @ExcelProperty(value = "交接发起人")
    @ApiModelProperty("交接发起人")
    private Long fromUserId;

    /**
     * 接收人
     */
    @ExcelProperty(value = "接收人")
    @ApiModelProperty("接收人")
    private Long toUserId;

    /**
     * 发起人姓名
     */
    @ExcelProperty(value = "发起人姓名")
    @ApiModelProperty("发起人姓名")
    private String fromUserName;

    /**
     * 发起人部门-冗余字段
     */
    @ExcelProperty(value = "发起人部门-冗余字段")
    @ApiModelProperty("发起人部门-冗余字段")
    private String fromUserDepart;

    /**
     * 接收人姓名
     */
    @ExcelProperty(value = "接收人姓名")
    @ApiModelProperty("接收人姓名")
    private String toUserName;

    /**
     * 接收人部门
     */
    @ExcelProperty(value = "接收人部门")
    @ApiModelProperty("接收人部门")
    private String toUserDepart;

    /**
     * 关联的任务ID
     */
    @ExcelProperty(value = "关联的任务ID")
    @ApiModelProperty("关联的任务ID")
    private Long taskId;

    /**
     * 关联的名称-冗余
     */
    @ExcelProperty(value = "关联的名称-冗余")
    @ApiModelProperty("关联的名称-冗余")
    private String taskName;

    /**
     * 原因
     */
    @ExcelProperty(value = "原因")
    @ApiModelProperty("原因")
    private String reason;

    /**
     * 移交身份：合同拟稿人，合同负责人
     */
    @ExcelProperty(value = "移交身份：合同拟稿人，合同负责人")
    @ApiModelProperty("移交身份：合同拟稿人，合同负责人")
    private String handoverRole;

    /**
     * 创建时间
     */
    private Timestamp createTime;

    private String contractName;
    private String contractCode;

}
