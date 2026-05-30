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

package com.ruoyi.template.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.template.domain.TemplateScope;
import com.ruoyi.template.domain.bo.TemplateScopeBo;
import com.ruoyi.template.domain.vo.TemplateScopeVo;
import com.ruoyi.template.enums.TemplateEnums;
import com.ruoyi.template.mapper.TemplateScopeMapper;
import com.ruoyi.template.service.ITemplateScopeService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同模板使用范围Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@RequiredArgsConstructor
@Service
public class TemplateScopeServiceImpl implements ITemplateScopeService {

    private final TemplateScopeMapper baseMapper;

    /**
     * 查询合同模板使用范围
     */
    @Override
    public TemplateScopeVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同模板使用范围列表
     */
    @Override
    public TableDataInfo<TemplateScopeVo> queryPageList(TemplateScopeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateScope> lqw = buildQueryWrapper(bo);
        Page<TemplateScopeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同模板使用范围列表
     */
    @Override
    public List<TemplateScopeVo> queryList(TemplateScopeBo bo) {
        LambdaQueryWrapper<TemplateScope> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    /**
     * 查询模板的使用范围
     * 
     * @param templateId 模板id
     * @return 范围list
     */
    public List<TemplateScopeVo> selectScopeList(String templateId) {
        List<TemplateScope> templateScopeList = baseMapper.selectScopeList(templateId);
        List<TemplateScopeVo> templateScopeVoList = BeanUtil.copyToList(templateScopeList, TemplateScopeVo.class);
        if (CollectionUtil.isNotEmpty(templateScopeVoList)) {
            // 适用类型 0 部门 1人员
            for (TemplateScopeVo vo : templateScopeVoList) {
                if (TemplateEnums.TemplateScopeTypeEnums.dept.getIndex().toString().equals(vo.getScopeType())) {
                    vo.setName(vo.getDeptName());
                } else {
                    vo.setName(vo.getNickName());
                }
            }
        }
        return templateScopeVoList;
    }

    private LambdaQueryWrapper<TemplateScope> buildQueryWrapper(TemplateScopeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TemplateScope> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateId()), TemplateScope::getTemplateId, bo.getTemplateId());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptId()), TemplateScope::getDeptId, bo.getDeptId());
        lqw.orderByDesc(TemplateScope::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同模板使用范围
     */
    @Override
    public Boolean insertByBo(TemplateScopeBo bo) {
        TemplateScope add = BeanUtil.toBean(bo, TemplateScope.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public int deleteByTemplateId(String templateId) {
        LambdaQueryWrapper<TemplateScope> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateScope::getTemplateId, templateId);
        return baseMapper.delete(lqw);
    }

    /**
     * 修改合同模板使用范围
     */
    @Override
    public Boolean updateByBo(TemplateScopeBo bo) {
        TemplateScope update = BeanUtil.toBean(bo, TemplateScope.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateScope entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同模板使用范围
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
