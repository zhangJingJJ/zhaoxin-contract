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

package com.ruoyi.workflow.engine.designer.entity;
import java.util.List;

import com.ruoyi.workflow.engine.model.TreeSelectModel;

public class ChildProperties {
	public static final String REJECT_CONFIG_reaudit = "reAudit";
	public static final String REJECT_CONFIG_back = "back";
	public static final String REJECT_CONFIG_custome = "custome";
    private String title;
    private List<TreeSelectModel> approvers;
    private List<TreeSelectModel> approverRoles;
    private String assigneeType;
    private String optionalMultiUser;
    private String expression;
    private List<FormOperate> formOperates;
    private String rejectConfig; //是否可以驳回
    private String rejectNodeName; //驳回配置中默认的驳回节点
    private List<String> autoAudit; //自动审批
    private boolean addTask;
    private boolean isCustomCopy;
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public List<TreeSelectModel> getApprovers() {
        return approvers;
    }
    public void setApprovers(List<TreeSelectModel> approvers) {
        this.approvers = approvers;
    }
    public List<TreeSelectModel> getApproverRoles() {
        return approverRoles;
    }
    public void setApproverRoles(List<TreeSelectModel> approverRoles) {
        this.approverRoles = approverRoles;
    }
    public String getAssigneeType() {
        return assigneeType;
    }
    public void setAssigneeType(String assigneeType) {
        this.assigneeType = assigneeType;
    }
    public String getOptionalMultiUser() {
        return optionalMultiUser;
    }
    public void setOptionalMultiUser(String optionalMultiUser) {
        this.optionalMultiUser = optionalMultiUser;
    }
    public String getExpression() {
        return expression;
    }
    public void setExpression(String expression) {
        this.expression = expression;
    }
    public List<FormOperate> getFormOperates() {
        return formOperates;
    }
    public void setFormOperates(List<FormOperate> formOperates) {
        this.formOperates = formOperates;
    }
    public String getRejectConfig() {
        return rejectConfig;
    }
    public void setRejectConfig(String rejectConfig) {
        this.rejectConfig = rejectConfig;
    }
    public String getRejectNodeName() {
        return rejectNodeName;
    }
    public void setRejectNodeName(String rejectNodeName) {
        this.rejectNodeName = rejectNodeName;
    }
	public List<String> getAutoAudit() {
		return autoAudit;
	}
	public void setAutoAudit(List<String> autoAudit) {
		this.autoAudit = autoAudit;
	}
	public boolean isAddTask() {
		return addTask;
	}
	public void setAddTask(boolean addTask) {
		this.addTask = addTask;
	}
	public boolean isCustomCopy() {
		return isCustomCopy;
	}
	public void setCustomCopy(boolean isCustomCopy) {
		this.isCustomCopy = isCustomCopy;
	}
    
}