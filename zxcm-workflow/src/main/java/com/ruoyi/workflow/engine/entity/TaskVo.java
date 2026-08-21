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

package com.ruoyi.workflow.engine.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.config.RuoYiConfig;

import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class TaskVo {

	private String searchKey;
	private List<String> searchFlow;

    private String taskId;

    private String taskDefKey;

    private String instanceTitle;

    private String processDefinitionKey;

    private String businessNo; //业务编号

    private String contractCode;//合同编号
    
    private String contractId; //合同id

    private String remarks; //合同摘要

    private String applyTime; //审批发起时间

    private String applyName; //申请发起人

    private String applyDeptName; //申请发起人部门

    private String contractName; //合同名

    private String taskName;

    private String taskNameLike;

    private String taskNameNotLike;
    
    private boolean applyUserTask;

    private String instanceId;

    private String suspendState;

    private String suspendStateName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private Map formData;

    private String userId;

    private Integer pageNum;

    private Integer pageSize;

    private Integer offset;

    private String assignee;

    private String assigneeName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /**
     * 类型 todo 待办 done 已办
     */
    private String type;

    //流程类型，audit合同审批， change合同变更审批,stamp用印
    private String flowType;

    private String category;
    private String tenantId;
}
