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

package com.ruoyi.conf.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.domain.TSigningSubject;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.mapper.TSigningSubjectMapper;
import com.ruoyi.conf.service.ITSigningSubjectService;
import com.ruoyi.conf.util.TreeSelectModel;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;

import cn.dev33.satoken.stp.StpUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(value = "通用树形选择组件", tags = { "通用树形选择组件" })
@RestController
@RequestMapping("/conf/treeSelect")
public class TreeSelectorController {

	@Autowired
	private SysDeptMapper deptMapper;
	@Autowired
	private SysUserMapper sysUserMapper;
	@Autowired
	private ISysRoleService roleService;
	@Autowired
	private IFormService formService;
	@Autowired
	private ISysDeptService deptService;
	@Autowired
	private ISysUserService userService;
	@Autowired
	private ITSigningSubjectService iTSigningSubjectService;
	@Autowired
	private SysUserDeptMapper sysUserDeptMapper;
	@Autowired
	public static final String DEPT_PREFIX = "dept";
	@Autowired
	private ISysDeptService sysDeptService;
	@Autowired
	private TSigningSubjectMapper signingSubjectMapper;

	@ApiOperation("用户选择")
	@GetMapping("/userSelect")
	public R<List<TreeSelectModel>> userSelect() {
		List<TreeSelectModel> resultList = new ArrayList<TreeSelectModel>();

		int index = 0;
		SysDept sysDept = new SysDept();
		sysDept.setStatus("0");
		List<SysDept> depts = deptService.selectDeptList(sysDept);
		for (SysDept dept : depts) {
			TreeSelectModel model = new TreeSelectModel();
			model.setId(TreeSelectorController.DEPT_PREFIX + dept.getDeptId());
			model.setName(dept.getDeptName());
			if (dept.getParentId() == 0) {
				model.setParentId("-1");
			} else {
				model.setParentId(TreeSelectorController.DEPT_PREFIX + dept.getParentId());
			}
			model.setType("dept");
			model.setIcon("icon-ym icon-ym-tree-organization3");
			model.setKey("" + (index++));
			resultList.add(model);
		}

		// 查询用户
		QueryWrapper wrapper = new QueryWrapper();
		wrapper.eq("u.status", '0');
		List<SysUserDeptVo> vos = sysUserDeptMapper.getListJoinUser(wrapper);
		for (SysUserDeptVo user : vos) {
			TreeSelectModel tree = new TreeSelectModel();
			tree.setType("user");
			tree.setParentId(TreeSelectorController.DEPT_PREFIX + user.getDeptId());
			tree.setIcon("icon-ym icon-ym-tree-user2");
			tree.setId("" + user.getUserId());
			tree.setName(user.getNickName());
			tree.setKey("" + (index++));
			tree.setExtData(user.getUsername());
			resultList.add(tree);
		}

		// list转tree
		Map<String, List<TreeSelectModel>> ParentIdMap = resultList.stream()
				.collect(Collectors.groupingBy(TreeSelectModel::getParentId));
		resultList.forEach(tree -> {
			tree.setChildren(ParentIdMap.get(tree.getId()));
			tree.setHasChildren(ParentIdMap.get(tree.getId()) == null ? false : true);
			tree.setDisabled((ParentIdMap.get(tree.getId()) == null && "dept".equals(tree.getType())) ? true : false);
		});
		List<TreeSelectModel> result = resultList.stream().filter(v -> v.getParentId().equals("-1"))
				.collect(Collectors.toList());
		return R.ok(result);
	}

