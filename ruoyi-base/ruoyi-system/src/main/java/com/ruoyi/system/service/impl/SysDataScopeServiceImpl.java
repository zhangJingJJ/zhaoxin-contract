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

package com.ruoyi.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.system.domain.SysRoleDept;
import com.ruoyi.system.domain.SysUserDept;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysRoleDeptMapper;
import com.ruoyi.system.mapper.SysUserDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDataScopeService;
import com.ruoyi.system.service.ISysDeptService;

import lombok.RequiredArgsConstructor;

import org.apache.commons.lang3.ArrayUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service("sdss")
public class SysDataScopeServiceImpl implements ISysDataScopeService {

	private final SysRoleDeptMapper roleDeptMapper;
	private final SysDeptMapper deptMapper;
	private final SysUserMapper userMapper;
	private final ISysDeptService sysDeptService; 
	private final SysUserDeptMapper sysUserDeptMapper;

	@Override
	public String getRoleCustom(Long roleId) {
		List<SysRoleDept> list = roleDeptMapper.selectList(new LambdaQueryWrapper<SysRoleDept>()
				.select(SysRoleDept::getDeptId).eq(SysRoleDept::getRoleId, roleId));
		if (CollUtil.isNotEmpty(list)) {
			return list.stream().map(rd -> Convert.toStr(rd.getDeptId())).collect(Collectors.joining(","));
		}
		return null;
	}

	@Override
	public String getDeptAndChild(Long deptId) {
		List<SysDept> list = deptMapper.selectList(new LambdaQueryWrapper<SysDept>().select(SysDept::getDeptId)
				.eq(SysDept::getDeptId, deptId).or().apply("find_in_set({0},ancestors)", deptId));
		if (CollUtil.isNotEmpty(list)) {
			return list.stream().map(d -> Convert.toStr(d.getDeptId())).collect(Collectors.joining(","));
		}
		return null;
	}

	/**
	 * 
	 *  查询单位下的用户和下级单位下的用户
	 * @return
	 */
	@Override
	public String getDeptAndChildUser(LoginUser user) {
		QueryWrapper<SysUserDeptVo> search2 = new QueryWrapper<>();
        search2.eq("u.user_id", user.getUserId());
        List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
        if(depts.size() == 0) {
        	return null;
        }
        //查询全部部门
    	LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<SysDept>();
    	wrapper.eq(SysDept::getStatus, "0");
		List<SysDept> list = this.deptMapper.selectList(wrapper);
		
		List<SysDept> result = new ArrayList<SysDept>();
		for(SysDept dept:list) {
			for(SysUserDeptVo md:depts) {
				if(dept.getDeptId().equals(md.getDeptId())) {
					//我管理的部门
					result.add(dept);
					break;
				} else {
					String[] ids = dept.getAncestors().split(",");
					if(ArrayUtils.contains(ids, md.getDeptId().toString())) {
						//是子部门
						result.add(dept);
						break;
					}
				}
			}
		}
	        
		if (list.size() > 0) {
			List<SysUserDept> userList = sysUserDeptMapper.selectList(
					new LambdaQueryWrapper<SysUserDept>().in(SysUserDept::getDeptId, result.stream().map(t->t.getDeptId()).collect(Collectors.toList())));
			if (userList.size() > 0) {
				StringBuffer sbuffer = new StringBuffer();
				for (int i = 0; i < userList.size(); i++) {
					sbuffer.append("\'" + userList.get(i).getUserId() + "\',");
				}
				String s = sbuffer.substring(0, sbuffer.length() - 1);
				return s;
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	/**
	 *
	 * 查询单位下的用户
	 * @return
	 */
	@Override
	public String getDeptUser(LoginUser user) {
		QueryWrapper<SysUserDeptVo> search2 = new QueryWrapper<>();
        search2.eq("u.user_id", user.getUserId());
        List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
        if(depts.size() == 0) {
        	return null;
        }
	        
		List<SysUserDept> userList = sysUserDeptMapper.selectList(
				new LambdaQueryWrapper<SysUserDept>().in(SysUserDept::getDeptId, depts.stream().map(t -> t.getDeptId()).collect(Collectors.toList())));
		if (userList.size() > 0) {
			StringBuffer sbuffer = new StringBuffer();
			for (int i = 0; i < userList.size(); i++) {
				sbuffer.append("\'" + userList.get(i).getUserId() + "\',");
			}
			String s = sbuffer.substring(0, sbuffer.length() - 1);
			return s;
		} else {
			return null;
		}
	}
	
	/**
	 *查询我负责的用户
	 * @return
	 */
	@Override
	public String getMyDeptUser(LoginUser user) {
		SysUser myUser = this.userMapper.selectById(user.getUserId());
		List<SysDept> depts = this.sysDeptService.getMyDept(myUser);
		List<Long> deptIds = depts.stream().map(SysDept::getDeptId).collect(Collectors.toList());
//		List<SysUser> userList = userMapper.selectList(
//				new LambdaQueryWrapper<SysUser>().select(SysUser::getUserId).in(SysUser::getDeptId, deptIds));
		List<SysUserDept> userList = sysUserDeptMapper.selectList(
				new LambdaQueryWrapper<SysUserDept>().in(SysUserDept::getDeptId, deptIds));
		
		SysUserDept myUserDept = new SysUserDept();
		myUserDept.setUserId(myUser.getUserId());
		userList.add(myUserDept);//负责人可能不在自己负责的部门
		
		if (userList.size() > 0) {
			StringBuffer sbuffer = new StringBuffer();
			for (int i = 0; i < userList.size(); i++) {
				sbuffer.append("\'" + userList.get(i).getUserId() + "\',");
			}
			String s = sbuffer.substring(0, sbuffer.length() - 1);
			return s;
		} else {
			return null;
		}
	}
	
	@Override
	public String getMyDeptAndChildUser(LoginUser user) {
		SysUser myUser = this.userMapper.selectById(user.getUserId());
		List<SysDept> childDepts = this.sysDeptService.getMyDeptAndChildDept(myUser);
		List<Long> deptIds = childDepts.stream().map(SysDept::getDeptId).collect(Collectors.toList());
		
		List<SysUserDept> userList = new ArrayList<SysUserDept>();
		if(deptIds.size() == 0) {
			//我没有管理任何部门
			
		} else {
//			userList = userMapper.selectList(
//					new LambdaQueryWrapper<SysUser>().select(SysUser::getUserId).in(SysUser::getDeptId, deptIds));
			userList = sysUserDeptMapper.selectList(
					new LambdaQueryWrapper<SysUserDept>().in(SysUserDept::getDeptId, deptIds));
			
			
		}
		SysUserDept myUserDept = new SysUserDept();
		myUserDept.setUserId(myUser.getUserId());
		userList.add(myUserDept);//负责人可能不在自己负责的部门
		if (userList.size() > 0) {
			StringBuffer sbuffer = new StringBuffer();
			for (int i = 0; i < userList.size(); i++) {
				sbuffer.append("\'" + userList.get(i).getUserId() + "\',");
			}
			String s = sbuffer.substring(0, sbuffer.length() - 1);
			return s;
		} else {
			return null;
		}
	}
}
