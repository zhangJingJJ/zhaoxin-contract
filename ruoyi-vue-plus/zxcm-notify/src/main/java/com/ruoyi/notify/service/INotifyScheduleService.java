package com.ruoyi.notify.service;

import com.ruoyi.notify.domain.NotifySchedule;
import com.ruoyi.notify.domain.vo.NotifyScheduleVo;
import com.ruoyi.notify.domain.bo.NotifyScheduleBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.Date;
import java.util.List;

/**
 * 消息推送计划任务Service接口
 *
 * @author ruoyi
 * @date 2023-06-20
 */
public interface INotifyScheduleService {

    /**
     * 查询消息推送计划任务
     */
    NotifyScheduleVo queryById(String id);

    /**
     * 查询消息推送计划任务列表
     */
    TableDataInfo<NotifyScheduleVo> queryPageList(NotifyScheduleBo bo, PageQuery pageQuery);

    /**
     * 查询消息推送计划任务列表
     */
    List<NotifyScheduleVo> queryList(NotifyScheduleBo bo);

    /**
     * 修改消息推送计划任务
     */
    Boolean insertByBo(NotifyScheduleBo bo);

    /**
     * 修改消息推送计划任务
     */
    Boolean updateByBo(NotifyScheduleBo bo);

    /**
     * 校验并批量删除消息推送计划任务信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

	List<Date> getDateRange(Date date, long spanTime);
}
