package com.ruoyi.notify.handle.impl;

import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.dromara.sms4j.api.SmsBlend;
import org.dromara.sms4j.api.callback.CallBack;
import org.dromara.sms4j.api.entity.SmsResponse;
import org.dromara.sms4j.core.factory.SmsFactory;
import org.springframework.scheduling.annotation.Async;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.notify.config.ReadConfig;
import com.ruoyi.notify.domain.NotifyLog;
import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.handle.ISendMsgHandle;
import com.ruoyi.notify.mapper.NotifyLogMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @Description: 短信发送
 * @author: jeecg-boot
 */
@Slf4j
public class SmsSendMsgHandle implements ISendMsgHandle {

	ISysUserService sysUserService = SpringUtils.getBean("sysUserServiceImpl");
	NotifyLogMapper notifyMapper = SpringUtils.getBean("notifyLogMapper");
	ReadConfig config = SpringUtils.getBean("readConfig");

	@Override
	@Async
	public void SendMsg(NotifyTemplate template, String id, String templateCode, Map<String, String> map, String es_receiver, String es_title, String es_content) {

		String smsEnable = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.sms.enable");
		if (StringUtils.isNotEmpty(smsEnable) && smsEnable.equals("true")) {

			SysUser user = sysUserService.selectUserById(Long.valueOf(es_receiver));
			if (StringUtils.isNotEmpty(user.getPhonenumber())) {
				config.sendTencentMessage(templateCode, user.getPhonenumber(), map, new CallBack() {
					@Override
					public void callBack(SmsResponse smsResponse) {
						NotifyLog log = notifyMapper.selectById(id);
						log.setRemarks(JSONUtil.toJsonStr(smsResponse));
						notifyMapper.updateInAllTenant(log.getId().toString(), log.getRemarks());
					}
				});
				
//				String url = "http://api.hnjmxy.cn/Version1/Message/SendMsg?app_key=fwoa&smsContent="+es_content+"&mobile="+user.getPhonenumber();
//				CloseableHttpResponse response = null;
//		        CloseableHttpClient httpClient = HttpClients.createDefault();
//		        HttpGet httpGet = new HttpGet(url);
//		        String result = null;
//		        try {
//		            response = httpClient.execute(httpGet);
//		            HttpEntity entity = response.getEntity();
//		            result = EntityUtils.toString(entity, "UTF-8");
//		            
//		            NotifyLog log = notifyMapper.selectById(id);
//		            log.setRemarks(result);
//		            notifyMapper.updateById(log);
//		        } catch (Exception e) { 
//		            e.printStackTrace();
//		            throw new RuntimeException(e.getMessage(), e);
//		        }
			} else {
				throw new ServiceException(user.getUserName() + "未配置手机号");
			}
		} else {
			throw new ServiceException("短信功能未启用");
		}
	}

}
