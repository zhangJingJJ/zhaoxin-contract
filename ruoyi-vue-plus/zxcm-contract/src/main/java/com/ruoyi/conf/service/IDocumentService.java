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

package com.ruoyi.conf.service;

import java.util.List;

import com.ruoyi.conf.domain.ConfDocument;

public interface IDocumentService {

    /**
     * 列表（全部文档）
     *
     * @return
     */
    List<ConfDocument> getFolderList();

    /**
     * 列表（全部文档）
     *
     * @param parentId 文档父级
     * @return
     */
    List<ConfDocument> getAllList(String parentId);

    /**
     * 信息
     *
     * @param id 主键值
     * @return
     */
    ConfDocument getInfo(String id);

    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(ConfDocument entity);

    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(ConfDocument entity);

    /**
     * 更新
     *
     * @param id 主键值
     * @param entity 实体对象
     * @return
     */
    boolean update(String id, ConfDocument entity);

    /**
     * 文件/夹移动到
     *
     * @param id 主键值
     * @param toId 将要移动到Id
     * @return
     */
    boolean moveTo(String id, String toId);

    /**
     * 验证文件名是否重复
     *
     * @param id 主键值
     * @param fullName 文件夹名称
     * @return
     */
    boolean isExistByFullName(String fullName, String id, String parentId);

    void deleteAll();
}
