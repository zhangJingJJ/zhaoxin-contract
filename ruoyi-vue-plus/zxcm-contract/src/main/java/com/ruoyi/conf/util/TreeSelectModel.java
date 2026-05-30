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
