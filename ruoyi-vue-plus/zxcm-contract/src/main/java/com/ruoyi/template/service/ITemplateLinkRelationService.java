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

package com.ruoyi.template.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.bo.TemplateLinkRelationBo;
import com.ruoyi.template.domain.vo.TemplateLinkRelationVo;

/**
 * 模板关联Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
public interface ITemplateLinkRelationService {

    /**
     * 查询模板关联
     */
    TemplateLinkRelationVo queryById(String id);

    /**
     * 查询模板关联列表
     */
    TableDataInfo<TemplateLinkRelationVo> queryPageList(TemplateLinkRelationBo bo, PageQuery pageQuery);

    /**
     * 查询模板关联列表
     */
    List<TemplateLinkRelationVo> queryList(TemplateLinkRelationBo bo);

    /**
     * 修改模板关联
     */
    Boolean insertByBo(TemplateLinkRelationBo bo);

    /**
     * 通过id删除关联模板
     */
    int deleteByTemplateId(String templateId);

    /**
     * 修改模板关联
     */
    Boolean updateByBo(TemplateLinkRelationBo bo);

    /**
     * 校验并批量删除模板关联信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
