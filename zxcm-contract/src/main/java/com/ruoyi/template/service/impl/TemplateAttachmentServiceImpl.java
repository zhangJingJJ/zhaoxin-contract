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
import com.ruoyi.template.domain.TemplateAttachment;
import com.ruoyi.template.domain.bo.TemplateAttachmentBo;
import com.ruoyi.template.domain.vo.TemplateAttachmentVo;
import com.ruoyi.template.mapper.TemplateAttachmentMapper;
import com.ruoyi.template.service.ITemplateAttachmentService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 模板附件Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@RequiredArgsConstructor
@Service
public class TemplateAttachmentServiceImpl implements ITemplateAttachmentService {

    private final TemplateAttachmentMapper baseMapper;

    /**
     * 查询模板附件
     */
    @Override
    public TemplateAttachmentVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板附件列表
     */
    @Override
    public TableDataInfo<TemplateAttachmentVo> queryPageList(TemplateAttachmentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateAttachment> lqw = buildQueryWrapper(bo);
        Page<TemplateAttachmentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询模板附件列表
     */
    @Override
    public List<TemplateAttachmentVo> queryList(TemplateAttachmentBo bo) {
        LambdaQueryWrapper<TemplateAttachment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TemplateAttachment> buildQueryWrapper(TemplateAttachmentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TemplateAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateId()), TemplateAttachment::getTemplateId, bo.getTemplateId());
        lqw.orderByDesc(TemplateAttachment::getUpdateTime);
        return lqw;
    }

    /**
     * 新增模板附件
     */
    @Override
    public Boolean insertByBo(TemplateAttachmentBo bo) {
        TemplateAttachment add = BeanUtil.toBean(bo, TemplateAttachment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public int deleteByTemplateId(String templateId) {
        LambdaQueryWrapper<TemplateAttachment> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateAttachment::getTemplateId, templateId);
        return baseMapper.delete(lqw);
    }

    /**
     * 修改模板附件
     */
    @Override
    public Boolean updateByBo(TemplateAttachmentBo bo) {
        TemplateAttachment update = BeanUtil.toBean(bo, TemplateAttachment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateAttachment entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除模板附件
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
