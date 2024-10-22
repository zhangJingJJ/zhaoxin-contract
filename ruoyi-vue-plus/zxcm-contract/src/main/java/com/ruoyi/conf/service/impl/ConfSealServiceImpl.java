package com.ruoyi.conf.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfSeal;
import com.ruoyi.conf.domain.bo.ConfSealBo;
import com.ruoyi.conf.domain.vo.ConfSealVo;
import com.ruoyi.conf.mapper.ConfSealMapper;
import com.ruoyi.conf.service.IConfSealService;
import com.ruoyi.event.ChangeSealHeadEvent;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同印章Service业务层处理
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */
@RequiredArgsConstructor
@Service
public class ConfSealServiceImpl implements IConfSealService {

    private final ConfSealMapper baseMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    /**
     * 查询合同印章
     */
    @Override
    public ConfSealVo queryById(String id) {
        ConfSealVo vo = baseMapper.selectVoById(id);
        vo.setStampedByNameArray(JSONUtil.parseArray(vo.getStampedByIdPath()));
        return vo;
    }

    /**
     * 查询合同印章列表
     */
    @Override
    public TableDataInfo<ConfSealVo> queryPageList(ConfSealBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfSeal> lqw = buildQueryWrapper(bo);
        Page<ConfSealVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同印章列表
     */
    @Override
    public List<ConfSealVo> queryList(ConfSealBo bo) {
        LambdaQueryWrapper<ConfSeal> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ConfSeal> buildQueryWrapper(ConfSealBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getSealForm()), ConfSeal::getSealForm, bo.getSealForm());
        lqw.eq(StringUtils.isNotBlank(bo.getSigningSubjectId()), ConfSeal::getSigningSubjectId,
            bo.getSigningSubjectId());
        lqw.like(StringUtils.isNotBlank(bo.getSigningSubjectName()), ConfSeal::getSigningSubjectName,
            bo.getSigningSubjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getSealType()), ConfSeal::getSealType, bo.getSealType());
        lqw.like(StringUtils.isNotBlank(bo.getSealName()), ConfSeal::getSealName, bo.getSealName());
        lqw.eq(StringUtils.isNotBlank(bo.getStampedById()), ConfSeal::getStampedById, bo.getStampedById());
        lqw.like(StringUtils.isNotBlank(bo.getStampedByName()), ConfSeal::getStampedByName, bo.getStampedByName());
        lqw.eq(StringUtils.isNotBlank(bo.getCustodyDepartmentId()), ConfSeal::getCustodyDepartmentId,
            bo.getCustodyDepartmentId());
        lqw.like(StringUtils.isNotBlank(bo.getCustodyDepartmentName()), ConfSeal::getCustodyDepartmentName,
            bo.getCustodyDepartmentName());
        lqw.eq(StringUtils.isNotBlank(bo.getSealStatus()), ConfSeal::getSealStatus, bo.getSealStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ConfSeal::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ConfSeal::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ConfSeal::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同印章
     */
    @Override
    public Boolean insertByBo(ConfSealBo bo) {
        ConfSeal add = BeanUtil.toBean(bo, ConfSeal.class);
        String stampedByIdPath = bo.getStampedByNameArray().toString();
        add.setStampedByIdPath(stampedByIdPath);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同印章
     */
    @Override
    public Boolean updateByBo(ConfSealBo bo) {
        ConfSeal update = BeanUtil.toBean(bo, ConfSeal.class);

        ConfSeal oldSeal = this.baseMapper.selectById(bo.getId());

        if (!oldSeal.getSigningSubjectId().equals(bo.getSigningSubjectId())) {
            throw new ServiceException("印章的主体不允许变更");
        }
        if (!oldSeal.getSealType().equals(bo.getSealType())) {
            throw new ServiceException("印章的类型不允许变更");
        }

        String stampedByIdPath = bo.getStampedByNameArray().toString();
        update.setStampedByIdPath(stampedByIdPath);
        validEntityBeforeSave(update);
        ChangeSealHeadEvent event =
            new ChangeSealHeadEvent(this, update, ChangeSealHeadEvent.HEAD_CHANGE, oldSeal.getStampedById());
        applicationEventPublisher.publishEvent(event);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfSeal entity) {
        // 同一个主体下的同一个印章不能重复
        boolean exist =
            baseMapper.exists(new LambdaQueryWrapper<ConfSeal>().eq(ConfSeal::getSealForm, entity.getSealForm())
                .eq(ConfSeal::getSigningSubjectId, entity.getSigningSubjectId())
                .eq(ConfSeal::getSealType, entity.getSealType())
                .ne(ObjectUtil.isNotNull(entity.getId()), ConfSeal::getId, entity.getId()));
        if (exist) {
            throw new ServiceException("一个签约主体下的一种类型印章只能有一个");
        }
    }

    /**
     * 批量删除合同印章
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
            DataDeleteEvent event = new DataDeleteEvent(this, DataDeleteEvent.TABLE_SEAL, "" + ids.iterator().next());
            applicationEventPublisher.publishEvent(event);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 修改印章状态
     */
    @Override
    public int updateStatus(ConfSealBo bo) {
        ConfSeal update = BeanUtil.toBean(bo, ConfSeal.class);
        return baseMapper.updateById(update);
    }

    @EventListener
    public void deleteDataListener(DataDeleteEvent event) {
        if (event.getTable().equals(DataDeleteEvent.TABLE_SUBJECT)) {
            LambdaQueryWrapper<ConfSeal> lqw = Wrappers.lambdaQuery();
            lqw.eq(ConfSeal::getSigningSubjectId, event.getId());
            long count = this.baseMapper.selectCount(lqw);
            if (count > 0) {
                throw new ServiceException("删除失败！该签约主体下有印章，不能删除");
            }
        }
    }
}
