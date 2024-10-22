package com.ruoyi.contract.enums;

public enum AuditApplyTypeEnums {

    audit("0", "审批申请"), change("2", "变更申请");

    private String index;
    private String name;

    AuditApplyTypeEnums(String index, String name) {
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
