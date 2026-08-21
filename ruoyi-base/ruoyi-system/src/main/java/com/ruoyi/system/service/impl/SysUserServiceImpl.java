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
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.DataBaseHelper;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.system.domain.SysTenant;
import com.ruoyi.system.domain.SysUserDept;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.SysUserRole;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.event.RegistrySuccessEvent;
import com.ruoyi.system.mapper.*;
import com.ruoyi.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 用户 业务层处理
 *
 * @author Lion Li
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SysUserServiceImpl implements ISysUserService {

	private final SysUserMapper baseMapper;
	private final SysDeptMapper deptMapper;
	private final SysRoleMapper roleMapper;
	private final SysUserRoleMapper userRoleMapper;
	private final SysUserPostMapper userPostMapper;
	private final SysUserDeptMapper userDeptMapper;
	private final SysTenantMapper sysTenantMapper;
	private final SysUserDeptMapper sysUserDeptMapper;
	private static final String USER_CACHE = "SYS_USER_LIST_CACHE";
	@Autowired
	private ApplicationEventPublisher applicationEventPublisher;

	@Override
    public TableDataInfo<SysUser> selectPageUserListWithP(SysUser user, PageQuery pageQuery) {
        Page<SysUser> page = baseMapper.selectPageUserListWithP(pageQuery.build(), this.buildQueryWrapper(user));
        
        //插入部门信息
        for(SysUser u:page.getRecords()) {
            QueryWrapper search2 = new QueryWrapper<>();
            search2.eq("u.user_id", u.getUserId());
            List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
            u.setDeptIds(depts.stream().map(SysUserDeptVo::getDeptId).toArray(Long[]::new));
            u.setDeptNames(depts.stream().map(SysUserDeptVo::getDeptName).toArray(String[]::new));
            //电话加密
            u.setPhonenumber(DesensitizedUtil.mobilePhone(u.getPhonenumber()));
//            //如果username是手机号也加密
//            if(isValidPhoneNumber(u.getUserName())) {
//                u.setUserName(DesensitizedUtil.mobilePhone(u.getUserName()));
//            }
            
        }
        
        return TableDataInfo.build(page);
    }
	
	@Override
	public TableDataInfo<SysUser> selectPageUserList(SysUser user, PageQuery pageQuery) {
		Page<SysUser> page = baseMapper.selectPageUserList(pageQuery.build(), this.buildQueryWrapper(user));
		
		//插入部门信息
		for(SysUser u:page.getRecords()) {
			QueryWrapper search2 = new QueryWrapper<>();
	        search2.eq("u.user_id", u.getUserId());
	        List<SysUserDeptVo> depts = sysUserDeptMapper.getListJoinUser(search2);
	        u.setDeptIds(depts.stream().map(SysUserDeptVo::getDeptId).toArray(Long[]::new));
	        u.setDeptNames(depts.stream().map(SysUserDeptVo::getDeptName).toArray(String[]::new));
	        //电话加密
            u.setPhonenumber(DesensitizedUtil.mobilePhone(u.getPhonenumber()));
//            //如果username是手机号也加密
//            if(isValidPhoneNumber(u.getUserName())) {
//                u.setUserName(DesensitizedUtil.mobilePhone(u.getUserName()));
//            }
		}
		
		return TableDataInfo.build(page);
	}
	
	/**
     * 判断字符串是否为有效的中国大陆手机号码
     * @param phoneNumber 需要验证的手机号码
     * @return 如果是手机号码返回true，否则返回false
     */
    public static boolean isValidPhoneNumber(String phoneNumber) {
        // 正则表达式，用于匹配中国大陆的手机号码
        String regex = "^1[3-9]\\d{9}$";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(phoneNumber).matches();
    }


	@Override
	public void sendAddUserEmail(SysUser user, String password) {
		applicationEventPublisher.publishEvent(new RegistrySuccessEvent(this, user, password));
	}

	/**
	 * 根据条件分页查询用户列表
	 *
	 * @param user 用户信息
	 * @return 用户信息集合信息
	 */
	@Override
	public List<SysUser> selectUserList(SysUser user) {
//    	if(RedisUtils.hasKey(USER_CACHE)) {
//    		return RedisUtils.getCacheList(USER_CACHE);
//    	}else {
//    		List<SysUser> users = baseMapper.selectUserList(this.buildQueryWrapper(user));
//    		RedisUtils.setCacheList(USER_CACHE, users);
//    		return users;
//    	}
		return baseMapper.selectUserList(this.buildQueryWrapper(user));
	}

	/**
	 * 根据条件分页查询用户列表
	 *
	 * @param user 用户信息
	 * @return 用户信息集合信息
	 */
	@Override
	public String getNameByLoginName(String loginName) {
		SysUser sysUser = new SysUser();
		sysUser.setUserName(loginName);
		List<SysUser> users = baseMapper.selectUserList(this.buildQueryWrapper(sysUser));
		if (users.size() == 0) {
			return "";
		} else {
			return users.get(0).getNickName();
		}

	}

	private Wrapper<SysUser> buildQueryWrapper(SysUser user) {
		Map<String, Object> params = user.getParams();
		QueryWrapper<SysUser> wrapper = Wrappers.query();
		wrapper.eq("u.del_flag", UserConstants.USER_NORMAL)
				.eq(ObjectUtil.isNotNull(user.getUserId()), "u.user_id", user.getUserId())
				.eq(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
				.eq(StringUtils.isNotBlank(user.getStatus()), "u.status", user.getStatus())
				.eq(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber())
				.like(StringUtils.isNotEmpty(user.getNickName()), "u.nick_name", user.getNickName())
				.between(params.get("beginTime") != null && params.get("endTime") != null, "u.create_time",
						params.get("beginTime"), params.get("endTime"))
				.and(user.getDeptIds()!=null && user.getDeptIds().length>0, w -> {
					List<SysDept> deptList = deptMapper.selectList(new LambdaQueryWrapper<SysDept>()
							.select(SysDept::getDeptId).apply(DataBaseHelper.findInSet(user.getDeptIds()[0], "ancestors")));
					List<Long> ids = deptList.stream().map(SysDept::getDeptId).collect(Collectors.toList());
					ids.add(user.getDeptIds()[0]);
					String deptSql = "("+StringUtils.join(ids, ",")+")";
					w.exists("select * from sys_user_dept ud where ud.user_id = u.user_id and ud.dept_id in " + deptSql);
				});
		return wrapper;
	}

	/**
	 * 根据条件分页查询已分配用户角色列表
	 *
	 * @param user 用户信息
	 * @return 用户信息集合信息
	 */
	@Override
	public TableDataInfo<SysUser> selectAllocatedList(SysUser user, PageQuery pageQuery) {
		QueryWrapper<SysUser> wrapper = Wrappers.query();
		wrapper.eq("u.del_flag", UserConstants.USER_NORMAL)
		        .like(StringUtils.isNotEmpty(user.getNickName()), "u.nick_name", user.getNickName())
				.eq(ObjectUtil.isNotNull(user.getRoleId()), "r.role_id", user.getRoleId())
				.like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
				.eq(StringUtils.isNotBlank(user.getStatus()), "u.status", user.getStatus())
				.like(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber());
		Page<SysUser> page = baseMapper.selectAllocatedList(pageQuery.build(), wrapper);
		return TableDataInfo.build(page);
	}

	/**
	 * 根据条件分页查询未分配用户角色列表
	 *
	 * @param user 用户信息
	 * @return 用户信息集合信息
	 */
	@Override
	public TableDataInfo<SysUser> selectUnallocatedList(SysUser user, PageQuery pageQuery) {
		List<Long> userIds = userRoleMapper.selectUserIdsByRoleId(user.getRoleId());
		QueryWrapper<SysUser> wrapper = Wrappers.query();
		wrapper.eq("u.del_flag", UserConstants.USER_NORMAL)
				.and(w -> w.ne("r.role_id", user.getRoleId()).or().isNull("r.role_id"))
				.notIn(CollUtil.isNotEmpty(userIds), "u.user_id", userIds)
				.like(StringUtils.isNotBlank(user.getUserName()), "u.user_name", user.getUserName())
				.like(StringUtils.isNotBlank(user.getPhonenumber()), "u.phonenumber", user.getPhonenumber())
				.like(StringUtils.isNotBlank(user.getNickName()), "u.nick_name", user.getNickName());
		
		Page<SysUser> page = baseMapper.selectUnallocatedList(pageQuery.build(), wrapper);
		return TableDataInfo.build(page);
	}

	/**
	 * 通过用户名查询用户
	 *
	 * @param userName 用户名
	 * @return 用户对象信息
	 */
	@Override
	public SysUser selectUserByUserName(String userName) {
		return baseMapper.selectUserByUserName(userName);
	}

	/**
	 * 通过手机号查询用户
	 *
	 * @param phonenumber 手机号
	 * @return 用户对象信息
	 */
	@Override
	public SysUser selectUserByPhonenumber(String phonenumber) {
		return baseMapper.selectUserByPhonenumber(phonenumber);
	}

	/**
	 * 通过用户ID查询用户
	 *
	 * @param userId 用户ID
	 * @return 用户对象信息
	 */
	@Override
	public SysUser selectUserById(Long userId) {
		return baseMapper.selectUserById(userId);
	}

	/**
	 * 查询用户所属角色组
	 *
	 * @param userName 用户名
	 * @return 结果
	 */
	@Override
	public String selectUserRoleGroup(String userName) {
		List<SysRole> list = roleMapper.selectRolesByUserName(userName);
		if (CollUtil.isEmpty(list)) {
			return StringUtils.EMPTY;
		}
		return list.stream().map(SysRole::getRoleName).collect(Collectors.joining(","));
	}

	/**
	 * 校验用户名称是否唯一
	 *
	 * @param userName 用户名称
	 * @return 结果
	 */
	@Override
	public String checkUserNameUnique(String userName) {
		boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, userName));
		if (exist) {
			return UserConstants.NOT_UNIQUE;
		}
		return UserConstants.UNIQUE;
	}

	/**
	 * 校验手机号码是否唯一
	 *
	 * @param user 用户信息
	 * @return
	 */
	@Override
	public String checkPhoneUnique(SysUser user) {
		boolean exist = baseMapper
				.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getPhonenumber, user.getPhonenumber())
						.ne(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId()));
		if (exist) {
			return UserConstants.NOT_UNIQUE;
		}
		return UserConstants.UNIQUE;
	}

	/**
	 * 校验email是否唯一
	 *
	 * @param user 用户信息
	 * @return
	 */
	@Override
	public String checkEmailUnique(SysUser user) {
		boolean exist = baseMapper.exists(new LambdaQueryWrapper<SysUser>().eq(SysUser::getEmail, user.getEmail())
				.ne(ObjectUtil.isNotNull(user.getUserId()), SysUser::getUserId, user.getUserId()));
		if (exist) {
			return UserConstants.NOT_UNIQUE;
		}
		return UserConstants.UNIQUE;
	}

	/**
	 * 校验用户是否允许操作
	 *
	 * @param user 用户信息
	 */
	@Override
	public void checkUserAllowed(SysUser user) {
		if (ObjectUtil.isNotNull(user.getUserId()) && user.isAdmin()) {
			throw new ServiceException("不允许操作超级管理员用户");
		}
	}

	/**
	 * 校验用户是否有数据权限
	 *
	 * @param userId 用户id
	 */
	@Override
	public void checkUserDataScope(Long userId) {
		if (!LoginHelper.isAdmin()) {
			SysUser user = new SysUser();
			user.setUserId(userId);
			List<SysUser> users = this.selectUserList(user);
			if (CollUtil.isEmpty(users)) {
				throw new ServiceException("没有权限访问用户数据！");
			}
		}
	}

	/**
	 * 新增保存用户信息
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	public int insertUser(SysUser user) {
		user.setSystemAdmin("0");
		user.setTenantAdmin("0");
		user.setDelFlag("0");
		user.setUserType("sys_user");
		user.setPasswordChange("1");
		user.setResetPasswordTime(new Date());
		// 新增用户信息
		int rows = baseMapper.insert(user);
		// 新增用户岗位关联
		insertUserPost(user);
		// 新增用户与角色管理
		insertUserRole(user);
		// 新增用户部门关联
		insertUserDept(user);
		return rows;
	}

	/**
	 * 注册用户信息
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
//    @CacheEvict(value=USER_CACHE)
	public boolean registerUser(SysUser user) {
		user.setCreateBy(user.getUserName());
		user.setUpdateBy(user.getUserName());
		return baseMapper.insert(user) > 0;
	}

	/**
	 * 修改保存用户信息
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
//    @CacheEvict(value=USER_CACHE)
	public int updateUser(SysUser user) {
		Long userId = user.getUserId();
		
	    // 删除用户与角色关联
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
        // 新增用户与角色管理
        insertUserRole(user);
		// 删除用户与岗位关联
		userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, userId));
		// 新增用户与岗位管理
		insertUserPost(user);
		//删除用户和部门关联
		userDeptMapper.delete(new LambdaQueryWrapper<SysUserDept>().eq(SysUserDept::getUserId, userId));
		//新增用户和部门关联
		insertUserDept(user);
		return baseMapper.updateById(user);
	}

	/**
	 * 用户授权角色
	 *
	 * @param userId  用户ID
	 * @param roleIds 角色组
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
//    @CacheEvict(value=USER_CACHE)
	public void insertUserAuth(Long userId, Long[] roleIds) {
		userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
		insertUserRole(userId, roleIds);
	}

	/**
	 * 修改用户状态
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
//    @CacheEvict(value=USER_CACHE)
	public int updateUserStatus(SysUser user) {
		return baseMapper.updateById(user);
	}

	/**
	 * 修改用户基本信息
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
//    @CacheEvict(value=USER_CACHE)
	public int updateUserProfile(SysUser user) {
		return baseMapper.updateById(user);
	}

	/**
	 * 修改用户头像
	 *
	 * @param userName 用户名
	 * @param avatar   头像地址
	 * @return 结果
	 */
	@Override
	public boolean updateUserAvatar(String userName, String avatar) {
		return baseMapper.update(null, new LambdaUpdateWrapper<SysUser>().set(SysUser::getAvatar, avatar)
				.eq(SysUser::getUserName, userName)) > 0;
	}

	/**
	 * 重置用户密码
	 *
	 * @param user 用户信息
	 * @return 结果
	 */
	@Override
	public int resetPwd(SysUser user) {
	    user.setPasswordChange("1");
	    user.setResetPasswordTime(new Date());
        user.setLoginDate(new Date());
	    return baseMapper.updateById(user);
	}

	/**
	 * 重置用户密码
	 *
	 * @param userName 用户名
	 * @param password 密码
	 * @return 结果
	 */
	@Override
	public int resetUserPwd(String userName, String password) {
		return baseMapper.update(null, new LambdaUpdateWrapper<SysUser>().set(SysUser::getPassword, password)
		        .set(SysUser::getPasswordChange, '0')
		        .eq(SysUser::getUserName, userName));
	}

	/**
	 * 新增用户角色信息
	 *
	 * @param user 用户对象
	 */
	public void insertUserRole(SysUser user) {
		this.insertUserRole(user.getUserId(), user.getRoleIds());
	}

	/**
	 * 新增用户岗位信息
	 *
	 * @param user 用户对象
	 */
	public void insertUserPost(SysUser user) {
		String posts = user.getPostIds();
		if (ArrayUtil.isNotEmpty(posts)) {
			// 新增用户与岗位管理
			String[] postIds = posts.split(",");
			List<SysUserPost> list = new ArrayList<>(postIds.length);
			for (String postId : postIds) {
				if (StringUtils.isNotEmpty(postId)) {
					SysUserPost up = new SysUserPost();
					up.setUserId(user.getUserId().toString());
					up.setPostId(postId);
					list.add(up);
				}

			}
			userPostMapper.insertBatch(list);
		}
	}
	
	/**
	 * 新增用户部门信息
	 *
	 * @param user 用户对象
	 */
	public void insertUserDept(SysUser user) {
		Long[] deptIds = user.getDeptIds();
		if (deptIds.length>0) {
			// 新增用户与岗位管理
			List<SysUserDept> list = new ArrayList<>(deptIds.length);
			for (Long deptId : deptIds) {
				if (deptId != null) {
					SysUserDept up = new SysUserDept();
					up.setUserId(user.getUserId());
					up.setDeptId(Long.valueOf(deptId));
					list.add(up);
				}

			}
			userDeptMapper.insertBatch(list);
		} else {
			throw new ServiceException("用户归属的部门不能为空");
		}
	}

	/**
	 * 新增用户角色信息
	 *
	 * @param userId  用户ID
	 * @param roleIds 角色组
	 */
	public void insertUserRole(Long userId, Long[] roleIds) {
		if (ArrayUtil.isNotEmpty(roleIds)) {
			// 新增用户与角色管理
			List<SysUserRole> list = new ArrayList<>(roleIds.length);
			for (Long roleId : roleIds) {
				SysUserRole ur = new SysUserRole();
				ur.setUserId(userId);
				ur.setRoleId(roleId);
				list.add(ur);
			}
			userRoleMapper.insertBatch(list);
		}
	}

	/**
	 * 通过用户ID删除用户
	 *
	 * @param userId 用户ID
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	// @CacheEvict(value=USER_CACHE)
	public int deleteUserById(Long userId) {
		// 删除用户与角色关联
		userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, userId));
		// 删除用户与岗位表
		userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().eq(SysUserPost::getUserId, userId));
		//删除用户和部门关联
		userDeptMapper.delete(new LambdaQueryWrapper<SysUserDept>().eq(SysUserDept::getUserId, userId));
		return baseMapper.deleteById(userId);
	}

	/**
	 * 批量删除用户信息
	 *
	 * @param userIds 需要删除的用户ID
	 * @return 结果
	 */
	@Override
	@Transactional(rollbackFor = Exception.class)
	// @CacheEvict(value=USER_CACHE)
	public int deleteUserByIds(Long[] userIds) {
		for (Long userId : userIds) {
			checkUserAllowed(new SysUser(userId));
			checkUserDataScope(userId);
		}
		List<Long> ids = Arrays.asList(userIds);
		// 删除用户与角色关联
		userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getUserId, ids));
		// 删除用户与岗位表
		userPostMapper.delete(new LambdaQueryWrapper<SysUserPost>().in(SysUserPost::getUserId, ids));
		//删除用户和部门关联
		userDeptMapper.delete(new LambdaQueryWrapper<SysUserDept>().in(SysUserDept::getUserId, ids));
		return baseMapper.deleteBatchIds(ids);
	}

	/**
	 * 通过用户账户查询租户列表
	 *
	 * @param userName 用户账户
	 * @return 结果
	 */
	@Override
	public List<SysTenant> queryTenantListByUserName(String userName) {
		return sysTenantMapper.queryTenantListByUserName(userName);
	}

	@Override
	public SysUser selectUserByUserNameAndTenantId(String userName, String tenantId) {
		Map<String, Object> bizMap = new HashMap();
		bizMap.put("userName", userName);
		bizMap.put("tenantId", tenantId);
		return baseMapper.selectUserByUserNameAndTenantId(bizMap);
	}

	/**
	 * 根据条件NickName查询用户Id
	 *
	 * @param user 用户信息
	 * @return 用户信息集合信息
	 */
	@Override
	public Long getIdByUserName(String userName) {
		SysUser sysUser = new SysUser();
		sysUser.setNickName(userName);
		List<SysUser> users = baseMapper.selectUserList(this.buildQueryWrapper(sysUser));
		if (users.size() == 0) {
			return null;
		} else {
			return users.get(0).getUserId();
		}

	}

	@Override
	@Transactional
	public void updateConfig(String config) {
		LambdaUpdateWrapper<SysUser> wrapper = new LambdaUpdateWrapper();
		wrapper.set(SysUser::getConfig, config);
		wrapper.eq(SysUser::getUserId, LoginHelper.getLoginUser().getUserId());
		this.baseMapper.update(null, wrapper);
	}

}
