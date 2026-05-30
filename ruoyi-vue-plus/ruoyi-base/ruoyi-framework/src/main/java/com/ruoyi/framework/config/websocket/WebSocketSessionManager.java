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

import lombok.extern.slf4j.Slf4j;
import javax.websocket.Session;

import org.springframework.scheduling.annotation.Async;

import com.ruoyi.common.utils.JsonUtils;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Slf4j
public class WebSocketSessionManager {
	//连接的websocket
	private static final ConcurrentHashMap<String, CopyOnWriteArrayList<Session>> userSessions = new ConcurrentHashMap<>();
	//待推送消息
    private static final ConcurrentHashMap<String, ScheduledFuture<?>> userTasks = new ConcurrentHashMap<>();
    //推送线程 
	private static final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(20); // 根据需要调整线程池大小

	public static void addUserSession(String token, Session session) {
		userSessions.computeIfAbsent(token, k -> new CopyOnWriteArrayList<>()).add(session);
	}

	public static void removeUserSession(String token, Session session) {
		CopyOnWriteArrayList<Session> sessions = userSessions.get(token);
		if (sessions != null) {
			sessions.remove(session);
			if (sessions.isEmpty()) {
				userSessions.remove(token);
			}
		}
	}
	
	//异步推送方法
	//推送需要延迟3秒推送，同一个3秒内不多次推送，防止过多信息打扰用户。
	public static void sendMessageToUser(String token, WebSocketMessage message) {
		
		// 移除之前的推送任务（如果存在）
        ScheduledFuture<?> previousTask = userTasks.remove(token);
        if (previousTask != null && !previousTask.isDone()) {
            previousTask.cancel(true);
        }

        // 创建一个新的推送任务
        ScheduledFuture<?> task = scheduler.schedule(() -> {
        	CopyOnWriteArrayList<Session> sessions = userSessions.get(token);
    		if (sessions != null) {
    			for (Session session : sessions) {
    				try {
    					session.getBasicRemote().sendText(JsonUtils.toJsonString(message));
    				} catch (IOException e) {
    					log.error("WebSocket 消息发送失败", e);
    				}
    			}
    		}
        }, 3, TimeUnit.SECONDS);

        // 将新任务与用户ID关联
        userTasks.put(token, task);
	}
}