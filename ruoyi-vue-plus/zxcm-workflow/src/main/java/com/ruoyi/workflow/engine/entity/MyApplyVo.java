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
import lombok.Data;

import java.util.Date;
import java.util.Map;

@Data
public class MyApplyVo {
    
    private String name;
    
    private String procInstId;
    
    private String processDefinitionKey;
    
    private String businessKey; //业务编号
    
    private String procInstName; //流程实例名

    private String instanceId;

    private String userId;

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private Integer offset;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTimeBegin;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTimeEnd;
}
