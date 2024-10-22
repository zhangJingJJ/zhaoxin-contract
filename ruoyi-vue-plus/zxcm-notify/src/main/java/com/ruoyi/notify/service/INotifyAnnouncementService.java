package com.ruoyi.notify.service;

public interface INotifyAnnouncementService {

	void updateSysAnnounReadFlag(String busType, String busId);

	/**
	 * 发消息
	 * @param fromUser
	 * @param toUser
	 * @param title
	 * @param msgContent
	 * @param setMsgCategory
	 */
	void sendSysAnnouncement(String fromUser, String toUser, String title, String msgContent, String setMsgCategory, String openPage, String busId );

}
