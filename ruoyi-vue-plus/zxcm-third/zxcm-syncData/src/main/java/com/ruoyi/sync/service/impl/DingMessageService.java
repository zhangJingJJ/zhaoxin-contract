package com.ruoyi.sync.service.impl;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.druid.util.StringUtils;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiMessageCorpconversationAsyncsendV2Request;
import com.dingtalk.api.response.OapiMessageCorpconversationAsyncsendV2Response;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.sync.service.ISyncUserService;
import com.ruoyi.sync.util.DingTokenUtil;
import com.ruoyi.sync.util.SymmetricEncryption;
import com.taobao.api.ApiException;
@Service
public class DingMessageService {
    @Value("${dingMessage.client-secret:}")
    private String clientSecret;
    @Value("${dingMessage.client-id:}")
    private String clientId;
    @Value("${dingMessage.enabled:false}")
    private boolean enabled;
    @Value("${dingMessage.agentId:0}")
    private Long agentId;
    @Value("${dingMessage.actionUrl:}")
    private String actionUrl;
    @Value("${dingMessage.pcActionUrl:}")
    private String pcActionUrl;
    @Autowired
    private ISyncUserService syncUserService;
    
    public void sendMessage(String toUserId, String title, String content, String openPage, String objId, boolean hasUrl) throws Exception {
        if (enabled == false || agentId == null || agentId <= 0 || StringUtils.isEmpty(clientId)
            || StringUtils.isEmpty(clientSecret) || StringUtils.isEmpty(toUserId)) {
            return;
        }
        
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/message/corpconversation/asyncsend_v2");
        OapiMessageCorpconversationAsyncsendV2Request request = new OapiMessageCorpconversationAsyncsendV2Request();
        request.setAgentId(agentId);
        request.setUseridList(toUserId);
        request.setToAllUser(false);

        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();

        msg.setOa(new OapiMessageCorpconversationAsyncsendV2Request.OA());
        msg.getOa().setHead(new OapiMessageCorpconversationAsyncsendV2Request.Head());
        msg.getOa().getHead().setText(title);
        msg.getOa().setBody(new OapiMessageCorpconversationAsyncsendV2Request.Body());
        msg.getOa().getBody().setTitle(title);
        msg.getOa().getBody().setContent(content + DateUtils.parseDateToStr("推送时间：MM月dd日 HH:mm", new Date()));
        msg.setMsgtype("oa");
        
        if(hasUrl) {
            msg.getOa().setMessageUrl(actionUrl);
            
            //生成登录认证信息
            SymmetricEncryption encryption = new SymmetricEncryption();
            String username = toUserId;
            // 加密
            String encryptedData = encryption.encrypt(username);
            String destUrl = pcActionUrl + URLEncoder.encode("?username="
            +URLEncoder.encode(encryptedData)
            +"&openPage="
            +URLEncoder.encode(openPage)
            +"&busId="
            +URLEncoder.encode(objId));
            msg.getOa().setPcMessageUrl(destUrl);
        }
        request.setMsg(msg);
        
        DingTokenUtil util = new DingTokenUtil();
        String accessToken = util.getAccessToken(clientId, clientSecret);
        OapiMessageCorpconversationAsyncsendV2Response rsp = client.execute(request, accessToken);
        //System.out.println(rsp.getBody());
    }
    
    public void sendMessage(String messageType, String toUserId, String title, String content, String openPage, Map<String, String> map) throws ApiException {
      //toUserId是用户表id,需要转为dingdingId
        String dingdingUserId = syncUserService.getSysByLocal(toUserId);
        
        if(enabled == false || StringUtils.isEmpty(dingdingUserId)) {
            return;
        }
        String objId = "";
        if(map.containsKey("objId")) {
            objId = map.get("objId");
        }
        try {
            sendMessage(dingdingUserId, title, content, openPage, objId, true);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
//        List<String> hasUrlType = new ArrayList<String>();
        /**
         * 下面的类型带链接，其他不带
         */
//        //审批过程消息
//        //审核通过消息
//        //审核失败消息
//        //需要用印消息
//        //用印完成消息
//        //用印失败消息
//        //复核消息
//        //复核失败消息
//        //复核通过消息
//        hasUrlType.add("CONTRACT_RE_AUDIT_PASS");
//        hasUrlType.add("CONTRACT_RE_AUDIT_NO_PASS");
//        hasUrlType.add("CONTRACT_USE_SEAL_FINISH");
//        hasUrlType.add("CONTRACT_CHANGE_USE_SEAL_FINISH");
//        hasUrlType.add("CONTRACT_CHANGE_RE_AUDIT_PASS");
//        hasUrlType.add("CONTRACT_CHANGE_RE_AUDIT_NO_PASS");
//        hasUrlType.add("CONTRACT_CHANGE_BEING_SEAL");
//        hasUrlType.add("CONTRACT_CHANGE_BEING_APPROVE");
//        hasUrlType.add("CONTRACT_CHANGE_APPROVE_PASS");
//        hasUrlType.add("CONTRACT_CHANGE_APPROVE_NO_PASS");
//        hasUrlType.add("CONTRACT_BEING_SEAL");
//        hasUrlType.add("CONTRACT_BEING_APPROVE");
//        hasUrlType.add("CONTRACT_APPROVE_PASS");
//        hasUrlType.add("CONTRACT_APPROVE_NO_PASS");
        
//        boolean contains = hasUrlType.contains(messageType);
//        if(true) {
        
            
        
//            try {
//                sendMessage(dingdingUserId, title, content, openPage, true);
//            } catch (Exception e) {
//                // TODO Auto-generated catch block
//                e.printStackTrace();
//            }
//        } else {
//            sendMessage(dingdingUserId, title, content, false);
//        }
    }
}
