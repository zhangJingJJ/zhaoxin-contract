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

package com.ruoyi.notify.handle.impl;

import java.util.Map;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.framework.config.websocket.WebSocketMessage;
import com.ruoyi.framework.config.websocket.WebSocketSessionManager;
import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.handle.ISendMsgHandle;
import com.ruoyi.notify.mapper.NotifyLogMapper;
import com.ruoyi.notify.service.INotifyAnnouncementService;
import com.ruoyi.notify.service.impl.NotifyAnnouncementServiceImpl;

import cn.hutool.json.JSONUtil;

/**
* @Description: 发送系统消息
* @Author: wangshuai
* @Date: 2022年3月22日 18:48:20 
*/
public class SystemSendMsgHandle implements ISendMsgHandle {

    public static final String FROM_USER="system";
    
    @Override
    public void SendMsg(NotifyTemplate template, String id, String templateCode, Map<String, String> map, String es_receiver, String es_title, String es_content) {
        if(StringUtils.isEmpty(es_receiver)){
            throw  new ServiceException("被发送人不能为空");
        }
        INotifyAnnouncementService notify = SpringUtils.getBean(NotifyAnnouncementServiceImpl.class);
        
        String contractId = "";
        if(map.containsKey("objId")) {
            contractId = map.get("objId");
        }
        
        notify.sendSysAnnouncement(FROM_USER, es_receiver, es_title, es_content, "2",template.getOpenPage(), contractId);
        
        //推送websocket消息
        WebSocketMessage message = new WebSocketMessage();
        message.setTitle(es_title);
        message.setContent(es_content);
        message.setType(templateCode);
        WebSocketSessionManager.sendMessageToUser(es_receiver, message);
    }
}