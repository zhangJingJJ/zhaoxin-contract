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

package com.ruoyi.workflow.engine.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.workflow.engine.entity.FlowDesignerEntity;
import com.ruoyi.workflow.engine.model.flowDesigner.PaginationFlowDesigner;

public interface FlowDesignerService extends IService<FlowDesignerEntity> {

    /**
     * 列表
     * @return
     */
    List<FlowDesignerEntity> getList(PaginationFlowDesigner pagination);

    /**
     * 信息
     *
     * @param id 主键值
     * @return
     */
    FlowDesignerEntity getInfo(String id);

    /**
     * 信息
     *
     * @param enCode 流程编码
     * @return
     */
    FlowDesignerEntity getInfoByEnCode(String enCode);

    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     * @return
     */
    boolean isExistByFullName(String fullName, String id);

    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     * @return
     */
    boolean isExistByEnCode(String enCode, String id);

    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(FlowDesignerEntity entity);

    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, FlowDesignerEntity entity);
    
    /**
     * 创建
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    void create(FlowDesignerEntity entity);
}
