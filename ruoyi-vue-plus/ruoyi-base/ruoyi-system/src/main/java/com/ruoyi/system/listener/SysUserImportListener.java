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

package com.ruoyi.system.listener;

import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.pinyin.PinyinUtil;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.excel.ExcelListener;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.ValidatorUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.system.domain.vo.SysUserImportVo;
import com.ruoyi.system.event.RegistrySuccessEvent;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;

/**
 * 系统用户自定义导入
 *
 * @author Lion Li
 */
@Slf4j
public class SysUserImportListener extends AnalysisEventListener<SysUserImportVo>
		implements ExcelListener<SysUserImportVo> {

	private final ISysUserService userService;
	private final SysDeptMapper sysDeptMapper;
	private final ISysDeptService sysDeptService;
	private final String password;
	private final Boolean isUpdateSupport;
	private final String operName;

	private int successNum = 0;
	private int failureNum = 0;
	private final StringBuilder successMsg = new StringBuilder();
	private final StringBuilder failureMsg = new StringBuilder();
	private List<SysDept> allDept;
	private List<SysRole> allRole;
	private String emailEnable;

	public SysUserImportListener(Boolean isUpdateSupport, List<SysRole> roles, List<SysDept> depts) {
		String initPassword = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.user.initPassword");
		this.userService = SpringUtils.getBean(ISysUserService.class);
		this.sysDeptService = SpringUtils.getBean(ISysDeptService.class);
		this.sysDeptMapper = SpringUtils.getBean(SysDeptMapper.class);
		emailEnable = SpringUtils.getBean(ISysConfigService.class).selectConfigByKey("sys.email.enable");
		this.password = BCrypt.hashpw(initPassword);
		this.isUpdateSupport = isUpdateSupport;
		this.operName = LoginHelper.getUsername();
		this.allDept = depts;
		this.allRole = roles;
	}

	/**
	 * 用户导入：
	 * 1.没有设置邮箱的用户会使用默认密码生成用户密码，在系统设置里设置
	 * 2.如果设置了邮箱的用户，会生成随机密码，并且通过邮件来发送给用户。
	 */
	@Override
	public void invoke(SysUserImportVo userVo, AnalysisContext context) {
		SysUser user = this.userService.selectUserByUserName(userVo.getUserName());
		try {
			// 验证是否存在这个用户
			if (ObjectUtil.isNull(user)) {
				user = BeanUtil.toBean(userVo, SysUser.class);

				// 解析部门名称
				user.setDeptIds(this.getDeptIdByPath(userVo.getDeptPath()).toArray(Long[]::new));
				if (StringUtils.isEmpty(userVo.getRole())) {
					throw new ServiceException("角色设置错误");
				}
				String[] roles = userVo.getRole().split(",");
				Long[] roleIds = new Long[roles.length];
				for (SysRole role : allRole) {
					for (int i = 0; i < roles.length; i++) {
						if (roles[i].equals(role.getRoleName())) {
							roleIds[i] = role.getRoleId();
						}
					}
				}

				for (Long roleId : roleIds) {
					if (roleId == null) {
						throw new ServiceException("角色id不能为空");
					}
				}

				ValidatorUtils.validate(user);
				String randomPassword = RandomUtil.randomNumbers(6);
				if(StringUtils.isNotEmpty(user.getEmail()) && emailEnable.equals("true") ) {
					String thisPassword = BCrypt.hashpw(randomPassword);
					user.setPassword(thisPassword);
				} else  {
					user.setPassword(password);
				}
				
				user.setRoleIds(roleIds);
				user.setCreateBy(operName);
				if(StringUtils.isEmpty(user.getStatus())) {
					user.setStatus(UserConstants.DEPT_NORMAL);
				}
				userService.insertUser(user);
				if(StringUtils.isNotEmpty(user.getEmail()) && emailEnable.equals("true") ) {
					userService.sendAddUserEmail(user, randomPassword);
				}
				successNum++;
				successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getUserName()).append(" 导入成功");
			} else if (isUpdateSupport) {

				// 解析部门名，转为部门ID
				user.setDeptIds(this.getDeptIdByPath(userVo.getDeptPath()).toArray(Long[]::new));
				if (StringUtils.isEmpty(userVo.getRole())) {
					throw new ServiceException("角色设置错误");
				}
				String[] roles = userVo.getRole().split(",");
				Long[] roleIds = new Long[roles.length];
				for (SysRole role : allRole) {
					for (int i = 0; i < roles.length; i++) {
						if (roles[i].equals(role.getRoleName())) {
							roleIds[i] = role.getRoleId();
						}
					}
				}

				for (Long roleId : roleIds) {
					if (roleId == null) {
						throw new ServiceException("角色id不能为空");
					}
				}

				ValidatorUtils.validate(user);
				user.setRoleIds(roleIds);
				user.setUpdateBy(operName);
				userService.updateUser(user);
				successNum++;
				successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getUserName()).append(" 更新成功");
			} else {
				failureNum++;
				failureMsg.append("<br/>").append(failureNum).append("、账号 ").append(user.getUserName()).append(" 已存在");
			}
		} catch (Exception e) {
			failureNum++;
			String msg = "<br/>" + failureNum + "、账号 " + user.getUserName() + " 导入失败：";
			failureMsg.append(msg).append(e.getMessage());
			log.error(msg, e);
		}
	}

	private List<Long> getDeptIdByPath(String deptPath) {
		List<Long> result = new ArrayList<Long>();
		
		if (StringUtils.isEmpty(deptPath)) {
			throw new ServiceException("部门信息不能为空");
		}
		String[] deptAll;
		if (deptPath.contains(";")) {
			deptAll = deptPath.split(";");
		} else {
			deptAll = new String[] {deptPath};
		}
		 
		for(String deptString:deptAll) {
			String[] deptPaths = deptString.split("/");
			Long[] deptIds = new Long[deptPaths.length];

			for (int i = 0; i < deptPaths.length; i++) {
				if (i == 0) {
					LambdaQueryWrapper<SysDept> query = new LambdaQueryWrapper<SysDept>();
					//query.eq(SysDept::getDeptName, deptPaths[i]);
					query.eq(SysDept::getParentId, 0);
					List<SysDept> depts = sysDeptMapper.selectList(query);
					if(depts.size() == 0) {
						throw new ServiceException("部门根节点不能为空");
					}else if(depts.size() > 1) {
						throw new ServiceException(deptPaths[i] + "部门名冲突");
					} else {
						deptIds[i] = depts.get(0).getDeptId();
					}
				} else {
					LambdaQueryWrapper<SysDept> query = new LambdaQueryWrapper<SysDept>();
					query.eq(SysDept::getDeptName, deptPaths[i]);
					query.eq(SysDept::getParentId, deptIds[i-1]);
					List<SysDept> depts = sysDeptMapper.selectList(query);
					
					if(depts.size() == 0) {
						//创建部门
						String deptCode = PinyinUtil.getFirstLetter(deptPaths[i], "") + RandomUtil.randomInt(0, 30);
						SysDept dept = new SysDept();
						dept.setDeptName(deptPaths[i]);
						dept.setParentId(deptIds[i-1]);
						dept.setDeptCode(deptCode);
						dept.setStatus(UserConstants.DEPT_NORMAL);
						dept.setDeptType("dept");
						dept.setOrderNum(0l);
						this.sysDeptService.insertDept(dept);
						deptIds[i] = dept.getDeptId();
					}else if(depts.size() > 1) {
						throw new ServiceException(deptPaths[i] + "部门名冲突");
					} else {
						deptIds[i] = depts.get(0).getDeptId();
					}
				}
			}
			
			result.add(deptIds[deptPaths.length-1]);
		}
		
		return result;
	}

	@Override
	public void doAfterAllAnalysed(AnalysisContext context) {

	}

	@Override
	public ExcelResult<SysUserImportVo> getExcelResult() {
		return new ExcelResult<SysUserImportVo>() {

			@Override
			public String getAnalysis() {
				if (failureNum > 0) {
					failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
					throw new ServiceException(failureMsg.toString());
				} else {
					successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
				}
				return successMsg.toString();
			}

			@Override
			public List<SysUserImportVo> getList() {
				return null;
			}

			@Override
			public List<String> getErrorList() {
				return null;
			}
		};
	}
}
