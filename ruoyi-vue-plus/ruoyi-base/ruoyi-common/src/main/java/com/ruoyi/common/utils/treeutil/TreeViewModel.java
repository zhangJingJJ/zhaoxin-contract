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

package com.ruoyi.common.utils.treeutil;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 */
@Data
public class TreeViewModel {
    private String id;
    private String code;
    private String text;
    private String title;
    private String parentId;
    private Integer checkstate;
    private Boolean showcheck = true;
    private Boolean isexpand = true;
    private Boolean complete = true;
    private String img;
    private String cssClass;
    private Boolean hasChildren;
    private Map<String, Object> ht;
    private Boolean click;
    private List<TreeViewModel> childNodes;
}
