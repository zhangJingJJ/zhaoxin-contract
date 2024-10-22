package com.ruoyi.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.druid.util.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.api.util.APIUtil;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysMenuService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.ruoyi.system.service.SysPermissionService;

import cn.dev33.satoken.temp.SaTempUtil;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/openApi")
@RequiredArgsConstructor
public class LoginAPIController {
	
    private final SysLoginService loginService;
	
    @ApiOperation("获取token")
    @PostMapping("/getToken")
    public R<Map<String, Object>> getToken(@Validated @RequestBody JSONObject object) {
		String appId = object.getString("appId");
		String secret = object.getString("secret");
		
		//验证用户传递的appid,secret与系统预设的一样。
		String systemAppId = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("appId");
		String systemSecret = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("secret");
		if(StringUtils.isEmpty(systemAppId) || StringUtils.isEmpty(systemSecret)) {
			throw new ServiceException("系统未启用接口服务");
		}
		if(StringUtils.isEmpty(appId) || StringUtils.isEmpty(secret)) {
			throw new ServiceException("参数传递错误");
		}
		
		if(appId.equals(systemAppId) && secret.equals(systemSecret)) {
			//验证成功
		} else {
			throw new ServiceException("APPID、SECRET验证失败");
		}
		
		Map<String,String> loginToken = new HashMap<String,String>();
		loginToken.put("appId", appId);
		loginToken.put("secret", secret);
		
		// 根据 value 创建一个 token 
		String token = SaTempUtil.createToken(loginToken, 8l*60L*60L);
		Long timeout = System.currentTimeMillis() + 8l*60L*60L*1000;

        Map<String, Object> ajax = new HashMap<>();
        ajax.put("token", token);
        ajax.put("timeout", timeout);
        return R.ok(ajax);
    }
	
	@ApiOperation("模拟用户登录，获取token")
    @PostMapping("/getLoginToken")
    public R<Map<String, Object>> getLoginToken(@Validated @RequestBody JSONObject object) {
		String token = object.getString("token");
		String userName = object.getString("username");
		String password = object.getString("password");
		String tenantId = object.getString("tenant");
		
		if(StringUtils.isEmpty(token) || StringUtils.isEmpty(userName) 
				|| StringUtils.isEmpty(password) || StringUtils.isEmpty(tenantId)) {
			throw new ServiceException("参数传递错误");
		}
		
		
		if(APIUtil.validateToken(token)) {
			 String loginToken = loginService.login(userName, password, tenantId);
			 Map<String, Object> ajax = new HashMap<>();
			 ajax.put("loginToken", loginToken);
		     return R.ok(ajax);
		} else {
			throw new ServiceException("token验证失败");
		} 
		
		/**
		 * 获取到loginToken之后，前端访问地址  /sso?token=取到的loginToken，即可实现单点登录
		 */
    }
}
