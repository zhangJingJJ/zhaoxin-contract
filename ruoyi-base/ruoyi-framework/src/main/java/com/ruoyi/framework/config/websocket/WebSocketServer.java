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

package com.ruoyi.framework.config.websocket;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Semaphore;
import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * websocket 消息处理
 */
@Component
@ServerEndpoint("/websocket/message/{token}")
public class WebSocketServer {
	@OnOpen 
	public void onOpen(Session session, @PathParam("token") String token) {
		WebSocketSessionManager.addUserSession(token, session);
		//System.out.println("New connection opened for token: " + token + " - " + session.getId());
	}

	@OnClose
	public void onClose(Session session, @PathParam("token") String token) {
		WebSocketSessionManager.removeUserSession(token, session);
		//System.out.println("Connection closed for token: " + token + " - " + session.getId());
	}

	@OnError
	public void onError(Session session, @PathParam("token") String token, Throwable throwable) {
		//System.out.println("Error in connection for token: " + token + " - " + session.getId());
	}

	@OnMessage
	public void onMessage(String message, Session session, @PathParam("token") String token) {
		//收到的消息一般是ping消息，什么都不做
	}
}