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

import lombok.extern.slf4j.Slf4j;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.spring.SpringUtils;

@Service
@Slf4j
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
			log.error("发送邮件失败", e);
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
			log.error("发送邮件失败", e);
		}
	}
}
