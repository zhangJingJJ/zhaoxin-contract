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

public class BasicSetting {

    private String flowName;
    private String flowIcon;
    private String flowIconBackground;
    private String flowGroup;
    private String flowRemark;
    private String flowCode;
    private int flowEnabledMark;
    private String id;
    private long sortCode;

    public void setFlowName(String flowName) {
        this.flowName = flowName;
    }

    public String getFlowName() {
        return flowName;
    }

    public String getFlowIcon() {
        return flowIcon;
    }

    public void setFlowIcon(String flowIcon) {
        this.flowIcon = flowIcon;
    }

    public String getFlowIconBackground() {
        return flowIconBackground;
    }

    public void setFlowIconBackground(String flowIconBackground) {
        this.flowIconBackground = flowIconBackground;
    }

    public void setFlowGroup(String flowGroup) {
        this.flowGroup = flowGroup;
    }

    public String getFlowGroup() {
        return flowGroup;
    }

    public void setFlowRemark(String flowRemark) {
        this.flowRemark = flowRemark;
    }

    public String getFlowRemark() {
        return flowRemark;
    }

    public void setFlowCode(String flowCode) {
        this.flowCode = flowCode;
    }

    public String getFlowCode() {
        return flowCode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

	public long getSortCode() {
		return sortCode;
	}

	public void setSortCode(long sortCode) {
		this.sortCode = sortCode;
	}

	public int getFlowEnabledMark() {
		return flowEnabledMark;
	}

	public void setFlowEnabledMark(int flowEnabledMark) {
		this.flowEnabledMark = flowEnabledMark;
	}

}