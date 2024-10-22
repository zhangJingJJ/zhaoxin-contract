package com.ruoyi.qywx.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.druid.util.StringUtils;
import com.github.shuaidd.response.auth.AuthenticationResponse;
import com.github.shuaidd.support.WeChatManager;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.qywx.service.QYWXJsApiService;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.SysLoginService;
import com.ruoyi.tenant.TenantProperties;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class QywxLoginController {

	@Autowired
	WeChatManager weChatManager;
	public static final String APP = "zxcmApp";
	private final SysLoginService sysLoginService;
	@Value("${qywx.login-agent-id}")
	private String agentid;
	@Autowired
	private QYWXJsApiService qywxJsApiService;

	/**
	 * 企业微信中单点登录功能
	 * 
	 * @param request
	 * @param oauthCallback
	 * @return
	 * @throws IOException
	 */
	@RequestMapping("/qywx/login/oauthUrl")
	public R<Map> oauth(HttpServletRequest request, @RequestParam("oauth_callback") String oauthCallback)
			throws IOException {
		Map resData = new HashMap();
		String oauthRedirectUrl = URLEncoder.encode(oauthCallback, "utf-8");
		String oauthUrl = this.getSsoUrl(weChatManager.properties().getCorpId(), agentid, oauthRedirectUrl);
		resData.put("oauth_url", oauthUrl);
		return R.ok(resData);
	}

	// https://developer.work.weixin.qq.com/document/path/91022
	// https://open.weixin.qq.com/connect/oauth2/authorize?appid=CORPID&redirect_uri=REDIRECT_URI&response_type=code&scope=snsapi_base&state=STATE&agentid=AGENTID#wechat_redirect
	private String getSsoUrl(String corpId, String agentId, String redirectUrl) {
		String ssoAuthUrl = "https://open.weixin.qq.com/connect/oauth2/authorize?appid=" + corpId + "&redirect_uri="
				+ redirectUrl + "&&response_type=code&scope=snsapi_base&state=STATE&agentid=" + agentId
				+ "#wechat_redirect";
		return ssoAuthUrl;
	}

	@RequestMapping("/qywx/login/oauthLogin")
	public R<Map<String, Object>> oauthLogin(HttpServletRequest request, @RequestParam("code") String code)
			throws IOException {
		AuthenticationResponse response = weChatManager.authenticationService().getAuthentication(code, APP);
		String userId = response.getUserId();
		//String userId = "zxcmAdmin";
		//TODO 查询用户和企业微信的关联关系
		String loginToken = sysLoginService.loginByThird(userId, TenantProperties.getInstance().getDefaultTenantId());
		Map<String, Object> ajax = new HashMap<>();
		ajax.put("loginToken", loginToken);
		
		return R.ok(ajax);
	}

	/**
	 * 网页扫码登录功能
	 * 
	 * @param request
	 * @param oauthCallback
	 * @return
	 * @throws IOException
	 */
	@RequestMapping("/qywx/login/qywxUrl")
	public R<Map> adminUrl(HttpServletRequest request, @RequestParam("oauth_callback") String oauthCallback)
			throws IOException {
		Map resData = new HashMap();
		String oauthRedirectUrl = URLEncoder.encode(oauthCallback, "utf-8");
		String oauthUrl = this.getAdminLoginUrl(weChatManager.properties().getCorpId(), agentid, oauthRedirectUrl);
		resData.put("oauth_url", oauthUrl);
		return R.ok(resData);
	}

	private String getAdminLoginUrl(String corpId, String agentId, String redirectUrl) {
		String ssoAuthUrl = "https://open.work.weixin.qq.com/wwopen/sso/qrConnect?appid=" + corpId + "&redirect_uri="
				+ redirectUrl + "&state=STATE&agentid=" + agentId
				+ "";
		return ssoAuthUrl;
	}
	
	/**
	 * 
	 */
	/**
	 * JS配置
	 * 
	 * @param request
	 * @param oauthCallback
	 * @return
	 * @throws Exception 
	 */
	@RequestMapping("/qywx/config")
	public R<Map> config(HttpServletRequest request, @RequestParam("url") String url)
			throws Exception {
		Map resData = new HashMap();
		
		String timestamp = Long.toString((new Date().getTime()) / 1000);
		String noncestr = UUID.randomUUID().toString();
		String ticket = qywxJsApiService.getJsapiTicket();
		String signature = qywxJsApiService.getJsSdkSign(noncestr, ticket, timestamp, url);
		
		resData.put("timestamp", timestamp);
		resData.put("noncestr", noncestr);
		resData.put("signature", signature);
		resData.put("appId", weChatManager.properties().getCorpId());
		
		return R.ok(resData);
	}
}
