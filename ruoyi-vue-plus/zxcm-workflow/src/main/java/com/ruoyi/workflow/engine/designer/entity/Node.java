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

public class Node {
    private String type;
    private String content;
    private String nodeId;
    private String prevId;
    private ChildNode childNode;
    private List<ConditionNode> conditionNodes;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getPrevId() {
        return prevId;
    }

    public void setPrevId(String prevId) {
        this.prevId = prevId;
    }

    public ChildNode getChildNode() {
        return childNode;
    }

    public void setChildNode(ChildNode childNode) {
        this.childNode = childNode;
    }

    public List<ConditionNode> getConditionNodes() {
        return conditionNodes;
    }

    public void setConditionNodes(List<ConditionNode> conditionNodes) {
        this.conditionNodes = conditionNodes;
    }
}
