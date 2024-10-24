package com.ruoyi.framework.config.websocket;

import lombok.Data;

@Data
public class WebSocketMessage {
	String type; //消息分类
	String content;
	String title;
}
 