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

public class ConditionProperties {

    private String title;
    private List<Conditions> conditions;
    private String initiator;
    private int priority;
    private String condition;
    private String conditionLabel;
    private boolean isDefault;
    public void setTitle(String title) {
         this.title = title;
     }
     public String getTitle() {
         return title;
     }

    public void setConditions(List<Conditions> conditions) {
         this.conditions = conditions;
     }
     public List<Conditions> getConditions() {
         return conditions;
     }

    public void setInitiator(String initiator) {
         this.initiator = initiator;
     }
     public String getInitiator() {
         return initiator;
     }

    public void setPriority(int priority) {
         this.priority = priority;
     }
     public int getPriority() {
         return priority;
     }

    public void setCondition(String condition) {
         this.condition = condition;
     }
     public String getCondition() {
         return condition;
     }

    public void setConditionLabel(String conditionLabel) {
         this.conditionLabel = conditionLabel;
     }
     public String getConditionLabel() {
         return conditionLabel;
     }

    public void setIsDefault(boolean isDefault) {
         this.isDefault = isDefault;
     }
     public boolean getIsDefault() {
         return isDefault;
     }

}