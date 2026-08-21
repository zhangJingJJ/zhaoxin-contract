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

package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.system.domain.vo.SysUserWithDeprtAndPost;

/**
 * 用户表 数据层
 *
 * @author Lion Li
 */
public interface SysUserMapper extends BaseMapperPlus<SysUserMapper, SysUser, SysUser> {

    Page<SysUser> selectPageUserList(@Param("page") Page<SysUser> page, @Param(Constants.WRAPPER) Wrapper<SysUser> queryWrapper);

    /**
     * 通过合同交接权限查看用户
     * @param page
     * @param queryWrapper
     * @return
     */
    @DataPermission(value = {@DataColumn(key = "userId", value = "u.user_id")},
        resource = DataPermissionResource.workPermission)
    Page<SysUser> selectPageUserListWithP(@Param("page") Page<SysUser> page, @Param(Constants.WRAPPER) Wrapper<SysUser> queryWrapper);

    
    /**
     * 根据条件分页查询用户列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
//    @DataPermission({
//        @DataColumn(key = "deptName", value = "d.dept_id"),
//        @DataColumn(key = "userName", value = "u.user_id")
//    })
    List<SysUser> selectUserList(@Param(Constants.WRAPPER) Wrapper<SysUser> queryWrapper);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
//    @DataPermission({
//        @DataColumn(key = "deptName", value = "d.dept_id"),
//        @DataColumn(key = "userName", value = "u.user_id")
//    })
    Page<SysUser> selectAllocatedList(@Param("page") Page<SysUser> page, @Param(Constants.WRAPPER) Wrapper<SysUser> queryWrapper);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param queryWrapper 查询条件
     * @return 用户信息集合信息
     */
//    @DataPermission({
//        @DataColumn(key = "deptName", value = "d.dept_id"),
//        @DataColumn(key = "userName", value = "u.user_id")
//    })
    Page<SysUser> selectUnallocatedList(@Param("page") Page<SysUser> page, @Param(Constants.WRAPPER) Wrapper<SysUser> queryWrapper);

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 通过手机号查询用户
     *
     * @param phonenumber 手机号
     * @return 用户对象信息
     */
    SysUser selectUserByPhonenumber(String phonenumber);

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    SysUser selectUserById(Long userId);

    @InterceptorIgnore(tenantLine = "1")
	SysUser selectUserByUserNameAndTenantId(Map<String, Object> bizMap);

	@InterceptorIgnore(tenantLine = "1")
	void updateTenantAdminByUserId(SysUser sysUser);

	@InterceptorIgnore(tenantLine = "1")
	void updateBatchByTenantIds(@Param("tenantIds") List<Long> ids);

	@DataPermission(value = {@DataColumn(key = "userId", value = "u.user_id")}, 
			resource = DataPermissionResource.workPermission)
    @Select("select u.USER_ID, u.USER_NAME, u.NICK_NAME from SYS_USER u ${ew.customSqlSegment}")
    public Page<SysUserWithDeprtAndPost> pageUser(Page page, @Param("ew") Wrapper wrapper);
    
    List<SysUser> selectUserListByRoleKey(@Param("roleKey")String roleKey, @Param("tenantId")String tenantId);
    
    @InterceptorIgnore(tenantLine = "true")
    @Select("select count(1) from sys_user " + "${ew.customSqlSegment}")
    int countUserInALlTenant(@Param("ew") Wrapper wrapper);
}
