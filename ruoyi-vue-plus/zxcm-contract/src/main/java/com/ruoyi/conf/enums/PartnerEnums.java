package com.ruoyi.conf.enums;

public class PartnerEnums {
    /**
     * 信用状态
     */
    public enum creditStatusEnums {
        normal("normal", "正常"), bzx("bzx", "被执行"), zdwf("zdwf", "重大违法");

        private String code;
        private String text;

        creditStatusEnums(String code, String text) {
            this.code = code;
            this.text = text;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    /**
     * 纠纷状态
     */
    public enum disputeStatusEnums {
        normal("normal", "无纠纷"), dispute("dispute", "纠纷中");

        private String code;
        private String text;

        disputeStatusEnums(String code, String text) {
            this.code = code;
            this.text = text;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}
