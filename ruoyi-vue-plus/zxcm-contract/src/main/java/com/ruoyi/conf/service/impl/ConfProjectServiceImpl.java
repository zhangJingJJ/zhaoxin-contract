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

package com.ruoyi.conf.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfProject;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.mapper.ConfProjectMapper;
import com.ruoyi.conf.service.IConfProjectService;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 项目管理Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-20
 */
@RequiredArgsConstructor
@Service
public class ConfProjectServiceImpl implements IConfProjectService {

    private final ConfProjectMapper baseMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    /**
     * 查询项目管理
     */
    @Override
    public ConfProjectVo queryById(String id) {
        ConfProjectVo vo = baseMapper.selectVoById(id);
//        List<String> ywlxArray = new ArrayList<String>();
//        if (vo != null && StringUtils.isNotEmpty(vo.getYwlx())) {
//            ywlxArray = Arrays.asList(vo.getYwlx().split(","));
//            vo.setYwlxArray(ywlxArray);
//        }
        return vo;
    }

    /**
     * 查询项目管理列表
     */
    @Override
    public TableDataInfo<ConfProjectVo> queryPageList(ConfProjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfProject> lqw = buildQueryWrapper(bo);
        Page<ConfProjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        if (result != null && !CollectionUtil.isEmpty(result.getRecords())) {
            for (ConfProjectVo vo : result.getRecords()) {
                vo.setProjectNameAndNumber(vo.getProjectName() + "" + vo.getProjectNumber());
                // vo.setProjectBudgetWithMoneyType(vo.getProjectBudget()+""
                // +SpringUtils.getBean(DictService.class).getDictLabel("CONTRACT_CURRENCY",
                // vo.getProjectMoneyType()+""));
            }
        }
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean updateStauts(ConfProjectBo bo) {
        ConfProject update = new ConfProject();
        update.setId(bo.getId());
        update.setStatus(Integer.parseInt(bo.getStatus()));
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 查询项目管理列表
     */
    @Override
    public List<ConfProjectVo> queryList(ConfProjectBo bo) {
        LambdaQueryWrapper<ConfProject> lqw = buildQueryWrapper(bo);
        lqw.or().eq(StringUtils.isNotBlank(bo.getProjectName()), ConfProject::getProjectName, bo.getProjectName());
        lqw.or().eq(StringUtils.isNotBlank(bo.getProjectNumber()), ConfProject::getProjectNumber,
            bo.getProjectNumber());
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ConfProject> buildQueryWrapper(ConfProjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfProject> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), ConfProject::getProjectName, bo.getProjectName());
        // lqw.eq(bo.getProjectType() != null, ConfProject::getProjectType,
        // bo.getProjectType());
        lqw.eq(StringUtils.isNotBlank(bo.getProjectNumber()), ConfProject::getProjectNumber, bo.getProjectNumber());
        lqw.eq(StringUtils.isNotEmpty(bo.getYwgk()), ConfProject::getYwgk, bo.getYwgk());
        lqw.eq(StringUtils.isNotEmpty(bo.getStatus()), ConfProject::getStatus, bo.getStatus());
        lqw.orderByDesc(ConfProject::getCreateTime);
        return lqw;
    }

    /**
     * 新增项目管理
     */
    @Override
    public Boolean insertByBo(ConfProjectBo bo) {
        ConfProject add = BeanUtil.toBean(bo, ConfProject.class);
        if (bo.getYwlxArray() != null && bo.getYwlxArray().size() > 0) {
            add.setYwlx(StringUtils.join(bo.getYwlxArray(), ","));
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改项目管理
     */
    @Override
    public Boolean updateByBo(ConfProjectBo bo) {
        ConfProject update = BeanUtil.toBean(bo, ConfProject.class);
        update.setYwlx(StringUtils.join(bo.getYwlxArray(), ","));
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfProject entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除项目管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
            DataDeleteEvent event =
                new DataDeleteEvent(this, DataDeleteEvent.TABLE_PROJECT, "" + ids.iterator().next());
            applicationEventPublisher.publishEvent(event);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
