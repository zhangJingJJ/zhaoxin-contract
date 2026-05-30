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

package com.ruoyi.workflow.engine.listener;

import java.util.ArrayList;
import java.util.List;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.activiti.engine.impl.el.FixedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.alibaba.druid.util.StringUtils;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.system.mapper.SysUserMapper;

//会签
@Component
public class GroupCounterSignListener implements ExecutionListener {

	private static final long serialVersionUID = 1L;
	private FixedValue roleList;
	private FixedValue userList;
	private FixedValue type;
	@Autowired
	private SysUserMapper userMapper;

	@Override
	public void notify(DelegateExecution execution) {
		String eventName = execution.getEventName();
		if ("start".equals(eventName)) {
			try {
				String userType = type.getValue(execution).toString();
				List<String> assigneeList = new ArrayList<>();
				if (userType.equals("role")) {
					if (roleList != null) {
						String roles = (String) roleList.getValue(execution);
						String[] rolesArray = roles.split(",");

						for (String s : rolesArray) {
							List<SysUser> list = userMapper.selectUserListByRoleKey(s, LoginHelper.getTenantId());
							for (SysUser user : list) {
								if (StringUtils.isEmpty(user.getStatus()) || user.getStatus().equals("1")) {
									// 状态不明或者禁用的账号不添加待办
								} else {
									assigneeList.add(user.getUserName());
								}
							}
						}
					}
				}
				if (userType.equals("user")) {
					if (userList != null) {
						String users = (String) userList.getValue(execution);
						String[] usersArray = users.split(",");
						for (String s : usersArray) {
							assigneeList.add(s);
						}
					}
				}
				execution.setVariable("assigneeList", assigneeList);
			} catch (NullPointerException e) {
				//可能是获取不到type
				// 旧版实现
				List<String> assigneeList = new ArrayList<>();
				// 判断roleList
				if (roleList != null) {
					String roles = (String) roleList.getValue(execution);
					String[] rolesArray = roles.split(",");

					for (String s : rolesArray) {
						List<SysUser> list = userMapper.selectUserListByRoleKey(s, LoginHelper.getTenantId());
						for (SysUser user : list) {
							if (StringUtils.isEmpty(user.getStatus()) || user.getStatus().equals("1")) {
								// 状态不明或者禁用的账号不添加待办
							} else {
								assigneeList.add(user.getUserName());
							}
						}
					}
				}
				// 判断userList
				if (userList != null) {
					String users = (String) userList.getValue(execution);
					String[] usersArray = users.split(",");
					for (String s : usersArray) {
						assigneeList.add(s);
					}
				}
				execution.setVariable("assigneeList", assigneeList);
			}
		}
	}

	public FixedValue getRoleList() {
		return roleList;
	}

	public void setRoleList(FixedValue roleList) {
		this.roleList = roleList;
	}

}
