package com.ruoyi.api.util;

import java.util.Map;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.enums.DeviceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.core.ex.CommonException;
import com.ruoyi.core.model.LicenseExtraParam;
import com.ruoyi.core.model.LicenseResult;
import com.ruoyi.core.model.LicenseVerifyManager;
import com.ruoyi.core.result.ResultCode;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.SysLoginService;
import com.ruoyi.verify.config.LicenseVerifyProperties;

import cn.dev33.satoken.temp.SaTempUtil;

public class APIUtil {

	/**
	 * 模拟登录
	 * 
	 * @param sysLoginService
	 * @param sysUserMapper
	 */
	public static void loginAsAdmin(SysLoginService sysLoginService, SysUserMapper sysUserMapper) {
		// 模拟管理员登录
		LambdaQueryWrapper<SysUser> user = new LambdaQueryWrapper<SysUser>();
		user.eq(SysUser::getDelFlag, "0");
		user.eq(SysUser::getSystemAdmin, "1");
		SysUser adminUser = sysUserMapper.selectOne(user);
		LoginUser login = sysLoginService.buildLoginUser(adminUser);
		LoginHelper.loginByDevice(login, DeviceType.API);
	}

	/**
	 * 验证用户的登录标识
	 * 
	 * @param token
	 * @return
	 */
	public static boolean validateToken(String token) {
		Map<String, String> loginToken = (Map<String, String>) SaTempUtil.parseToken(token);
		if (loginToken != null) {
			String APPID = loginToken.get("appId");
			String systemAppId = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("appId");
			if (APPID.equals(systemAppId)) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	public static void checkToken(String token) {
		if (StringUtils.isEmpty(token)) {
			throw new ServiceException("token不能为空");
		}
		if (!APIUtil.validateToken(token)) {
			throw new ServiceException("token验证失败");
		}
	}

	public static boolean userCountLimit(SysUserMapper sysUserMapper, LicenseVerifyProperties properties) throws CommonException {
		LambdaQueryWrapper<SysUser> queryUser = new LambdaQueryWrapper<SysUser>();
		queryUser.eq(SysUser::getDelFlag, "0");
		queryUser.eq(SysUser::getStatus, "0");
		long count = sysUserMapper.countUserInALlTenant(queryUser);
		LicenseVerifyManager licenseVerifyManager = new LicenseVerifyManager();
		/** 1、校验证书是否有效 */
		LicenseResult verifyResult = licenseVerifyManager.verify(properties.getVerifyParam());
		if (!verifyResult.getResult()) {
			throw new CommonException(verifyResult.getMessage());
		}
		LicenseExtraParam licenseCheck = (LicenseExtraParam) verifyResult.getContent().getExtra();
		if (count > licenseCheck.getRegisterAmount()) {
			throw new CommonException(ResultCode.FAIL, "系统当前用户数超过最大用户注册限制数【" + licenseCheck.getRegisterAmount() + "】");
		}
		return true;
	}
}
