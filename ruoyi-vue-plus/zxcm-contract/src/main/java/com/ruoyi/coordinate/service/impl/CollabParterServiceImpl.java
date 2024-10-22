package com.ruoyi.coordinate.service.impl;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.coordinate.domain.CollabParter;
import com.ruoyi.coordinate.domain.bo.CollabParterBo;
import com.ruoyi.coordinate.domain.vo.CollabParterVo;
import com.ruoyi.coordinate.mapper.CollabParterMapper;
import com.ruoyi.coordinate.service.ICollabParterService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CollabParterServiceImpl implements ICollabParterService {

    @Autowired
    private CollabParterMapper collabParterMapper;

    @Override
    public Boolean inertByBo(CollabParterBo bo) {
        CollabParter parter = BeanUtil.toBean(bo, CollabParter.class);
        parter.setDelFlag("0");
        boolean flag = collabParterMapper.insert(parter) > 0;
        return flag;
    }

    @Override
    public Boolean updateByBo(CollabParterBo bo) {
        CollabParter checker = BeanUtil.toBean(bo, CollabParter.class);
        checker.setDelFlag("0");
        Boolean flag = collabParterMapper.updateById(checker) > 0;
        return flag;
    }

    @Override
    public CollabParterVo getById(String id) {
        CollabParterVo vo = collabParterMapper.selectVoById(Long.valueOf(id));
        return vo;
    }

    @Override
    public TableDataInfo<CollabParterVo> queryPageList(CollabParterBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<CollabParter> lqw = buildQueryWrapper(bo);
        Page<CollabParterVo> result = collabParterMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return collabParterMapper.deleteBatchIds(ids) > 0;
    }

    private LambdaQueryWrapper<CollabParter> buildQueryWrapper(CollabParterBo bo) {
        LambdaQueryWrapper<CollabParter> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getStartUserId()), CollabParter::getStartUserId, bo.getStartUserId());
        lqw.like(StringUtils.isNotBlank(bo.getStartUserName()), CollabParter::getStartUserName, bo.getStartUserName());
        lqw.like(StringUtils.isNotBlank(bo.getSectorUserNames()), CollabParter::getSectorUserNames,
            bo.getSectorUserNames());
        lqw.like(StringUtils.isNotBlank(bo.getMinisterUserNames()), CollabParter::getMinisterUserNames,
            bo.getMinisterUserNames());
        return lqw;
    }

    public CollabParter selectCollabParter(String userId) {
        LambdaQueryWrapper<CollabParter> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(userId), CollabParter::getStartUserId, userId);
        List<CollabParterVo> list = collabParterMapper.selectVoList(lqw);
        if (list == null || list.size() == 0) {
            return null;
        }
        return list.get(0);
    }
}
