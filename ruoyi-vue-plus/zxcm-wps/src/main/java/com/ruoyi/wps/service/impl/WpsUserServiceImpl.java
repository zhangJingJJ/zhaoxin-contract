package com.ruoyi.wps.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.wps.model.UserInfo;
import com.ruoyi.wps.service.UserService;

@Service
public class WpsUserServiceImpl implements UserService{
	@Autowired
	private SysUserMapper sysUserMapper;

	@Override
	public List<UserInfo> fetchUsers(List<String> userIds) {
		//通过用户id获取用户信息
		LambdaQueryWrapper<SysUser> q = new LambdaQueryWrapper<SysUser>();
		q.in(SysUser::getUserId, userIds);
		List<SysUser> users = sysUserMapper.selectList(q);
		List<UserInfo> info = new ArrayList<UserInfo>();
		
		for(SysUser u:users) {
			UserInfo i = new UserInfo();
			i.setId(u.getUserId().toString());
			i.setName(u.getNickName());
			info.add(i);
		}
		
		return info;
	}

}
