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
