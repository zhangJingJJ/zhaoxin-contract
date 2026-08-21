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
import com.ruoyi.template.domain.bo.TemplateScopeBo;
import com.ruoyi.template.domain.vo.TemplateScopeVo;

/**
 * 合同模板使用范围Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
public interface ITemplateScopeService {

    /**
     * 查询合同模板使用范围
     */
    TemplateScopeVo queryById(String id);

    /**
     * 查询合同模板使用范围列表
     */
    TableDataInfo<TemplateScopeVo> queryPageList(TemplateScopeBo bo, PageQuery pageQuery);

    /**
     * 查询合同模板使用范围列表
     */
    List<TemplateScopeVo> queryList(TemplateScopeBo bo);

    /**
     * 修改合同模板使用范围
     */
    Boolean insertByBo(TemplateScopeBo bo);

    /**
     * 删除模板使用范围
     * 
     * @param templateId 模板id
     * @return
     */
    int deleteByTemplateId(String templateId);

    /**
     * 修改合同模板使用范围
     */
    Boolean updateByBo(TemplateScopeBo bo);

    /**
     * 校验并批量删除合同模板使用范围信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
