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

package com.ruoyi.notify.service;

import java.util.HashMap;
import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.event.RegistrySuccessEvent;
import com.ruoyi.system.service.ISysConfigService;

@Service
public class UserRegistryEmailService {
	@Autowired
	private PushNotifyUtil pushNotifyUtil;
	@Autowired
	private ISysConfigService sysConfigService;
	
	@EventListener
	public void deleteDataListener(RegistrySuccessEvent event) {
		String systemName = sysConfigService.selectConfigByKey("company.systemName");
		String url = sysConfigService.selectConfigByKey("sys.email.url");
		
		Map<String,String> map = new HashMap<String,String>();
		map.put("password", event.getPassword());
		map.put("url", url);
		map.put("systemName", systemName);
		map.put("userName", event.getUserInfo().getUserName());
		
		pushNotifyUtil.sendMessage("USER_ADD", map, event.getUserInfo().getUserId().toString());
	}
}
