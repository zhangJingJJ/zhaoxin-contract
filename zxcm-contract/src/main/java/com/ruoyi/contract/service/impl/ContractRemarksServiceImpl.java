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

package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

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
import com.ruoyi.contract.domain.ContractRemarks;
import com.ruoyi.contract.domain.bo.ContractRemarksBo;
import com.ruoyi.contract.domain.vo.ContractRemarksVo;
import com.ruoyi.contract.mapper.ContractRemarksMapper;
import com.ruoyi.contract.service.IContractRemarksService;
import com.ruoyi.system.service.ISysUserService;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 合同备注Service业务层处理
 *
 * @author zhaoxinms
 * @date 2023-07-20
 */
@RequiredArgsConstructor
@Service
public class ContractRemarksServiceImpl implements IContractRemarksService {

    private final ContractRemarksMapper baseMapper;
    private final ISysUserService iSysUserService;

    /**
     * 查询合同备注
     */
    @Override
    public ContractRemarksVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询合同备注列表
     */
    @Override
    public TableDataInfo<ContractRemarksVo> queryPageList(ContractRemarksBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractRemarks> lqw = buildQueryWrapper(bo);
        Page<ContractRemarksVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询合同备注列表
     */
    @Override
    public List<ContractRemarksVo> queryList(ContractRemarksBo bo) {
        LambdaQueryWrapper<ContractRemarks> lqw = buildQueryWrapper(bo);
        List<ContractRemarksVo> list = baseMapper.selectVoList(lqw);
        for (ContractRemarksVo vo : list) {
            if (StringUtils.isNotEmpty(vo.getCreateUserId())) {
                SysUser user = iSysUserService.selectUserById(Long.valueOf(vo.getCreateUserId()));
                vo.setCreateUserName(user.getNickName());
            }
        }
        return list;
    }

    private LambdaQueryWrapper<ContractRemarks> buildQueryWrapper(ContractRemarksBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractRemarks> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getContractId() != null, ContractRemarks::getContractId, bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractRemarks::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getCreateBy()), ContractRemarks::getCreateBy, bo.getCreateBy());
        lqw.eq(bo.getCreateTime() != null, ContractRemarks::getCreateTime, bo.getCreateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getUpdateBy()), ContractRemarks::getUpdateBy, bo.getUpdateBy());
        lqw.eq(bo.getUpdateTime() != null, ContractRemarks::getUpdateTime, bo.getUpdateTime());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractRemarks::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractRemarks::getUpdateTime);
        return lqw;
    }

    /**
     * 新增合同备注
     */
    @Override
    public Boolean insertByBo(ContractRemarksBo bo) {
        ContractRemarks add = BeanUtil.toBean(bo, ContractRemarks.class);
        SysUser user = iSysUserService.selectUserById(Long.valueOf(LoginHelper.getUserId()));
        add.setCreateUserId(user.getUserId().toString());
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改合同备注
     */
    @Override
    public Boolean updateByBo(ContractRemarksBo bo) {
        ContractRemarks update = BeanUtil.toBean(bo, ContractRemarks.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractRemarks entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除合同备注
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            for (java.util.Iterator<Long> it = ids.iterator(); it.hasNext();) {
                ContractRemarks contractRemarks = baseMapper.selectById(it.next());
                if (!LoginHelper.getLoginUser().getUsername().equals(contractRemarks.getCreateBy())) {
                    throw new ServiceException("您不可以删除他人的数据！");
                }
            }
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
