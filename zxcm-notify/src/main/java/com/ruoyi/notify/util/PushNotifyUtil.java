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

package com.ruoyi.notify.util;

import lombok.extern.slf4j.Slf4j;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.notify.domain.NotifyLog;
import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.domain.bo.NotifyLogBo;
import com.ruoyi.notify.handle.ISendMsgHandle;
import com.ruoyi.notify.handle.enums.SendMsgStatusEnum;
import com.ruoyi.notify.handle.enums.SendMsgTypeEnum;
import com.ruoyi.notify.mapper.NotifyLogMapper;
import com.ruoyi.notify.service.INotifyLogService;
import com.ruoyi.notify.service.INotifyTemplateService;
import com.ruoyi.system.service.ISysConfigService;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

@Component
@Slf4j
public class PushNotifyUtil {

    @Autowired
    private INotifyLogService notifyLogService;
    @Autowired
    private NotifyLogMapper notifyLogMapper;

    @Autowired
    private INotifyTemplateService notifyTemplateService;

    @Autowired
    private Configuration freemarkerConfig;
    @Autowired
    private ISysConfigService sysConfigService;
    
    /**
     * @param msgType 消息类型 1短信 2邮件 3微信 4.系统消息 5.
     * @param templateCode    消息模板码
     * @param map     消息参数
     * @param sentTo  接收消息方
     */
    @Transactional
    public boolean sendMessage(String templateCode, Map<String, String> map, String sentTo) {
        if(StringUtils.isEmpty(sentTo)) {
        	return false;
        }
        
        //邮件中使用的参数
        String url = sysConfigService.selectConfigByKey("sys.email.url");
        map.put("url", url);
        
    	List<NotifyTemplate> notifyTemplate = notifyTemplateService.selectByCode(templateCode);
        NotifyLogBo sysMessage = new NotifyLogBo();
        if (notifyTemplate.size() > 0) {
            NotifyTemplate sysSmsTemplate = notifyTemplate.get(0);
            sysMessage.setType(sysSmsTemplate.getTemplateType());
            sysMessage.setReceiver(sentTo);
            //模板标题
            String title = sysSmsTemplate.getTemplateName();
            //模板内容
            String content = sysSmsTemplate.getTemplateContent();
            StringWriter stringWriter = new StringWriter();
            Template template = null;
            try {
                template = new Template("NotifyTemplate", content, freemarkerConfig);
                template.process(map, stringWriter);
            } catch (IOException e) {
                log.error("加载消息模板失败", e);
                return false;
            } catch (TemplateException e) {
                log.error("渲染消息模板失败", e);
                return false;
            }
            content = stringWriter.toString();
            sysMessage.setTitle(title);
            sysMessage.setContent(content);
            sysMessage.setParam(JSONObject.toJSONString(map));
            sysMessage.setSendTime(new Date());
            sysMessage.setSendStatus(SendMsgStatusEnum.WAIT.getCode());
            sysMessage.setSendNum(0l);
            if(notifyLogService.insertByBo(sysMessage)) {
            	
            	//实际的消息发送动作
            	//这里将来可以用计划任务改为计划任务实现
            	// 1.读取消息中心数据，只查询未发送的和发送失败不超过次数的
        		QueryWrapper<NotifyLog> queryWrapper = new QueryWrapper<NotifyLog>();
        		queryWrapper.eq("send_status", SendMsgStatusEnum.WAIT.getCode());
        		List<NotifyLog> sysMessages = notifyLogMapper.selectList(queryWrapper);
        		// 2.根据不同的类型走不通的发送实现类
        		for (NotifyLog notifyLog : sysMessages) {
        			ISendMsgHandle sendMsgHandle = null;
        			try {
        				if (sysMessage.getType().equals(SendMsgTypeEnum.EMAIL.getType())) {
        					sendMsgHandle = (ISendMsgHandle) Class.forName(SendMsgTypeEnum.EMAIL.getImplClass()).newInstance();
        				} else if (sysMessage.getType().equals(SendMsgTypeEnum.SMS.getType())) {
        					sendMsgHandle = (ISendMsgHandle) Class.forName(SendMsgTypeEnum.SMS.getImplClass()).newInstance();
        				} else if (sysMessage.getType().equals(SendMsgTypeEnum.WX.getType())) {
        					sendMsgHandle = (ISendMsgHandle) Class.forName(SendMsgTypeEnum.WX.getImplClass()).newInstance();
        				} else if(sysMessage.getType().equals(SendMsgTypeEnum.SYSTEM_MESSAGE.getType())){
        				    sendMsgHandle = (ISendMsgHandle) Class.forName(SendMsgTypeEnum.SYSTEM_MESSAGE.getImplClass()).newInstance();
        				}
        			} catch (Exception e) {
        				//log.error(e.getMessage(),e);
        			}
        			Long sendNum = notifyLog.getSendNum();
        			try {
                        if(null != sendMsgHandle){
                            sendMsgHandle.SendMsg(sysSmsTemplate, notifyLog.getId().toString(), templateCode, map, notifyLog.getReceiver(), notifyLog.getTitle(),
                            		notifyLog.getContent().toString());
                            //发送消息成功
                            notifyLog.setSendStatus(SendMsgStatusEnum.SUCCESS.getCode());
                        }
        			} catch (Exception e) {
        				//e.printStackTrace();
        				// 发送消息出现异常
        				notifyLog.setSendStatus(SendMsgStatusEnum.FAIL.getCode());
        				notifyLog.setRemarks(e.getMessage());
        			}
        			notifyLog.setSendNum(++sendNum);
        			// 发送结果回写到数据库
        			notifyLogMapper.updateById(notifyLog);
        		}
            	
				return true;
			}
        }
        return false;
    }

}
