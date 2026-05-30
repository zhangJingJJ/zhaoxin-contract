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
import com.ruoyi.template.domain.ContractDraftDetailClause;
import com.ruoyi.template.domain.bo.TemplateElementBo;
import com.ruoyi.template.domain.vo.TemplateElementVo;

/**
 * 模板合同要素Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
public interface ITemplateElementService {

    /**
     * 查询模板合同要素
     */
    TemplateElementVo queryById(String id);

    /**
     * 查询模板合同要素列表
     */
    TableDataInfo<TemplateElementVo> queryPageList(TemplateElementBo bo, PageQuery pageQuery);

    /**
     * 查询模板合同要素列表
     */
    List<TemplateElementVo> queryList(TemplateElementBo bo);

    /**
     * 修改模板合同要素
     */
    Boolean insertByBo(TemplateElementBo bo);

    /**
     * 修改模板合同要素
     */
    Boolean updateByBo(TemplateElementBo bo);

    /**
     * 校验并批量删除模板合同要素信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 通过模板id获取模板中使用到的条款
     * 
     * @return
     */
    List<ContractDraftDetailClause> getCluaseByTemplate(String templateId);
}
