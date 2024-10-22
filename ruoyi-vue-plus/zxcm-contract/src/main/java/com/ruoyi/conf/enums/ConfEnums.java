package com.ruoyi.conf.enums;

public class ConfEnums {
    /**
     * 超期提醒级别
     */
    public enum OverdueRemindLevel {
        high("0", "#F56C6C"), middle("1", "#E6A23C"), low("2", "#00FF66");

        private String code;
        private String color;

        OverdueRemindLevel(String code, String color) {
            this.code = code;
            this.color = color;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }

    /**
     * 超期提醒天数的类型 后 1 前 0
     */
    public enum OverdueRemindDayType {
        first("0", "前"), last("1", "后"), nolimit("2", "不限期");

        private String code;
        private String text;

        OverdueRemindDayType(String code, String text) {
            this.code = code;
            this.text = text;
        }

        public static OverdueRemindDayType getEnum(String code) {
            for (OverdueRemindDayType item : ConfEnums.OverdueRemindDayType.values()) {
                if (item.getCode().equals(code)) {
                    return item;
                }
            }
            return null;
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
