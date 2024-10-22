package com.ruoyi.contract.enums;

public class ChangeEnums {

    // 变更类型
    public enum ChangeTypeEnums {
        change("1", "合同变更"), suspend("2", "合同中止"), close("3", "合同终止"), close2("4", "合同解除");

        private String index;
        private String name;

        ChangeTypeEnums(String index, String name) {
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

        public static ChangeTypeEnums findEnumByindex(String index) {
            for (ChangeTypeEnums statusEnum : ChangeTypeEnums.values()) {
                if (statusEnum.getIndex().equals(index)) {
                    return statusEnum;
                }
            }
            throw new IllegalArgumentException("index is invalid");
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

    // 变更状态
    public enum ChangeStatusEnums {
        draft("0", "拟定中"), canceled("2", "已作废"), audit("3", "审批中"), signing("4", "待签署"), signed("5", "已签署"),
        done("8", "已结束");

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

        public static ChangeStatusEnums findEnumByindex(String index) {
            for (ChangeStatusEnums statusEnum : ChangeStatusEnums.values()) {
                if (statusEnum.getIndex().equals(index)) {
                    return statusEnum;
                }
            }
            throw new IllegalArgumentException("index is invalid");
        }
    }
}
