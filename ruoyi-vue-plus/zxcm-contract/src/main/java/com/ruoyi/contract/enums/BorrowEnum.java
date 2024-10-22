package com.ruoyi.contract.enums;

public enum BorrowEnum {
    apply("0", "申请中"), success("1", "申请成功"), fail("2", "申请失败"), borrowing("3", "已借出"), back("4", "已收回");

    private String index;
    private String name;

    BorrowEnum(String index, String name) {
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
