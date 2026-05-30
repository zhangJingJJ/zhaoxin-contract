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

package com.ruoyi.workflow.engine.event;

import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.context.ApplicationEvent;
import lombok.Data;

@Data
public class WorkflowEvent extends ApplicationEvent {

    private static final long serialVersionUID = -7343153614939095945L;
    private ProcessInstance processInstance;
    public static final String EVENT_CANCEL_APPLY = "cancelApply"; //撤销申请
    private String eventName;

    public WorkflowEvent(Object source, ProcessInstance process, String eventName) {
        super(source);
        this.eventName = eventName;
        this.processInstance = process;
    }

}
