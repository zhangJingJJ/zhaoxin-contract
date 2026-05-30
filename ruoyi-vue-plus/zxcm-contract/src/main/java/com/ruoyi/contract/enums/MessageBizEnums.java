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
