package com.ruoyi.coordinate.enums;

public class CoordinateEnums {

    public enum CoorRoleEnums {

        clerk("0", "科员"), sector("1", "科长"), minister("2", "部长"), fwclerk("3", "法务专员"), cwclerk("4", "财务专员"),
        fwsector("5", "法务科长"),

        other("9", "其他");

        private String index;
        private String name;

        CoorRoleEnums(String index, String name) {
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
