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
import com.ruoyi.template.domain.bo.TemplateClauseTypeBo;
import com.ruoyi.template.domain.vo.TemplateClauseTypeVo;

/**
 * 模板条款类型Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
public interface ITemplateClauseTypeService {

    /**
     * 查询模板条款类型
     */
    TemplateClauseTypeVo queryById(String id);

    /**
     * 查询模板条款类型列表
     */
    TableDataInfo<TemplateClauseTypeVo> queryPageList(TemplateClauseTypeBo bo, PageQuery pageQuery);

    /**
     * 查询模板条款类型列表
     */
    List<TemplateClauseTypeVo> queryList(TemplateClauseTypeBo bo);

    /**
     * 修改模板条款类型
     */
    Boolean insertByBo(TemplateClauseTypeBo bo);

    /**
     * 修改模板条款类型
     */
    Boolean updateByBo(TemplateClauseTypeBo bo);

    /**
     * 校验并批量删除模板条款类型信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 获取条款类型
     */
    List<TemplateClauseTypeVo> getAllClauseType();
}
