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

package com.ruoyi.workflow.engine.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.workflow.engine.entity.FlowDesignerEntity;
import com.ruoyi.workflow.engine.mapper.FlowDesignerMapper;
import com.ruoyi.workflow.engine.model.flowDesigner.PaginationFlowDesigner;
import com.ruoyi.workflow.engine.service.FlowDesignerService;


@Service
public class FlowDesignerServiceImpl extends ServiceImpl<FlowDesignerMapper, FlowDesignerEntity> implements FlowDesignerService {

    @Override
    public List<FlowDesignerEntity> getList(PaginationFlowDesigner pagination) {
        QueryWrapper<FlowDesignerEntity> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(pagination.getKeyword())) {
            queryWrapper.lambda().like(FlowDesignerEntity::getFullName, pagination.getKeyword());
        }
        if (StringUtils.isNotEmpty(pagination.getEnabledMark())) {
            queryWrapper.lambda().like(FlowDesignerEntity::getEnabledMark, pagination.getEnabledMark());
        }
        if (StringUtils.isNotEmpty(pagination.getFullName())) {
            queryWrapper.lambda().like(FlowDesignerEntity::getFullName, pagination.getFullName());
        }
        if (StringUtils.isNotEmpty(pagination.getCategory())) {
            queryWrapper.lambda().eq(FlowDesignerEntity::getCategory, pagination.getCategory());
        }
        queryWrapper.lambda().orderByAsc(FlowDesignerEntity::getSortCode);
        return this.list(queryWrapper);
    }

    @Override
    public FlowDesignerEntity getInfo(String id) throws ServiceException {
        QueryWrapper<FlowDesignerEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FlowDesignerEntity::getId, id);
        FlowDesignerEntity flowEngineEntity = this.getOne(queryWrapper);
        if (flowEngineEntity == null) {
            throw new ServiceException("未找到流程引擎");
        }
        return flowEngineEntity;
    }

    @Override
    public FlowDesignerEntity getInfoByEnCode(String enCode) throws ServiceException {
        QueryWrapper<FlowDesignerEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FlowDesignerEntity::getEnCode, enCode);
        FlowDesignerEntity flowEngineEntity = this.getOne(queryWrapper);
        if (flowEngineEntity == null) {
            throw new ServiceException("未找到流程引擎");
        }
        return flowEngineEntity;
    }

    @Override
    public boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<FlowDesignerEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FlowDesignerEntity::getFullName, fullName);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(FlowDesignerEntity::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<FlowDesignerEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FlowDesignerEntity::getEnCode, enCode);
        if (!StringUtils.isEmpty(id)) {
            queryWrapper.lambda().ne(FlowDesignerEntity::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    public void delete(FlowDesignerEntity entity) {
        this.removeById(entity.getId());
    }

    @Override
    public boolean update(String id, FlowDesignerEntity entity) {
        entity.setId(id);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(""+LoginHelper.getUserId());
        return this.updateById(entity);
    }

    @Override
    public void create(FlowDesignerEntity entity) {
        this.save(entity);
    }
}
