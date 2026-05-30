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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.DataBaseHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.template.domain.TemplateClauseType;
import com.ruoyi.template.domain.bo.TemplateClauseTypeBo;
import com.ruoyi.template.domain.vo.TemplateClauseTypeVo;
import com.ruoyi.template.mapper.TemplateClauseTypeMapper;
import com.ruoyi.template.service.ITemplateClauseTypeService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 模板条款类型Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-08-08
 */
@RequiredArgsConstructor
@Service
public class TemplateClauseTypeServiceImpl implements ITemplateClauseTypeService {

    private final TemplateClauseTypeMapper baseMapper;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询模板条款类型
     */
    @Override
    public TemplateClauseTypeVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询模板条款类型列表
     */
    @Override
    public TableDataInfo<TemplateClauseTypeVo> queryPageList(TemplateClauseTypeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TemplateClauseType> lqw = buildQueryWrapper(bo);
        Page<TemplateClauseTypeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        if (result != null && CollectionUtil.isNotEmpty(result.getRecords())) {
            Map<String, SysUser> sysUserMap = new HashMap<String, SysUser>();
            SysUser sysUser = null;
            for (TemplateClauseTypeVo vo : result.getRecords()) {
                if (sysUserMap.containsKey(vo.getCreateBy())) {
                    sysUser = sysUserMap.get(vo.getCreateBy());
                } else {
                    sysUser = sysUserService.selectUserByUserName(vo.getCreateBy());
                }
                vo.setCreateByName(sysUser.getNickName());
            }
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询模板条款类型列表
     */
    @Override
    public List<TemplateClauseTypeVo> queryList(TemplateClauseTypeBo bo) {
        LambdaQueryWrapper<TemplateClauseType> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TemplateClauseType> buildQueryWrapper(TemplateClauseTypeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TemplateClauseType> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getClauseTypeName()), TemplateClauseType::getClauseTypeName,
            bo.getClauseTypeName());
        lqw.eq(StringUtils.isNotBlank(bo.getClauseTypeCode()), TemplateClauseType::getClauseTypeCode,
            bo.getClauseTypeCode());
        // lqw.orderByDesc(TemplateClauseType::getUpdateTime);
        lqw.orderByAsc(TemplateClauseType::getSorting);
        return lqw;
    }

    /**
     * 新增模板条款类型
     */
    @Override
    public Boolean insertByBo(TemplateClauseTypeBo bo) {
        TemplateClauseType add = BeanUtil.toBean(bo, TemplateClauseType.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改模板条款类型
     */
    @Override
    public Boolean updateByBo(TemplateClauseTypeBo bo) {
        TemplateClauseType update = BeanUtil.toBean(bo, TemplateClauseType.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TemplateClauseType entity) {
        LambdaQueryWrapper<TemplateClauseType> lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateClauseType::getClauseTypeName, entity.getClauseTypeName());
        if (StringUtils.isNotBlank(entity.getId())) {
            lqw.ne(TemplateClauseType::getId, entity.getId());
        }
        if (CollectionUtil.isNotEmpty(baseMapper.selectVoList(lqw))) {
            throw new ServiceException("条款类型名称已存在");
        }

        lqw = Wrappers.lambdaQuery();
        lqw.eq(TemplateClauseType::getClauseTypeCode, entity.getClauseTypeCode());
        if (StringUtils.isNotBlank(entity.getId())) {
            lqw.ne(TemplateClauseType::getId, entity.getId());
        }
        if (CollectionUtil.isNotEmpty(baseMapper.selectVoList(lqw))) {
            throw new ServiceException("条款类型编号已存在");
        }
    }

    /**
     * 批量删除模板条款类型
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
            LambdaQueryWrapper<TemplateClauseType> lqw = Wrappers.lambdaQuery();
            lqw.in(TemplateClauseType::getId, ids);
            if (DataBaseHelper.isMySql()) {
                lqw.exists(
                    " SELECT " + " 1 " + "FROM " + " TEMPLATE_CLAUSE " + "WHERE " + " TEMPLATE_CLAUSE.DEL_FLAG = 0 "
                        + "AND TEMPLATE_CLAUSE.CLAUST_TYPE_ID = TEMPLATE_CLAUSE_TYPE.ID  ");
            } else if (DataBaseHelper.isOracle()) {
                lqw.exists(
                    " SELECT " + " 1 " + "FROM " + " TEMPLATE_CLAUSE " + "WHERE " + " TEMPLATE_CLAUSE.DEL_FLAG = 0 "
                        + "AND TEMPLATE_CLAUSE.CLAUST_TYPE_ID = TEMPLATE_CLAUSE_TYPE.\"ID\"  ");
            }

            boolean used = baseMapper.exists(lqw);
            if (used) {
                throw new ServiceException("条款类型已经被使用不可删除");
            }
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public List<TemplateClauseTypeVo> getAllClauseType() {
        LambdaQueryWrapper<TemplateClauseType> lqw = Wrappers.lambdaQuery();
        lqw.orderByDesc(TemplateClauseType::getUpdateTime);
        return baseMapper.selectVoList(lqw);
    }
}
