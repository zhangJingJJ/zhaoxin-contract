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
