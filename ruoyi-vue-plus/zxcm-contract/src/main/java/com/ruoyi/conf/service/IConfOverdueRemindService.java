package com.ruoyi.conf.service;

import java.util.Date;

import com.ruoyi.conf.domain.CurrentOverdueRemind;
import com.ruoyi.conf.domain.bo.ConfOverdueRemindBo;
import com.ruoyi.conf.domain.vo.ConfOverdueRemindVo;

/**
 * 超期提醒Service接口
 *
 * @author xiaolei
 * @date 2022-07-24
 */
public interface IConfOverdueRemindService {

    /**
     * 查询超期提醒
     */
    ConfOverdueRemindVo queryByTaskType(Long taskType);

    /**
     * 修改超期提醒
     */
    Boolean insertByBo(ConfOverdueRemindBo bo);

    /**
     * 修改超期提醒
     */
    Boolean updateByBo(ConfOverdueRemindBo bo);

    /**
     * 根据任务类型和任务截止时间和当前系统时间来获取当前处于的提醒级别
     */
    CurrentOverdueRemind getCurrentTimeWithLevel(Long taskType, Date taskDeadline);
}
