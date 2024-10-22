package com.ruoyi.notify.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.notify.domain.AnnouncementSendModel;
import com.ruoyi.notify.domain.SysAnnouncementSend;

public interface ISysAnnouncementSendService extends IService<SysAnnouncementSend> {

    /**
     * 通过用户id查询用户通告阅读标记
     * @param userId 用户id
     * @return
     */
	public List<String> queryByUserId(String userId);
	
	/**
	 * 获取我的消息
	 * @param announcementSendModel
     * @param page 当前页数
	 * @return
	 */
	public Page<AnnouncementSendModel> getMyAnnouncementSendPage(Page<AnnouncementSendModel> page,AnnouncementSendModel announcementSendModel);

}
