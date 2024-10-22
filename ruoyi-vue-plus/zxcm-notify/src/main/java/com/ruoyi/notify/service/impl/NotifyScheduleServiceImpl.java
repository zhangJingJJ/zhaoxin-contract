package com.ruoyi.notify.service.impl;

import cn.hutool.core.bean.BeanUtil;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.notify.domain.bo.NotifyScheduleBo;
import com.ruoyi.notify.domain.vo.NotifyScheduleVo;
import com.ruoyi.notify.domain.NotifySchedule;
import com.ruoyi.notify.mapper.NotifyScheduleMapper;
import com.ruoyi.notify.service.INotifyScheduleService;
import com.ruoyi.system.mapper.SysUserMapper;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

/**
 * 消息推送计划任务Service业务层处理
 *
 * @author ruoyi
 * @date 2023-06-20
 */
@RequiredArgsConstructor
@Service
public class NotifyScheduleServiceImpl implements INotifyScheduleService {

    private final NotifyScheduleMapper baseMapper;
    private final SysUserMapper sysUserMapper;

    /**
     * 查询消息推送计划任务
     */
    @Override
    public NotifyScheduleVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询消息推送计划任务列表
     */
    @Override
    public TableDataInfo<NotifyScheduleVo> queryPageList(NotifyScheduleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<NotifySchedule> lqw = buildQueryWrapper(bo);
        Page<NotifyScheduleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        
        List<SysUser> users = sysUserMapper.selectList();
        Map<Long, SysUser> map = users.stream().collect(Collectors.toMap(SysUser::getUserId, SysUser -> SysUser));
        for(int i=0;i<result.getRecords().size();i++) {
        	NotifyScheduleVo vo = result.getRecords().get(i);
        	if( vo.getToUsers()!=null && StringUtils.isNotEmpty(vo.getToUsers())) {
        		String[] toUsers = vo.getToUsers().split(",");
        		String  toUserNames = "";
        		for(String s : toUsers) {
        			if(map.containsKey(Long.valueOf(s))) {
        				toUserNames+=map.get(Long.valueOf(s)).getNickName()+",";
        			}
        		}
        		if(StringUtils.isNotEmpty(toUserNames)) {
        			vo.setToUsersName(toUserNames.substring(0, toUserNames.length()-1));
        		}
        	}
        	Date date = new Date();
        	vo.setRange(this.getDateRange(date, vo.getSpanTime()));
        }
        
        return TableDataInfo.build(result);
    }

    /**
     * 查询消息推送计划任务列表
     */
    @Override
    public List<NotifyScheduleVo> queryList(NotifyScheduleBo bo) {
        LambdaQueryWrapper<NotifySchedule> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<NotifySchedule> buildQueryWrapper(NotifyScheduleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<NotifySchedule> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getBizType()), NotifySchedule::getBizType, bo.getBizType());
        lqw.eq(StringUtils.isNotBlank(bo.getTemplateCode()), NotifySchedule::getTemplateCode, bo.getTemplateCode());
        lqw.eq(bo.getSpanTime() != null, NotifySchedule::getSpanTime, bo.getSpanTime());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), NotifySchedule::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), NotifySchedule::getTenantId, bo.getTenantId());
        //lqw.orderByDesc(NotifySchedule::getUpdateTime);
        return lqw;
    }

    /**
     * 新增消息推送计划任务
     */
    @Override
    public Boolean insertByBo(NotifyScheduleBo bo) {
        NotifySchedule add = BeanUtil.toBean(bo, NotifySchedule.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改消息推送计划任务
     */
    @Override
    public Boolean updateByBo(NotifyScheduleBo bo) {
        NotifySchedule update = BeanUtil.toBean(bo, NotifySchedule.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(NotifySchedule entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除消息推送计划任务
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
    
    //与某个日期相差多少天的时间范围。
    @Override
  	public List<Date> getDateRange(Date date, long spanTime){
  		Long smallTime = spanTime;
  		Long bigTime = spanTime ;
  		if(spanTime > 0) {
  			//spanTime大于0就查询 spanTime-1 --- spanTime天的数据
  			smallTime = spanTime - 1 ;
  			bigTime = spanTime  ;
  		}
  		
  		if(spanTime < 0) {
  			//spanTime小于0就查询 spanTime  ---  spanTime+1   天的数据
  			smallTime = spanTime;
  			bigTime = spanTime + 1;
  		}
  		Date smallDate = DateUtils.getStepBeforeDay(date, -smallTime.intValue());
  		Date bigDate = DateUtils.getStepBeforeDay(date, -bigTime.intValue());
  		List<Date> result = new ArrayList<Date>();
  		result.add(smallDate);
  		result.add(bigDate);
  		return result;
  	}
}
