package com.ruoyi.notify.handle.impl;

import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.handle.ISendMsgHandle;
import com.ruoyi.notify.service.AsyncEmailService;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 邮箱发送信息
 */
@Slf4j
public class EmailSendMsgHandle implements ISendMsgHandle {

	@Override
	public void SendMsg(NotifyTemplate template, String id, String templateCode, Map<String, String> map, String es_receiver, String es_title, String es_content) {

		AsyncEmailService emailService = (AsyncEmailService) SpringUtils.getBean("asyncEmailService");
		ISysUserService sysUserService = SpringUtils.getBean("sysUserServiceImpl");
		
		String product = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("company.systemName");
		String emailEnable = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.email.enable");
		String from = SpringUtils.getBean(Environment.class).getProperty("spring.mail.username");
		
		if (StringUtils.isNotEmpty(emailEnable) && emailEnable.equals("true")) {
			String[] userIds = es_receiver.split(",");
			for (String s : userIds) {
				SysUser user = sysUserService.selectUserById(Long.valueOf(s));
				if(StringUtils.isEmpty(user.getEmail())) {
					continue;
				}
				
				emailService.sendEmail(from, user.getEmail(), product + "-" + es_title, es_content);
			}
		} 
	}
}
