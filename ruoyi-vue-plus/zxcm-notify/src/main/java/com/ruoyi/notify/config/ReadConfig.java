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

package com.ruoyi.notify.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.dromara.sms4j.api.SmsBlend;
import org.dromara.sms4j.api.callback.CallBack;
import org.dromara.sms4j.api.entity.SmsResponse;
import org.dromara.sms4j.core.datainterface.SmsReadConfig;
import org.dromara.sms4j.core.factory.SmsFactory;
import org.dromara.sms4j.provider.config.BaseConfig;
import org.dromara.sms4j.tencent.config.TencentConfig;
import org.springframework.stereotype.Component;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.service.ISysConfigService;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

@Component
public class ReadConfig implements SmsReadConfig {
    @Override
    public BaseConfig getSupplierConfig(String configId) {
    	List<BaseConfig> configs = this.getSupplierConfigList();
    	for(BaseConfig config:configs) {
    		if(config.getConfigId().equals(configId)) {
    			return config;
    		}
    	}
    	
        return null;
    }

    @Override
    public List<BaseConfig> getSupplierConfigList() {
    	String sms = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.sms.tencentSMS");
    	JSONObject smsObject = JSONUtil.parseObj(sms);
    	//具体配置方式请参考文档
    	//https://sms4j.com/doc3/supplierConfig.html#%E5%90%88%E4%B8%80%E7%9F%AD%E4%BF%A1-unisms
    	TencentConfig config = new TencentConfig();
    	config.setConfigId("tencentSMS");
        //您的accessKey
        config.setAccessKeyId(smsObject.getStr("accessKeyId"));
        //您的accessKeySecret
        config.setAccessKeySecret(smsObject.getStr("accessKeySecret"));
        //您的短信签名
        config.setSignature(smsObject.getStr("signature"));
      
        //您的sdkAppId
        config.setSdkAppId(smsObject.getStr("sdkAppId"));
        
        List<BaseConfig> configs = new ArrayList<BaseConfig>();
        configs.add(config);
        return configs;
    }
    
