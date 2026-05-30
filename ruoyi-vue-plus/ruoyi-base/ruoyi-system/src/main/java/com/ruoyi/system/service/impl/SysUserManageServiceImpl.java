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

package com.ruoyi.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.bo.SysUserManageBo;
import com.ruoyi.system.domain.vo.SysUserManageVo;
import com.ruoyi.system.domain.SysUserManage;
import com.ruoyi.system.mapper.SysUserManageMapper;
import com.ruoyi.system.service.ISysUserManageService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户数据管辖功能Service业务层处理
 *
 * @author zhaoxinms
 * @date 2024-06-22
 */
@RequiredArgsConstructor
@Service
public class SysUserManageServiceImpl implements ISysUserManageService {

    private final SysUserManageMapper baseMapper;

    /**
     * 查询用户数据管辖功能
     */
    @Override
    public SysUserManageVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询用户数据管辖功能列表
     */
    @Override
    public TableDataInfo<SysUserManageVo> queryPageList(SysUserManageBo bo, PageQuery pageQuery) {
        QueryWrapper<SysUserManage> lqw = new QueryWrapper<SysUserManage>();
        lqw.like(StringUtils.isNotEmpty(bo.getManagerUserName()),"u1.nick_name", bo.getManagerUserName());
        lqw.like(StringUtils.isNotEmpty(bo.getManagedUserName()),"u2.nick_name", bo.getManagedUserName());
        lqw.eq("m.del_flag", 0);
        Page<SysUserManageVo> result = baseMapper.selectUserManageListData(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询用户数据管辖功能列表
     */
    @Override
    public List<SysUserManageVo> queryList(SysUserManageBo bo) {
        LambdaQueryWrapper<SysUserManage> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysUserManage> buildQueryWrapper(SysUserManageBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SysUserManage> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getManagerUser()), SysUserManage::getManagerUser, bo.getManagerUser());
        lqw.eq(StringUtils.isNotBlank(bo.getManagedUsers()), SysUserManage::getManagedUsers, bo.getManagedUsers());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), SysUserManage::getTitle, bo.getTitle());
        lqw.orderByDesc(SysUserManage::getUpdateTime);
        return lqw;
    }

    /**
     * 新增用户数据管辖功能
     */
    @Override
    public Boolean insertByBo(SysUserManageBo bo) {
        SysUserManage add = BeanUtil.toBean(bo, SysUserManage.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户数据管辖功能
     */
    @Override
    public Boolean updateByBo(SysUserManageBo bo) {
        SysUserManage update = BeanUtil.toBean(bo, SysUserManage.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysUserManage entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除用户数据管辖功能
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
