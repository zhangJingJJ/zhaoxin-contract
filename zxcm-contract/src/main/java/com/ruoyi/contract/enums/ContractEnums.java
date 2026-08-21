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

public class ContractEnums {

    // 合同状态
    public enum ContractStatusEnums {
        draft("0", "拟定中"), canceled("2", "已作废"), audit("3", "审批中"), signing("4", "待签署"), signed("5", "已签署"),
        fulfil("6", "履行中"), suspend("7", "中止"), done("8", "已结束");

        private String index;
        private String name;

        ContractStatusEnums(String index, String name) {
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

    // 合同履行状态
    public enum FulfilStatusEnums {
        none("0", ""), notEffective("1", "未生效"), effective("2", "已生效"), expired("3", "已截止"), change("4", "变更中");

        private String index;
        private String name;

        FulfilStatusEnums(String index, String name) {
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

        public static FulfilStatusEnums findEnumByindex(String index) {
            for (FulfilStatusEnums statusEnum : FulfilStatusEnums.values()) {
                if (statusEnum.getIndex().equals(index)) {
                    return statusEnum;
                }
            }
            throw new IllegalArgumentException("index is invalid");
        }
    }

    public enum inoutType {
        none("0", "非收支"), income("1", "收入类"), expense("2", "支出类");

        private String index;
        private String name;

        inoutType(String index, String name) {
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

    // 审批状态
    public enum ApproveStatusEnums {
        none("0", "未审批"), progress("1", "审批中"), pass("2", "审批通过"), reject("3", "审批不通过"), cancel("4", "撤销审批");

        private String index;
        private String name;

        ApproveStatusEnums(String index, String name) {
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

    // 协同状态
    public enum CoordinationStatusEnums {
        none("0", "未协同"), progess("1", "协同中"), done("2", "协同关闭");

        private String index;
        private String name;

        CoordinationStatusEnums(String index, String name) {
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

    public enum FileTypeEnums {
        mainFile("0", "主文件"), other("1", "附件");

        private String index;
        private String name;

        FileTypeEnums(String index, String name) {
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

    public enum ReviewStatusEnums {
        doing("4", "复核中"), fail("5", "复核失败"), success("6", "复核通过");

        private String index;
        private String name;

        ReviewStatusEnums(String index, String name) {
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

    public enum ChangeStatusEnums {
        none("0", "未变更"), doing("1", "变更中"), success("2", "已变更"), fail("3", "变更失败"), back("4", "已撤回");

        private String index;
        private String name;

        ChangeStatusEnums(String index, String name) {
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

    // 审批状态
    public enum StampStatusEnums {
        signing("1", "签署中"), refuse("3", "拒绝签署"), pass("2", "签署完成"), otherRefuse("4", "他人拒绝签署");

        private String index;
        private String name;

        StampStatusEnums(String index, String name) {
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
