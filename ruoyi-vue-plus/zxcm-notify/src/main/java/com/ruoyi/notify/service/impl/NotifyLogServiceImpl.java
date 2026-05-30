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

package com.ruoyi.notify.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.notify.domain.bo.NotifyLogBo;
import com.ruoyi.notify.domain.vo.NotifyLogVo;
import com.ruoyi.notify.domain.NotifyLog;
import com.ruoyi.notify.mapper.NotifyLogMapper;
import com.ruoyi.notify.service.INotifyLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 消息通知记录Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
@RequiredArgsConstructor
@Service
public class NotifyLogServiceImpl implements INotifyLogService {

    private final NotifyLogMapper baseMapper;

    /**
     * 查询消息通知记录
     */
    @Override
    public NotifyLogVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询消息通知记录列表
     */
    @Override
    public TableDataInfo<NotifyLogVo> queryPageList(NotifyLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<NotifyLog> lqw = buildQueryWrapper(bo);
        Page<NotifyLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询消息通知记录列表
     */
    @Override
    public List<NotifyLogVo> queryList(NotifyLogBo bo) {
        LambdaQueryWrapper<NotifyLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<NotifyLog> buildQueryWrapper(NotifyLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<NotifyLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), NotifyLog::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), NotifyLog::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiver()), NotifyLog::getReceiver, bo.getReceiver());
        lqw.eq(StringUtils.isNotBlank(bo.getParam()), NotifyLog::getParam, bo.getParam());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), NotifyLog::getContent, bo.getContent());
        lqw.eq(bo.getSendTime() != null, NotifyLog::getSendTime, bo.getSendTime());
        lqw.eq(StringUtils.isNotBlank(bo.getSendStatus()), NotifyLog::getSendStatus, bo.getSendStatus());
        lqw.eq(bo.getSendNum() != null, NotifyLog::getSendNum, bo.getSendNum());
        lqw.eq(StringUtils.isNotBlank(bo.getResult()), NotifyLog::getResult, bo.getResult());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), NotifyLog::getRemarks, bo.getRemarks());
        lqw.orderByDesc(NotifyLog::getCreateTime);
        return lqw;
    }

    /**
     * 新增消息通知记录
     */
    @Override
    public Boolean insertByBo(NotifyLogBo bo) {
        NotifyLog add = BeanUtil.toBean(bo, NotifyLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改消息通知记录
     */
    @Override
    public Boolean updateByBo(NotifyLogBo bo) {
        NotifyLog update = BeanUtil.toBean(bo, NotifyLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(NotifyLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除消息通知记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
