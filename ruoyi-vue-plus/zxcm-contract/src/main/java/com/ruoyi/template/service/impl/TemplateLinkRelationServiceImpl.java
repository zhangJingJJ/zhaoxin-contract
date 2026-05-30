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
import com.ruoyi.template.domain.TemplateLinkRelation;
import com.ruoyi.template.domain.bo.TemplateLinkRelationBo;
import com.ruoyi.template.domain.vo.TemplateLinkRelationVo;
import com.ruoyi.template.mapper.TemplateLinkRelationMapper;
import com.ruoyi.template.service.ITemplateLinkRelationService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 模板关联Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@RequiredArgsConstructor
@Service
public class TemplateLinkRelationServiceImpl implements ITemplateLinkRelationService {

    private final TemplateLinkRelationMapper baseMapper;

    /**
     * 查询模板关联
     */
    @Override
    public TemplateLinkRelationVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板关联列表
     */
    @Override
    public TableDataInfo<TemplateLinkRelationVo> queryPageList(TemplateLinkRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateLinkRelation> lqw = buildQueryWrapper(bo);
        Page<TemplateLinkRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询模板关联列表
     */
    @Override
    public List<TemplateLinkRelationVo> queryList(TemplateLinkRelationBo bo) {
        LambdaQueryWrapper<TemplateLinkRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TemplateLinkRelation> buildQueryWrapper(TemplateLinkRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TemplateLinkRelation> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getParentId()), TemplateLinkRelation::getParentId, bo.getParentId());
        lqw.eq(StringUtils.isNotBlank(bo.getChildId()), TemplateLinkRelation::getChildId, bo.getChildId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), TemplateLinkRelation::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), TemplateLinkRelation::getTenantId, bo.getTenantId());
        lqw.orderByDesc(TemplateLinkRelation::getUpdateTime);
        return lqw;
    }

    /**
     * 新增模板关联
     */
    @Override
    public Boolean insertByBo(TemplateLinkRelationBo bo) {
        TemplateLinkRelation add = BeanUtil.toBean(bo, TemplateLinkRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public int deleteByTemplateId(String templateId) {
        LambdaQueryWrapper<TemplateLinkRelation> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateLinkRelation::getParentId, templateId);
        return baseMapper.delete(lqw);
    }

    /**
     * 修改模板关联
     */
    @Override
    public Boolean updateByBo(TemplateLinkRelationBo bo) {
        TemplateLinkRelation update = BeanUtil.toBean(bo, TemplateLinkRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateLinkRelation entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除模板关联
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
