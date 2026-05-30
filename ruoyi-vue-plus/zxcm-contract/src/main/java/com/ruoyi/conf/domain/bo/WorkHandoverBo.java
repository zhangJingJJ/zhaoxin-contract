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

package com.ruoyi.conf.domain.bo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.validate.AddGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 工作交接业务对象 work_handover
 *
 * @author zhaoxinms
 * @date 2022-09-14
 */

@Data
@ApiModel("工作交接业务对象")
public class WorkHandoverBo {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    private Long id;

    /**
     * 关联的合同
     */
    @ApiModelProperty(value = "关联的合同", required = true)
    private String contractId;

    /**
     * 交接发起人
     */
    @ApiModelProperty(value = "交接发起人")
    private Long fromUserId;

    /**
     * 接收人
     */
    @ApiModelProperty(value = "接收人")
    @NotNull(message = "接收人不能为空", groups = {AddGroup.class})
    private Long toUserId;

    /**
     * 发起人姓名
     */
    @ApiModelProperty(value = "发起人姓名")
    private String fromUserName;

    /**
     * 发起人部门-冗余字段
     */
    @ApiModelProperty(value = "发起人部门-冗余字段")
    private String fromUserDepart;

    /**
     * 接收人姓名
     */
    @ApiModelProperty(value = "接收人姓名")
    private String toUserName;

    /**
     * 接收人部门
     */
    @ApiModelProperty(value = "接收人部门")
    private String toUserDepart;

    @ApiModelProperty(value = "接收人部门")
    private Long toUserDepartId;

    /**
     * 关联的任务ID
     */
    @ApiModelProperty(value = "关联的任务ID")
    private Long taskId;

    /**
     * 关联的名称-冗余
     */
    @ApiModelProperty(value = "关联的名称-冗余")
    private String taskName;

    /**
     * 原因
     */
    @ApiModelProperty(value = "原因")
    @NotBlank(message = "原因不能为空", groups = {AddGroup.class})
    private String reason;

    /**
     * 移交身份：合同拟稿人，合同负责人
     */
    @ApiModelProperty(value = "移交身份：合同拟稿人，合同负责人")
    private String handoverRole;

    /**
     * 查询时间段
     */
    @ApiModelProperty(value = "查询时间段")
    private String[] createTimeRange;

    /**
     * 选择的合同id
     */
    private String[] selectContractIds;

    /**
     * 选择的任务id
     */
    private String[] selectTaskIds;

}
