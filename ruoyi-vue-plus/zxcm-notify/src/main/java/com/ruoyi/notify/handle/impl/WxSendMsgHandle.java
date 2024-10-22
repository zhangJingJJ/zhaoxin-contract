package com.ruoyi.notify.handle.impl;

import java.util.Map;

import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.handle.ISendMsgHandle;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 发微信消息模板
 * @author: jeecg-boot
 */
@Slf4j
public class WxSendMsgHandle implements ISendMsgHandle {

	@Override
	public void SendMsg(NotifyTemplate template, String id, String templateCode, Map<String, String> map, String es_receiver, String es_title, String es_content) {
		// TODO Auto-generated method stub
		log.info("发微信消息模板");
	}

}
