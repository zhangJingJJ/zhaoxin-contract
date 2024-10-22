package com.ruoyi.api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.api.util.APIUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.SysLoginService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.temp.SaTempUtil;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

@RestController()
@RequestMapping("/openApi/dept")
@RequiredArgsConstructor
public class DeptAPI {

	private final ISysDeptService deptService;
	private final SysDeptMapper sysDeptMapper;
	private final SysUserMapper sysUserMapper;
	private final SysLoginService sysLoginService;

	@ApiOperation("获取部门列表")
	@PostMapping("/list")
	public R<List<SysDept>> list(@Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		List<SysDept> depts = sysDeptMapper.selectList();
		return R.ok(depts);
	}

	/**
	 * 新增部门
	 */
	@ApiOperation("新增部门")
	@Log(title = "部门管理接口", businessType = BusinessType.INSERT)
	@PostMapping
	public R<Void> add(@Validated @RequestBody SysDept dept, @Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept))) {
			return R.fail("新增部门'" + dept.getDeptName() + "'失败，部门名称已存在");
		}
		if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptCodeUnique(dept))) {
			return R.fail("新增部门'" + dept.getDeptName() + "'失败，部门编码已存在");
		}
		deptService.insertDept(dept);
		return R.ok("新增部门成功");
	}

	/**
	 * 修改部门
	 */
	@ApiOperation("修改部门")
	@Log(title = "部门管理接口", businessType = BusinessType.UPDATE)
	@PutMapping
	public R<Void> edit(@Validated @RequestBody SysDept dept, @Validated @RequestBody JSONObject object) {
		Long deptId = dept.getDeptId();
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		if (deptId == null) {
			throw new ServiceException("部门id不能为空");
		}

		SysDept oldDept = sysDeptMapper.selectById(deptId);
		if (!StringUtils.isEmpty(dept.getDeptName())) {
			oldDept.setDeptName(dept.getDeptName());
		}
		if (!StringUtils.isEmpty(dept.getDeptCode())) {
			oldDept.setDeptName(dept.getDeptCode());
		}
		if (dept.getParentId() != null) {
			oldDept.setParentId(dept.getParentId());
		}
		if (dept.getOrderNum() != null) {
			oldDept.setOrderNum(dept.getOrderNum());
		}

		if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(oldDept))) {
			return R.fail("修改部门'" + dept.getDeptName() + "'失败，部门名称已存在");
		} else if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptCodeUnique(oldDept))) {
			return R.fail("修改部门'" + dept.getDeptName() + "'失败，部门编码已存在");
		} else if (dept.getParentId().equals(deptId)) {
			return R.fail("修改部门'" + dept.getDeptName() + "'失败，上级部门不能是自己");
		} else if (StringUtils.equals(UserConstants.DEPT_DISABLE, dept.getStatus())
				&& deptService.selectNormalChildrenDeptById(deptId) > 0) {
			return R.fail("该部门包含未停用的子部门！");
		}
		deptService.updateDept(oldDept);
		return R.ok("修改部门成功");
	}

	/**
	 * 禁用部门
	 */
	@ApiOperation("禁用部门")
	@Log(title = "部门管理接口", businessType = BusinessType.DELETE)
	@DeleteMapping("/{deptId}")
	public R<Void> remove(@ApiParam("部门ID串") @PathVariable Long deptId, @Validated @RequestBody JSONObject object) {
		APIUtil.loginAsAdmin(sysLoginService, sysUserMapper);
		APIUtil.checkToken(object.getString("token"));
		SysDept dept = sysDeptMapper.selectById(deptId);
		dept.setStatus(UserConstants.DEPT_DISABLE);
		deptService.updateDept(dept);
		return R.ok("禁用部门成功");
	}
}
