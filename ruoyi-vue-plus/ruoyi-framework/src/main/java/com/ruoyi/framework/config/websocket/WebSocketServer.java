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