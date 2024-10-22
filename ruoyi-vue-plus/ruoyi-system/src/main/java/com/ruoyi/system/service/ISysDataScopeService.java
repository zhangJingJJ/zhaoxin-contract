package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;

/**
 * 通用 数据权限 服务
 *
 * @author Lion Li
 */
public interface ISysDataScopeService {

    /**
     * 获取角色自定义权限
     *
     * @param roleId 角色id
     * @return 部门id组
     */
    String getRoleCustom(Long roleId);

    /**
     * 获取部门及以下权限
     *
     * @param deptId 部门id
     * @return 部门id组
     */
    String getDeptAndChild(Long deptId);

	/**
	 * 查询我是部门负责人的用户
	 * @return
	 */
	String getMyDeptUser(LoginUser user);

	String getMyDeptAndChildUser(LoginUser user);

	/**
	 *
	 * 查询单位下的用户
	 * @return
	 */
	String getDeptUser(LoginUser user);

	/**
	 * 
	 *  查询单位下的用户和下级单位下的用户
	 * @return
	 */
	String getDeptAndChildUser(LoginUser user);

}
