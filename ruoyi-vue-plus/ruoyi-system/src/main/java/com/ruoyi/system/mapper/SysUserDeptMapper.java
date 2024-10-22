package com.ruoyi.system.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.system.domain.SysUserDept;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.vo.SysUserDeptVo;
import com.ruoyi.system.domain.vo.SysUserPostVo;

/**
 * 用户与岗位关联表 数据层
 *
 */
public interface SysUserDeptMapper extends BaseMapperPlus<SysUserDeptMapper, SysUserDept, SysUserDept> {

	@Select("SELECT u.user_id as userId, sys_user_dept.dept_id as deptId, u.user_name as username, u.nick_name as nickName, sys_dept.dept_name as deptName "
			+ "from sys_user_dept inner join sys_user u on sys_user_dept.user_id = u.user_id "
			+ "inner join sys_dept on sys_dept.dept_id = sys_user_dept.dept_id "
			+ "${ew.customSqlSegment}")
	public List<SysUserDeptVo> getListJoinUser(@Param(Constants.WRAPPER) Wrapper wrapper);
	
	@Select("SELECT u.user_id as userId, sys_user_dept.dept_id as deptId, u.user_name as username, u.nick_name as nickName, sys_dept.dept_name as deptName "
			+ "from sys_user_dept inner join sys_user u on sys_user_dept.user_id = u.user_id "
			+ "inner join sys_dept on sys_dept.dept_id = sys_user_dept.dept_id "
			+ "${ew.customSqlSegment}")
	@InterceptorIgnore(tenantLine = "true")
	public List<SysUserDeptVo> getListJoinUserInAllTenant(@Param(Constants.WRAPPER) Wrapper wrapper);
	
}
