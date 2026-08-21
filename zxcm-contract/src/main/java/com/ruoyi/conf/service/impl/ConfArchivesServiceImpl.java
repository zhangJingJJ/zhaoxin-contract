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

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfArchives;
import com.ruoyi.conf.domain.bo.ConfArchivesBo;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;
import com.ruoyi.conf.mapper.ConfArchivesMapper;
import com.ruoyi.conf.service.IConfArchivesService;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 档案管理Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@RequiredArgsConstructor
@Service
public class ConfArchivesServiceImpl implements IConfArchivesService {

    private final ConfArchivesMapper baseMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    private final IConfBillRuleService confBillRuleService;

    /**
     * 查询档案管理
     */
    @Override
    public ConfArchivesVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询档案管理列表
     */
    @Override
    public TableDataInfo<ConfArchivesVo> queryPageList(ConfArchivesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfArchives> lqw = buildQueryWrapper(bo);
        Page<ConfArchivesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询档案管理列表
     */
    @Override
    public List<ConfArchivesVo> queryList(ConfArchivesBo bo) {
        LambdaQueryWrapper<ConfArchives> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ConfArchives> buildQueryWrapper(ConfArchivesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfArchives> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getArchivesName()), ConfArchives::getArchivesName, bo.getArchivesName());
        lqw.eq(bo.getArchivesYear() != null, ConfArchives::getArchivesYear, bo.getArchivesYear());
        lqw.eq(StringUtils.isNotBlank(bo.getArchivesCode()), ConfArchives::getArchivesCode, bo.getArchivesCode());
        lqw.eq(StringUtils.isNotBlank(bo.getArchivesClassified()), ConfArchives::getArchivesClassified,
            bo.getArchivesClassified());
        lqw.eq(StringUtils.isNotBlank(bo.getArchivesStorageLocation()), ConfArchives::getArchivesStorageLocation,
            bo.getArchivesStorageLocation());
        lqw.orderByDesc(ConfArchives::getUpdateTime);
        return lqw;
    }

    /**
     * 新增档案管理
     */
    @Override
    public Boolean insertByBo(ConfArchivesBo bo) {
        ConfArchives add = BeanUtil.toBean(bo, ConfArchives.class);
        validEntityBeforeSave(add);
        
        if(StringUtils.isEmpty(bo.getArchivesCode())) {
            Map<String, String> map = new HashMap<String, String>();
            String code = confBillRuleService.getBillNumber("ARCHIVE_RULE", map, false);
            add.setArchivesCode(code);
        }
        
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改档案管理
     */
    @Override
    public Boolean updateByBo(ConfArchivesBo bo) {
        ConfArchives update = BeanUtil.toBean(bo, ConfArchives.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfArchives entity) {
        boolean nameExist = false;
        boolean codeExist = false;
        if (StringUtils.isBlank(entity.getId())) {
            nameExist = baseMapper.exists(new LambdaQueryWrapper<ConfArchives>()
                .eq(ConfArchives::getArchivesName, entity.getArchivesName()).eq(ConfArchives::getDelFlag, "0"));
            codeExist = baseMapper.exists(new LambdaQueryWrapper<ConfArchives>()
                .eq(ConfArchives::getArchivesCode, entity.getArchivesCode()).eq(ConfArchives::getDelFlag, "0"));
        } else {
            nameExist = baseMapper.exists(
                new LambdaQueryWrapper<ConfArchives>().eq(ConfArchives::getArchivesName, entity.getArchivesName())
                    .eq(ConfArchives::getDelFlag, "0").ne(ConfArchives::getId, entity.getId()));
            codeExist = baseMapper.exists(
                new LambdaQueryWrapper<ConfArchives>().eq(ConfArchives::getArchivesCode, entity.getArchivesCode())
                    .eq(ConfArchives::getDelFlag, "0").ne(ConfArchives::getId, entity.getId()));
        }
        if (nameExist) {
            throw new ServiceException("当前档案名称已存在");
        } else if (codeExist) {
            throw new ServiceException("当前档案编号已存在");
        }
    }

    /**
     * 批量删除档案管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
            DataDeleteEvent event =
                new DataDeleteEvent(this, DataDeleteEvent.TABLE_ARCHIVE, "" + ids.iterator().next());
            applicationEventPublisher.publishEvent(event);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
