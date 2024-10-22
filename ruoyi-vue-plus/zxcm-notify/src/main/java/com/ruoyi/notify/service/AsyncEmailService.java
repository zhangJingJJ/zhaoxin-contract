package com.ruoyi.notify.service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.spring.SpringUtils;

@Service
public class AsyncEmailService {

	@Async
	public void sendEmail(String from, String to, String subject, String content) {
		JavaMailSender mailSender = (JavaMailSender) SpringUtils.getBean("mailSender");
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper;
		try {
			helper = new MimeMessageHelper(message, true);

			// 设置发送方邮箱地址
			helper.setFrom(from);
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(content, true);
			mailSender.send(message);
		} catch (MessagingException e) {
			e.printStackTrace();
		}
	}
	
	@Async
	public void sendTestEmail() {
		String from = SpringUtils.getBean(Environment.class).getProperty("spring.mail.username");
		JavaMailSender mailSender = (JavaMailSender) SpringUtils.getBean("mailSender");
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper;
		try {
			helper = new MimeMessageHelper(message, true);

			// 设置发送方邮箱地址
			helper.setFrom(from);
			helper.setTo(from);
			helper.setSubject("合同管理系统邮件测试");
			helper.setText("恭喜您，邮件发送成功。", true);
			mailSender.send(message);
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
