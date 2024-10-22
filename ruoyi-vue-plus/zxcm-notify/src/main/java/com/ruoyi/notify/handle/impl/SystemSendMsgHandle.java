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
import com.ruoyi.sync.service.impl.DingMessageService;
import com.taobao.api.ApiException;

import cn.hutool.json.JSONUtil;

/**
* @Description: 发送系统消息
* @Author: wangshuai
* @Date: 2022年3月22日 18:48:20
*/
public class SystemSendMsgHandle implements ISendMsgHandle {

    public static final String FROM_USER="system";
    
    DingMessageService dingMessageService = SpringUtils.getBean(DingMessageService.class);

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
        
        //推送钉钉消息
        try {
            dingMessageService.sendMessage(templateCode, es_receiver, es_title, es_content, template.getOpenPage(), map);
        } catch (ApiException e) {
            e.printStackTrace();
        }
        
        //推送websocket消息
        WebSocketMessage message = new WebSocketMessage();
        message.setTitle(es_title);
        message.setContent(es_content);
        message.setType(templateCode);
        WebSocketSessionManager.sendMessageToUser(es_receiver, message);
    }
}