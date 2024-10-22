package com.ruoyi.template.enums;

public class TemplateEnums {

    /**
     * 是否为关联模板
     */
    public enum LinkTemplateTypeEnums {
        no("0", "否"), yes("1", "是");

        private String index;
        private String name;

        LinkTemplateTypeEnums(String index, String name) {
            this.index = index;
            this.name = name;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * 适用类型 0 部门 1人员
     */
    public enum TemplateScopeTypeEnums {
        dept("0", "部门"), user("1", "人员");

        private String index;
        private String name;

        TemplateScopeTypeEnums(String index, String name) {
            this.index = index;
            this.name = name;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public enum TemplateDraftStatusEnums {
        create("0", "创建中"), audit("1", "审批中"), auditSuccess("2", "审批成功"), auditFail("3", "审批失败"), cancel("4", "撤销");

        private String index;
        private String name;

        TemplateDraftStatusEnums(String index, String name) {
            this.index = index;
            this.name = name;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public enum TemplateVersionShowEnums {
        no("0", "否"), yes("1", "是");

        private String index;
        private String name;

        TemplateVersionShowEnums(String index, String name) {
            this.index = index;
            this.name = name;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * 合同状态 0 未发布 1 已发布 2 已停用
     */
    public enum TemplateContractStatusEnums {
        // audit("3", "审核中"), auditPass("4","审核成功"), auditFail("5", "审核失败"), cancel
        none("0", "未发布"), publish("1", "已发布"), stop("2", "已停用");

        private String index;
        private String name;

        TemplateContractStatusEnums(String index, String name) {
            this.index = index;
            this.name = name;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

}
