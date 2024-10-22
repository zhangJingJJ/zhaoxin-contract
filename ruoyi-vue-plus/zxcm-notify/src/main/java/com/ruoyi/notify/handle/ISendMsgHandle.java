package com.ruoyi.notify.handle;

import java.util.Map;

import com.ruoyi.notify.domain.NotifyTemplate;

public interface ISendMsgHandle {

    /**
     * 发送信息
     */
	void SendMsg(NotifyTemplate template, String id, String templateCode, Map<String, String> map, String es_receiver, String es_title, String es_content);
}
