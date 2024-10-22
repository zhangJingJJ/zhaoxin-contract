package com.ruoyi.contract.enums;

public enum MessageBizEnums {

    CONTRACT_END("contract_end", "合同到期提醒"), INVOICE_END("invoice_end", "开票任务到期提醒"),
    RECEIPT_END("receipt_end", "收款任务到期提醒"), PAY_END("pay_end", "付款任务到期提醒"),
    CERTIFICATE_END("certificate_end", "相对方资质过期提醒"), BACK_CONTRACT("back_contract", "合同收回提醒");

    private String index;
    private String name;

    MessageBizEnums(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static MessageBizEnums findEnumByindex(String index) {
        for (MessageBizEnums statusEnum : MessageBizEnums.values()) {
            if (statusEnum.getIndex().equals(index)) {
                return statusEnum;
            }
        }
        throw new IllegalArgumentException("index is invalid");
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
