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

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.bo.SysErrLogBo;
import com.ruoyi.system.domain.vo.SysErrLogVo;
import com.ruoyi.system.domain.SysErrLog;
import com.ruoyi.system.mapper.SysErrLogMapper;
import com.ruoyi.system.service.ISysErrLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.Date;

/**
 * 错误日志Service业务层处理
 *
 * @author ruoyi
 * @date 2023-06-21
 */
@RequiredArgsConstructor
@Service
public class SysErrLogServiceImpl implements ISysErrLogService {

    private final SysErrLogMapper baseMapper;

    /**
     * 查询错误日志
     */
    @Override
    public SysErrLogVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }


    /**
     * 查询错误日志列表
     */
    @Override
    public List<SysErrLogVo> queryList(SysErrLogBo bo) {
        LambdaQueryWrapper<SysErrLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SysErrLog> buildQueryWrapper(SysErrLogBo bo) {
        LambdaQueryWrapper<SysErrLog> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getClassName()), SysErrLog::getClassName, bo.getClassName());
        lqw.like(StringUtils.isNotBlank(bo.getMethodName()), SysErrLog::getMethodName, bo.getMethodName());
        lqw.like(StringUtils.isNotBlank(bo.getExceptionName()), SysErrLog::getExceptionName, bo.getExceptionName());
        lqw.eq(StringUtils.isNotBlank(bo.getErrMsg()), SysErrLog::getErrMsg, bo.getErrMsg());
        lqw.eq(StringUtils.isNotBlank(bo.getStackTrace()), SysErrLog::getStackTrace, bo.getStackTrace());
        return lqw;
    }

    /**
     * 新增错误日志
     */
    @Override
    public Boolean insertByBo(SysErrLogBo bo) {
        SysErrLog add = BeanUtil.toBean(bo, SysErrLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改错误日志
     */
    @Override
    public Boolean updateByBo(SysErrLogBo bo) {
        SysErrLog update = BeanUtil.toBean(bo, SysErrLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SysErrLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除错误日志
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    //删除以前的日志
    @Override
    public int deleteBeforeData(int day) {
    	Date date = DateUtils.getStepBeforeDay(new Date(), day);
    	LambdaQueryWrapper<SysErrLog> queryWrapper = new LambdaQueryWrapper<SysErrLog>();
        queryWrapper.lt(SysErrLog::getCreateTime, date);
    	return baseMapper.delete(queryWrapper);
    }
}
