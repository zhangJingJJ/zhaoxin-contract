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

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.notify.domain.SysAnnouncement;
import com.ruoyi.notify.domain.SysAnnouncementSend;
import com.ruoyi.notify.mapper.NotifyLogMapper;
import com.ruoyi.notify.mapper.SysAnnouncementMapper;
import com.ruoyi.notify.mapper.SysAnnouncementSendMapper;
import com.ruoyi.notify.service.INotifyAnnouncementService;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysUserService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class NotifyAnnouncementServiceImpl implements INotifyAnnouncementService{
	@Autowired
	private ISysUserService userService;
	@Autowired
	private SysAnnouncementMapper sysAnnouncementMapper;
	@Autowired
	private SysAnnouncementSendMapper sysAnnouncementSendMapper;
	
	
    /**通告对象类型（USER:指定用户，ALL:全体用户）*/
    public static final String MSG_TYPE_UESR  = "USER";
    public static final String MSG_TYPE_ALL  = "ALL";
    
    /**发布状态（0未发布，1已发布，2已撤销）*/
    public static final String NO_SEND  = "0";
    public static final String HAS_SEND  = "1";
    public static final String HAS_CANCLE  = "2";
    
    /**阅读状态（0未读，1已读）*/
    public static final String HAS_READ_FLAG  = "1";
    public static final String NO_READ_FLAG  = "0";
    
    /**优先级（L低，M中，H高）*/
    public static final String PRIORITY_L  = "L";
    public static final String PRIORITY_M  = "M";
    public static final String PRIORITY_H  = "H";
	
	@Override
	public void updateSysAnnounReadFlag(String busType, String busId) {
		SysAnnouncement announcement = sysAnnouncementMapper
				.selectOne(new QueryWrapper<SysAnnouncement>().eq("bus_type", busType).eq("bus_id", busId));
		if (announcement != null) {
			LoginUser sysUser = LoginHelper.getLoginUser();
			String userId = ""+sysUser.getUserId();
			LambdaUpdateWrapper<SysAnnouncementSend> updateWrapper = new UpdateWrapper().lambda();
			updateWrapper.set(SysAnnouncementSend::getReadFlag, NotifyAnnouncementServiceImpl.HAS_READ_FLAG);
			updateWrapper.set(SysAnnouncementSend::getReadTime, new Date());
			updateWrapper.last("where annt_id ='" + announcement.getId() + "' and user_id ='" + userId + "'");
			SysAnnouncementSend announcementSend = new SysAnnouncementSend();
			sysAnnouncementSendMapper.update(announcementSend, updateWrapper);
		}
	}
	
	/**
	 * 发消息
	 * @param fromUser
	 * @param toUser
	 * @param title
	 * @param msgContent
	 * @param setMsgCategory
	 */
	@Override
	public void sendSysAnnouncement(String fromUser, String toUser, String title, String msgContent, String setMsgCategory, String openPage, String busId) {
		SysAnnouncement announcement = new SysAnnouncement();
		announcement.setTitle(title);
		announcement.setMsgContent(msgContent);
		announcement.setSender(fromUser);
		announcement.setPriority(NotifyAnnouncementServiceImpl.PRIORITY_M);
		announcement.setMsgType(NotifyAnnouncementServiceImpl.MSG_TYPE_UESR);
		announcement.setSendStatus(NotifyAnnouncementServiceImpl.HAS_SEND);
		announcement.setSendTime(new Date());
		announcement.setMsgCategory(setMsgCategory);
		announcement.setDelFlag("0");
		announcement.setOpenPage(openPage);
		announcement.setBusId(busId);
		announcement.setOpenType("component");
		sysAnnouncementMapper.insert(announcement);
		// 2.插入用户通告阅读标记表记录
		String userId = toUser;
		String[] userIds = userId.split(",");
		String anntId = announcement.getId();
		for(int i=0;i<userIds.length;i++) {
			if(StringUtils.isNotEmpty(userIds[i])) {
				SysUser sysUser = userService.selectUserById(Long.valueOf(userIds[i]));
				if(sysUser==null) {
					continue;
				}
				SysAnnouncementSend announcementSend = new SysAnnouncementSend();
				announcementSend.setAnntId(anntId);
				announcementSend.setUserId(""+sysUser.getUserId());
				announcementSend.setReadFlag(NotifyAnnouncementServiceImpl.NO_READ_FLAG);
				sysAnnouncementSendMapper.insert(announcementSend);
				
				//TODO 实现websocket消息推送
				//				JSONObject obj = new JSONObject();
//				obj.put(WebsocketConst.MSG_CMD, WebsocketConst.CMD_USER);
//				obj.put(WebsocketConst.MSG_USER_ID, sysUser.getId());
//				obj.put(WebsocketConst.MSG_ID, announcement.getId());
//				obj.put(WebsocketConst.MSG_TXT, announcement.getTitile());
//				webSocket.sendMessage(sysUser.getId(), obj.toJSONString());
			}
		}

	}
}
