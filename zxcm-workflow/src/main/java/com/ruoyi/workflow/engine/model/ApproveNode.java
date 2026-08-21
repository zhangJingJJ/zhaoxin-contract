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

package com.ruoyi.workflow.engine.model;

import java.util.Date;

import lombok.Data;

@Data
public class ApproveNode {
	private String nodeName;  
    private String approvers;  
    private String nodeKey;
    private String status;
    private Date doneTime;
    private boolean isReject;
    
    public static final String STATUS_PREV = "prev";
    public static final String STATUS_NEXT = "next";
    public static final String STATUS_CURRENT = "current";
    
    public ApproveNode(String nodeKey, String nodeName, String approvers) {  
        this.nodeName = nodeName;  
        this.approvers = approvers;  
        this.nodeKey = nodeKey;
        this.isReject = false;
    } 
}
