package com.ruoyi.api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.api.util.APIUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.enums.DeviceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.core.ex.CommonException;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.ruoyi.system.service.impl.SysRoleServiceImpl;
import com.ruoyi.verify.annotion.VLicense;
import com.ruoyi.verify.config.LicenseVerifyProperties;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@RestController()
@RequestMapping("/openApi/user")
@RequiredArgsConstructor
public class UserAPI {

	private final ISysUserService userService;
	private final SysUserMapper sysUserMapper;
	private final SysLoginService sysLoginService;
	private final ISysRoleService sysRoleService;
	@Autowired
	private LicenseVerifyProperties properties;

	@ApiOperation("获取用户列表")
	@PostMapping("/list")
	public TableDataInfo<SysUser> list(@Validated @RequestBody JSONObject object, PageQuery pageQuery) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		return userService.selectPageUserList(new SysUser(), pageQuery);
	}

	/**
	 * 根据用户编号获取详细信息
	 */
	@ApiOperation("根据用户编号获取详细信息")
	@PostMapping("/{userId}")
	public R<Map<String, Object>> getInfo(
			@ApiParam("用户ID") @PathVariable(value = "userId", required = false) Long userId,
			@Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		Map<String, Object> ajax = new HashMap<>();
		if (ObjectUtil.isNotNull(userId)) {
			SysUser sysUser = userService.selectUserById(userId);
			ajax.put("user", sysUser);
			//ajax.put("postIds", sysPostService.selectPostListByUserId(userId));
			ajax.put("roleIds", sysUser.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toList()));
		}
		return R.ok(ajax);
	}

//	/**
//	 * 新增用户
//	 * 
//	 * @throws CommonException
//	 */
//	@ApiOperation("新增用户")
//	@VLicense
//	@Log(title = "用户管理接口", businessType = BusinessType.INSERT)
//	@PostMapping
//	public R<Void> add(@Validated @RequestBody SysUser user, @Validated @RequestBody JSONObject object)
//			throws CommonException {
//		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
//		APIUtil.checkToken(object.getString("token"));
//
//
//		if (UserConstants.NOT_UNIQUE.equals(userService.checkUserNameUnique(user.getUserName()))) {
//			return R.fail("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
//		} else if (StringUtils.isNotEmpty(user.getPhonenumber())
//				&& UserConstants.NOT_UNIQUE.equals(userService.checkPhoneUnique(user))) {
//			return R.fail("新增用户'" + user.getUserName() + "'失败，手机号码已存在");
//		} else if (StringUtils.isNotEmpty(user.getEmail())
//				&& UserConstants.NOT_UNIQUE.equals(userService.checkEmailUnique(user))) {
//			return R.fail("新增用户'" + user.getUserName() + "'失败，邮箱账号已存在");
//		}
//
//		if (user.getRoleIds().length <= 0) {
//			throw new ServiceException("新增用户必须设置角色");
//		}
//		// 验证用户传递的角色id是否正确
//		List<SysRole> roles = sysRoleService.selectRoleList(new SysRole());
//		for (Long roleId : user.getRoleIds()) {
//			boolean find = false;
//			for (SysRole role : roles) {
//				if (role.getRoleId().equals(roleId)) {
//					find = true;
//				}
//			}
//			if (find == false)
//				throw new ServiceException("角色ID'" + roleId + "'不存在");
//		}
//
//		user.setPassword(BCrypt.hashpw(user.getPassword()));
//		int result = userService.insertUser(user);
//		APIUtil.userCountLimit(sysUserMapper, properties);
//		if (result > 0) {
//			return R.ok("新增用户成功");
//		} else {
//			return R.fail("新增用户成功");
//		}
//	}
//
//	/**
//	 * 修改用户
//	 * 
//	 * @throws CommonException
//	 */
//	@ApiOperation("修改用户")
//	@VLicense
//	@Log(title = "用户管理接口", businessType = BusinessType.UPDATE)
//	@PutMapping
//	public R<Void> edit(@RequestBody SysUser user, @Validated @RequestBody JSONObject object) throws CommonException {
//		Long userId = user.getUserId();
//		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
//		APIUtil.checkToken(object.getString("token"));
//		if (userId == null) {
//			throw new ServiceException("用户id不能为空");
//		}
//		if (user.getRoleIds().length <= 0) {
//			throw new ServiceException("用户必须设置角色");
//		}
//
//		if (StringUtils.isEmpty(user.getPhonenumber()) || StringUtils.isEmpty(user.getNickName())) {
//			throw new ServiceException("参数传递错误");
//		}
//
//		SysUser oldUser = sysUserMapper.selectById(user.getUserId());
//		oldUser.setPhonenumber(user.getPhonenumber());
//		oldUser.setDeptId(user.getDeptId());
//		oldUser.setEmail(user.getEmail());
//		oldUser.setNickName(user.getNickName());
//		oldUser.setRoleIds(user.getRoleIds());
//
//		// 部门不能为空
//		if (oldUser.getDeptId() == null) {
//			throw new ServiceException("用户的部门不能为空");
//		}
//		// 验证用户传递的角色id是否正确
//		List<SysRole> roles = sysRoleService.selectRoleList(new SysRole());
//		for (Long roleId : oldUser.getRoleIds()) {
//			boolean find = false;
//			for (SysRole role : roles) {
//				if (role.getRoleId().equals(roleId)) {
//					find = true;
//				}
//			}
//			if (find == false)
//				throw new ServiceException("角色ID'" + roleId + "'不存在");
//		}
//
//		if (StringUtils.isNotEmpty(user.getPhonenumber())
//				&& UserConstants.NOT_UNIQUE.equals(userService.checkPhoneUnique(user))) {
//			return R.fail("修改用户'" + user.getUserName() + "'失败，手机号码已存在");
//		} else if (StringUtils.isNotEmpty(user.getEmail())
//				&& UserConstants.NOT_UNIQUE.equals(userService.checkEmailUnique(user))) {
//			return R.fail("修改用户'" + user.getUserName() + "'失败，邮箱账号已存在");
//		}
//		int result = userService.updateUser(oldUser);
//
//		APIUtil.userCountLimit(sysUserMapper, properties);
//		if (result > 0) {
//			return R.ok("修改用户成功");
//		} else {
//			return R.fail("修改用户成功");
//		}
//	}

	/**
	 * 重置密码
	 */
	@ApiOperation("重置密码")
	@Log(title = "用户管理", businessType = BusinessType.UPDATE)
	@PutMapping("/resetPwd")
	public R<Void> resetPwd(@RequestBody SysUser user, @Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		if (StringUtils.isEmpty(user.getUserName())) {
			throw new ServiceException("用户名不能为空");
		}
		if (StringUtils.isEmpty(user.getPassword())) {
			throw new ServiceException("密码不能为空");
		}
		user.setPassword(BCrypt.hashpw(user.getPassword()));
		int count = userService.resetUserPwd(user.getUserName(), user.getPassword());
		if (count > 0) {
			return R.ok();
		} else {
			return R.fail();
		}

	}

	/**
	 * 禁用用户
	 */
	@ApiOperation("禁用用户")
	@VLicense
	@Log(title = "用户管理接口", businessType = BusinessType.DELETE)
	@DeleteMapping("/{userId}")
	public R<Void> remove(@ApiParam("用户ID串") @PathVariable Long userId, @Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		SysUser user = sysUserMapper.selectById(userId);
		user.setStatus(UserConstants.DEPT_DISABLE);
		userService.updateUser(user);
		return R.ok("禁用用户成功");
	}
}
