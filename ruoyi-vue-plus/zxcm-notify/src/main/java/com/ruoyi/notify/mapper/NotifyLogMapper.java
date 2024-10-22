package com.ruoyi.notify.mapper;

import com.ruoyi.notify.domain.NotifyLog;
import com.ruoyi.notify.domain.vo.NotifyLogVo;

import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

/**
 * 消息通知记录Mapper接口
 *
 * @author fanhuibin
 * @date 2022-07-22
 */
public interface NotifyLogMapper extends BaseMapperPlus<NotifyLogMapper, NotifyLog, NotifyLogVo> {

	@InterceptorIgnore(tenantLine = "true")
	@Update("update notify_log set remarks = #{remarks} where id = #{id}")
	public void updateInAllTenant(String id, String remarks);
}