	/**
	 * 查询我的部门信息，不考虑子部门。
	 * 
	 * @return
	 */
	@GetMapping("/getMyDept")
	public R<List<SysDept>> getMyDept() {
		QueryWrapper<SysUserDeptVo> wrapper = new QueryWrapper<>();
		wrapper.eq("u.user_id", LoginHelper.getUserId());
		List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(wrapper);
		Map<String, SysDept> deptMap = new HashMap<String, SysDept>();
		List<SysDept> myDept = new ArrayList<SysDept>();
		if (depts == null || depts.isEmpty()) {
			return R.ok(myDept);
		}
		for (SysUserDeptVo userDept : depts) {
			Long id = userDept.getDeptId();
			if (id == null) {
				continue;
			}
			try {
				SysDept dept = deptService.selectParentDeptByType(id, "dept");
				if (dept != null && "dept".equals(dept.getDeptType())
						&& !deptMap.containsKey(dept.getDeptId().toString())) {
					myDept.add(dept);
					deptMap.put(dept.getDeptId().toString(), dept);
				}
			} catch (Exception e) {

			}
		}
		return R.ok(myDept);
	}

	/**
	 * 查询部门树形结构
	 * 
	 * @param onlyDept 是否忽略子部门
	 * @return
	 */
	@ApiOperation("部门选择")
	@GetMapping("/deptSelect")
	public R<List<TreeSelectModel>> deptSelect(@RequestParam("onlyDept") String onlyDept) {
		List<TreeSelectModel> resultList = new ArrayList<TreeSelectModel>();

		SysDept sysDept = new SysDept();
		sysDept.setStatus("0");
		List<SysDept> depts = deptService.selectDeptList(sysDept);
		for (SysDept dept : depts) {
			TreeSelectModel model = new TreeSelectModel();
			model.setId("" + dept.getDeptId());
			model.setName(dept.getDeptName());
			if (dept.getParentId() == 0) {
				model.setParentId("-1");
			} else {
				model.setParentId("" + dept.getParentId());
			}
			model.setType("dept");
			model.setIcon("icon-ym icon-ym-tree-organization3");
			if (StringUtils.isNotEmpty(onlyDept) && onlyDept.equals("true") && dept.getDeptType().equals("childDept")) {
				// 忽略掉子部门
			} else {
				resultList.add(model);
			}
		}

		// list转tree
		Map<String, List<TreeSelectModel>> ParentIdMap = resultList.stream()
				.collect(Collectors.groupingBy(TreeSelectModel::getParentId));
		resultList.forEach(tree -> {
			tree.setChildren(ParentIdMap.get(tree.getId()));
			tree.setHasChildren(ParentIdMap.get(tree.getId()) == null ? false : true);
		});
		List<TreeSelectModel> result = resultList.stream().filter(v -> v.getParentId().equals("-1"))
				.collect(Collectors.toList());
		return R.ok(result);
	}

	@ApiOperation("角色选择")
	@GetMapping("/roleSelect")
	public R<List<TreeSelectModel>> roleSelect() {
		List<TreeSelectModel> result = new ArrayList<TreeSelectModel>();

		List<SysRole> roles = roleService.selectRoleAll();
		for (SysRole role : roles) {
			if (!role.getStatus().equals("0")) {
				continue;
			}

			TreeSelectModel tree = new TreeSelectModel();
			tree.setType("role");
			tree.setParentId("-1");
			tree.setIcon("icon-ym icon-ym-tree-user2");
			tree.setId("" + role.getRoleKey());
			tree.setName(role.getRoleName());
			result.add(tree);
		}

		return R.ok(result);
	}

	@ApiOperation("合同类型选择")
	@GetMapping("/contractTypeSelect")
	public R<List<TreeSelectModel>> contractTypeSelect(FormBo bo) {
		List<TreeSelectModel> result = new ArrayList<TreeSelectModel>();

		List<FormVo> list = formService.queryList(bo);
		for (FormVo vo : list) {
			TreeSelectModel tree = new TreeSelectModel();
			tree.setType("user");
			tree.setParentId("" + vo.getParentId());
			tree.setId("" + vo.getId());
			tree.setName(vo.getName());
			result.add(tree);
		}

		Map<String, List<TreeSelectModel>> ParentIdMap = result.stream()
				.collect(Collectors.groupingBy(TreeSelectModel::getParentId));
		result.forEach(tree -> {
			tree.setChildren(ParentIdMap.get(tree.getId()));
		});
		result = result.stream().filter(v -> v.getParentId().equals("0")).collect(Collectors.toList());

		return R.ok(result);
	}
}
