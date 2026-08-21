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

import java.util.Map;

/**
 *
 */
@Data
public class TreeListModel {
    /**
     *主键
     */
    private String id;
    /**
     *名称
     */
    private String text;
    /**
     *节点
     */
    private String parentId;
    /**
     *表示此节点是否展开
     */
    private Boolean expanded;
    /**
     *表示是否加载完成
     */
    private Boolean loaded;
    /**
     *表示此数据是否为叶子节点
     */
    private Boolean isLeaf;
    /**
     *表示此数据在哪一级
     */
    private Integer level;
    /**
     *存储对象
     */
    private Map<String, Object> ht;
}
