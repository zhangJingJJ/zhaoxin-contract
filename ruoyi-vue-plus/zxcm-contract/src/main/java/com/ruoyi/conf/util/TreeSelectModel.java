package com.ruoyi.conf.util;

import java.util.List;

import lombok.Data;

@Data
public class TreeSelectModel {
    private String id;
    private String key;
    private String parentId;
    private String name;
    private Boolean hasChildren;
    private String type;
    private String icon;
    private List<TreeSelectModel> children;
    private Boolean disabled;
    private String jointName;
    private String extData;//自定义扩展属性
}
