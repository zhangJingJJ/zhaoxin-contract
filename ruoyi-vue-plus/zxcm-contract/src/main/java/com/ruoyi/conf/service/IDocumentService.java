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
