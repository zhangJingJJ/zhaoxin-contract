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

package com.ruoyi.event;

import org.springframework.context.ApplicationEvent;

import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;

import lombok.Data;

@Data
public class AuditFlowEvent extends ApplicationEvent {

    private static final long serialVersionUID = -7343153614939095945L;
    public static final String TYPE_START = "start";
    public static final String TYPE_SUCCESS = "success";
    public static final String TYPE_FAIL = "fail";
    private ContractAuditForm form;
    private ContractDraft contractDraft;
    private String type;

    public AuditFlowEvent(Object source, ContractDraft contractDraft, ContractAuditForm form, String type) {
        super(source);
        this.contractDraft = contractDraft;
        this.form = form;
        this.type = type;
    }
}
