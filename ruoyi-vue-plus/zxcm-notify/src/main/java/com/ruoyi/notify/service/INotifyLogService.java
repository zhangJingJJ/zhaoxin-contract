package com.ruoyi.notify.service;

import com.ruoyi.notify.domain.NotifyLog;
import com.ruoyi.notify.domain.vo.NotifyLogVo;
import com.ruoyi.notify.domain.bo.NotifyLogBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 消息通知记录Service接口
 *
 * @author fanhuibin
 * @date 2022-07-22
 */
public interface INotifyLogService {

    /**
     * 查询消息通知记录
     */
    NotifyLogVo queryById(Long id);

    /**
     * 查询消息通知记录列表
     */
    TableDataInfo<NotifyLogVo> queryPageList(NotifyLogBo bo, PageQuery pageQuery);

    /**
     * 查询消息通知记录列表
     */
    List<NotifyLogVo> queryList(NotifyLogBo bo);

    /**
     * 修改消息通知记录
     */
    Boolean insertByBo(NotifyLogBo bo);

    /**
     * 修改消息通知记录
     */
    Boolean updateByBo(NotifyLogBo bo);

    /**
     * 校验并批量删除消息通知记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
