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
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.TSigningSubject;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.ContactInfo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.TSigningSubjectMapper;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.framework.event.DataDeleteEvent;
import com.ruoyi.system.mapper.SysUserMapper;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 签约主体Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */
@RequiredArgsConstructor
@Service
public class TSigningSubjectServiceImpl implements ITSigningSubjectService {

    private final TSigningSubjectMapper baseMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private SysUserMapper sysUserMapper;
    /**
     * 签约主体不可用
     */
    private static final String DISABLED = "1";

    /**
     * 查询签约主体
     */
    @Override
    public TSigningSubjectVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询签约主体列表
     */
    @Override
    public TableDataInfo<TSigningSubjectVo> queryPageList(TSigningSubjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TSigningSubject> lqw = buildQueryWrapper(bo);
        Page<TSigningSubjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        // 默认返回的联系人是当前登录人
        for (TSigningSubjectVo vo : result.getRecords()) {
            List<ContactInfo> list = new ArrayList<>();
            ContactInfo info = new ContactInfo();
            SysUser user = sysUserMapper.selectById(LoginHelper.getLoginUser().getUserId());
            info.setName(user.getNickName());
            info.setEmail(user.getEmail());
            info.setTel(user.getPhonenumber());
            info.setKey(user.getUserId().toString());
            info.setRemarks("sysUser");
            list.add(info);

            vo.setContacts(JsonUtil.getObjectToString(list));
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询签约主体列表
     */
    @Override
    public List<TSigningSubjectVo> queryList(TSigningSubjectBo bo) {
        LambdaQueryWrapper<TSigningSubject> lqw = buildQueryWrapper(bo);
        List<TSigningSubjectVo> queryList = baseMapper.selectVoList(lqw);
        for (TSigningSubjectVo vo : queryList) {
            vo.setDisabled(DISABLED.equals(vo.getStatus()) ? true : false);
        }
        return queryList;
    }

    private LambdaQueryWrapper<TSigningSubject> buildQueryWrapper(TSigningSubjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TSigningSubject> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getSigningSubjectCode()), TSigningSubject::getSigningSubjectCode,
         bo.getSigningSubjectCode());
        lqw.like(StringUtils.isNotBlank(bo.getSigningSubjectName()), TSigningSubject::getSigningSubjectName,
            bo.getSigningSubjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getBusinessStatus()), TSigningSubject::getBusinessStatus,
            bo.getBusinessStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), TSigningSubject::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getUscc()), TSigningSubject::getUscc, bo.getUscc());
        lqw.like(StringUtils.isNotBlank(bo.getContacts()), TSigningSubject::getContacts, bo.getContacts());
        lqw.orderByDesc(TSigningSubject::getCreateTime);
        return lqw;
    }

    /**
     * 新增签约主体
     */
    @Override
    public Boolean insertByBo(TSigningSubjectBo bo) {
        TSigningSubject add = BeanUtil.toBean(bo, TSigningSubject.class);
        if (add.getForever() == 1) {
            add.setBusinessEndDate(null);
        }
        validEntityBeforeSave(add);
        add.setCreateBy("admin");
        add.setUpdateBy("admin");
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改签约主体
     */
    @Override
    public Boolean updateByBo(TSigningSubjectBo bo) {
        TSigningSubject update = BeanUtil.toBean(bo, TSigningSubject.class);
        validEntityBeforeSave(update);
        Integer result = baseMapper.updateById(update);
        if (update.getForever() == 1) {
            result = baseMapper.updateSetDateNull(bo.getId());
        }
        return result > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TSigningSubject entity) {
        boolean nameExist = false;
        boolean codeExist = false;
        if (StringUtils.isBlank(entity.getId())) {
            nameExist = baseMapper.exists(new LambdaQueryWrapper<TSigningSubject>()
                .eq(TSigningSubject::getSigningSubjectName, entity.getSigningSubjectName())
                .eq(TSigningSubject::getDelFlag, "0"));
            // codeExist = baseMapper.exists(new LambdaQueryWrapper<TSigningSubject>().
            // eq(TSigningSubject::getSigningSubjectCode, entity.getSigningSubjectCode()).
            // eq(TSigningSubject::getDelFlag, "0"));
        } else {
            nameExist = baseMapper.exists(new LambdaQueryWrapper<TSigningSubject>()
                .eq(TSigningSubject::getSigningSubjectName, entity.getSigningSubjectName())
                .eq(TSigningSubject::getDelFlag, "0").ne(TSigningSubject::getId, entity.getId()));
            // codeExist = baseMapper.exists(new LambdaQueryWrapper<TSigningSubject>().
            // eq(TSigningSubject::getSigningSubjectCode, entity.getSigningSubjectCode()).
            // eq(TSigningSubject::getDelFlag, "0").
            // ne(TSigningSubject::getId, entity.getId()));
        }
        if (nameExist) {
            throw new ServiceException("当前签约主体名称已存在");
        } else if (codeExist) {
            throw new ServiceException("当前签约主体编号已存在");
        }
    }

    /**
     * 批量删除签约主体
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
            DataDeleteEvent event =
                new DataDeleteEvent(this, DataDeleteEvent.TABLE_SUBJECT, "" + ids.iterator().next());
            applicationEventPublisher.publishEvent(event);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public int updateStatus(TSigningSubjectBo bo) {
        TSigningSubject update = BeanUtil.toBean(bo, TSigningSubject.class);
        return baseMapper.updateById(update);
    }

}
