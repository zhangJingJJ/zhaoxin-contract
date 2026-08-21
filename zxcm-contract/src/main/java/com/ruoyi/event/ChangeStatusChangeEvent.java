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

import lombok.Data;

@Data
public class ChangeStatusChangeEvent extends ApplicationEvent {
    /**
     * 审核通过
     */
    public static final String ACTION_AUDIT_SUCCESS = "audit_success";
    /**
     * 审核失败
     */
    public static final String ACTION_AUDIT_FAIL = "audit_fail";
    public static final String ACTION_AUDIT_CANCEL = "audit_cancel";
    public static final String ACTION_STAMP_SCUCESS = "stamp_success";
    public static final String ACTION_STAMP_FAIL = "stamp_fail";
    public static final String ACTION_REVIEW_SUCCESS = "review_success";
    public static final String ACTION_REVIEW_FAIL = "review_fail";
    private String action;
    private String contractId;
    private String changeId;

    private static final long serialVersionUID = 1L;

    public ChangeStatusChangeEvent(Object source, String contractId, String changeId, String action) {
        super(source);
        this.action = action;
        this.contractId = contractId;
        this.changeId = changeId;
    }
}