    public void sendTencentMessage(String templateCode, String phone, Map<String,String> params, CallBack callback) {
    	String sms = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.sms.tencentSMS");
    	JSONObject smsObject = JSONUtil.parseObj(sms);
    	JSONArray array = smsObject.getJSONArray("templateConfig");
    	
    	String result = "";
    	for (int i=0;i<array.size();i++) {
    		JSONObject obj = array.getJSONObject(i);
    		if(obj.containsKey("templateCode") && obj.getStr("templateCode").equals(templateCode) && obj.containsKey("tencentTemplateId")) {
    			result = obj.getStr("tencentTemplateId");
    		}
    	}
    	
    	if (StringUtils.isEmpty(result)) {
    		throw new ServiceException("未找到匹配的模板");
    	} else {
    		//短信模板设置
//    		合同审批通过	CONTRACT_APPROVE_PASS_SMS	合同{1}已于{2}结束审批流程，审批结果为审批通过。
//    		合同审批不通过  	CONTRACT_APPROVE_NO_PASS_SMS	合同{1}已于{2}结束审批流程，审批结果为审批不通过。
//    		合同到期提醒	CONTRACT_END_PRE_SMS	合同{1}将于{2}到期，请及时处理。
//    		任务到期提醒	CONTRACT_JOB_EXPIRE_SMS	合同{1}的任务{2}将于{3}结束，如果还未处理，请及时处理！
    		//任务到期预警 CONTRACT_JOB_OVERDUE_SMS 合同{1}的任务{1}已于{2}达到超时提醒预警线。
    		
//    		借阅审核通过	BORROW_PASS_SMS	您借阅合同{1}的申请，在{2}结束审批流程，审批结果为审批通过。
//    		借阅审核不通过	BORROW_NO_PASS_SMS	您借阅合同{1}的申请，在{2}结束审批流程，审批结果为审批不通过。
//    		合同变更审核通过	CONTRACT_CHANGE_APPROVE_PASS_SMS	合同{1}的变更流程已于{2}结束审批流程，审批结果为审批通过。
//    		合同变更审核不通过	CONTRACT_CHANGE_APPROVE_NO_PASS_SMS	合同{1}的变更流程已于{2}结束审批流程，审批结果为审批不通过。
//    		审批节点到达	CONTRACT_BEING_APPROVE_SMS	合同{1}当前审批人为您，您可通过“审批管理”菜单进入对合同进行审批。
//    		变更单审批节点到达	CONTRACT_CHANGE_BEING_APPROVE_SMS	合同{1}的变更单当前审批人为您，您可以通过“变更单审批”菜单进入对合同进行审批。
//    		合同到达用印通知	CONTRACT_BEING_SEAL_SMS	合同{1}当前需要用印，您可通过“用印管理”菜单进入对合同进行处理。
//    		变更单到达用印通知	CONTRACT_CHANGE_BEING_SEAL_SMS	合同{1}的变更需要用印，您可以通过“用印管理”菜单进入对合同进行处理。
//    		合同用印到达通知	CONTRACT_STAMP_AUDIT_SMS	合同{1}当前需要用印，您可通过“合同审批”菜单进入对合同进行审批。
//    		合同用印结果短信通知	CONTRACT_USE_SEAL_FINISH_SMS	合同{1}已完成用印，请注意查看。
//          合同修订节点消息  CONTRACT_SELF_EDIT_SMS 您发起的合同{1}进入修订环节，您可通过“合同管理--待修订的合同”菜单对合同进行修订。
//          协同退出 CONTRACT_REVIEWER_QUIT_SMS {1}已于{2}退出合同"{3}"的协同。
    		//删除协同人 CONTRACT_DELETE_REVIEWER_SMS {1}已于{2}将您移除合同"{3}"的协同。
    		//协同人新增 CONTRACT_ADD_REVIEWER_SMS {1}已于{2}将您设置为合同{3}的协同人
    		//协同催办 CONTRACT_COLLAB_INFO_SMS 合同"{1}"需要您进行协同{2}，请您及时处理。
    		//协同成功 CONTRACT_REVIEWER_SUCCESS_SMS {1}已于{2}完成合同"{3}"的协同。
    		
    		
    		LinkedHashMap<String, String> messages = new LinkedHashMap<String, String>();
    		
    		if(templateCode.equals("CONTRACT_REVIEWER_QUIT_SMS")) {
    			messages.put("1", params.get("user"));
    			messages.put("2", params.get("date"));
    			messages.put("3", params.get("contractName"));
    		}
    		if(templateCode.equals("CONTRACT_DELETE_REVIEWER_SMS")) {
    			messages.put("1", params.get("user"));
    			messages.put("2", params.get("date"));
    			messages.put("3", params.get("contractName"));
    		}
    		if(templateCode.equals("CONTRACT_ADD_REVIEWER_SMS")) {
    			messages.put("1", params.get("user"));
    			messages.put("2", params.get("date"));
    			messages.put("3", params.get("contractName"));
    		}
    		if(templateCode.equals("CONTRACT_COLLAB_INFO_SMS")) {
    			messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("infoType"));
    		}
    		if(templateCode.equals("CONTRACT_REVIEWER_SUCCESS_SMS")) {
    			messages.put("1", params.get("user"));
    			messages.put("2", params.get("date"));
    			messages.put("3", params.get("contractName"));
    		}
    		

    		if(templateCode.equals("CONTRACT_APPROVE_PASS_SMS")) {
    			messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
    		}
    		if(templateCode.equals("CONTRACT_APPROVE_NO_PASS_SMS")) {
    			messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
    		}
			if(templateCode.equals("CONTRACT_END_PRE_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
			}
			if(templateCode.equals("CONTRACT_JOB_EXPIRE_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("taskName"));
    			messages.put("3", params.get("date"));
			}
			if(templateCode.equals("CONTRACT_JOB_OVERDUE_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("taskName"));
    			messages.put("3", params.get("date"));
			}
			if(templateCode.equals("BORROW_PASS_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
			}
			if(templateCode.equals("BORROW_NO_PASS_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
			}
			
			if(templateCode.equals("CONTRACT_CHANGE_APPROVE_PASS_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
			}
			if(templateCode.equals("CONTRACT_CHANGE_APPROVE_NO_PASS_SMS")) {
				messages.put("1", params.get("contractName"));
    			messages.put("2", params.get("date"));
			}
			if(templateCode.equals("CONTRACT_BEING_APPROVE_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_CHANGE_BEING_APPROVE_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_BEING_SEAL_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_CHANGE_BEING_SEAL_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_STAMP_AUDIT_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_USE_SEAL_FINISH_SMS")) {
				messages.put("1", params.get("contractName"));
			}
			if(templateCode.equals("CONTRACT_SELF_EDIT_SMS")) {
				messages.put("1", params.get("contractName"));
			}
    		
    		SmsBlend smsBlend = SmsFactory.getSmsBlend("tencentSMS");
    		smsBlend.sendMessageAsync(phone, result, messages, callback);
    	}
    }
    
//    public static void main(String args[]) {
//    	JSONObject obj = new JSONObject();
//    	obj.put("accessKeyId", "");
//    	obj.put("accessKeySecret", "");
//    	obj.put("signature", "");
//    	obj.put("sdkAppId", "");
//    	
//    	JSONArray array = new JSONArray();
//    	
//    	JSONObject o1 = new JSONObject();
//    	o1.put("templateCode", "合同审批通过");
//    	o1.put("templateName", "CONTRACT_APPROVE_PASS_SMS");
//    	o1.put("tencentTemplateId", "");
//    	array.add(o1);
//    	
//    	JSONObject o2 = new JSONObject();
//    	o2.put("templateCode", "合同审批不通过");
//    	o2.put("templateName", "CONTRACT_APPROVE_NO_PASS_SMS");
//    	o2.put("tencentTemplateId", "");
//    	array.add(o2);
//    	
//    	JSONObject o3 = new JSONObject();
//    	o3.put("templateCode", "合同到期提醒");
//    	o3.put("templateName", "CONTRACT_END_PRE_SMS");
//    	o3.put("tencentTemplateId", "");
//    	array.add(o3);
//    	
//    	JSONObject o4 = new JSONObject();
//    	o4.put("templateCode", "任务到期提醒");
//    	o4.put("templateName", "CONTRACT_JOB_EXPIRE_SMS");
//    	o4.put("tencentTemplateId", "");
//    	array.add(o4);
//    	
//    	JSONObject o5 = new JSONObject();
//    	o5.put("templateCode", "借阅审核通过");
//    	o5.put("templateName", "BORROW_PASS_SMS");
//    	o5.put("tencentTemplateId", "");
//    	array.add(o5);
//    	
//    	JSONObject o6 = new JSONObject();
//    	o6.put("templateCode", "借阅审核不通过");
//    	o6.put("templateName", "BORROW_NO_PASS_SMS");
//    	o6.put("tencentTemplateId", "");
//    	array.add(o6);
//    	
//    	JSONObject o7 = new JSONObject();
//    	o7.put("templateCode", "合同变更审核通过");
//    	o7.put("templateName", "CONTRACT_CHANGE_APPROVE_PASS_SMS");
//    	o7.put("tencentTemplateId", "");
//    	array.add(o7);
//    	
//    	JSONObject o8 = new JSONObject();
//    	o8.put("templateCode", "合同变更审核不通过");
//    	o8.put("templateName", "CONTRACT_CHANGE_APPROVE_NO_PASS_SMS");
//    	o8.put("tencentTemplateId", "");
//    	array.add(o8);
//    	
//    	JSONObject o9 = new JSONObject();
//    	o9.put("templateCode", "审核节点到达");
//    	o9.put("templateName", "CONTRACT_BEING_APPROVE_SMS");
//    	o9.put("tencentTemplateId", "");
//    	array.add(o9);
//    	
//    	JSONObject o10 = new JSONObject();
//    	o10.put("templateCode", "变更审核节点到达");
//    	o10.put("templateName", "CONTRACT_CHANGE_BEING_APPROVE_SMS");
//    	o10.put("tencentTemplateId", "");
//    	array.add(o10);
//    	
//    	JSONObject o11 = new JSONObject();
//    	o11.put("templateCode", "用印节点到达");
//    	o11.put("templateName", "CONTRACT_BEING_SEAL_SMS");
//    	o11.put("tencentTemplateId", "");
//    	array.add(o11);
//    	
//    	JSONObject o12 = new JSONObject();
//    	o12.put("templateCode", "变更用印节点到达");
//    	o12.put("templateName", "CONTRACT_CHANGE_BEING_SEAL_SMS");
//    	o12.put("tencentTemplateId", "");
//    	array.add(o12);
//    	
//    	JSONObject o13 = new JSONObject();
//    	o13.put("templateCode", "合同用印到达通知");
//    	o13.put("templateName", "CONTRACT_STAMP_AUDIT_SMS");
//    	o13.put("tencentTemplateId", "");
//    	array.add(o13);
//    	
//    	JSONObject o14 = new JSONObject();
//    	o14.put("templateCode", "合同用印结果短信通知");
//    	o14.put("templateName", "CONTRACT_USE_SEAL_FINISH_SMS");
//    	o14.put("tencentTemplateId", "");
//    	array.add(o14);
//    			
//        obj.put("tencentTemplateId", array);
//       
//       System.out.println(obj.toStringPretty());
//    }
}