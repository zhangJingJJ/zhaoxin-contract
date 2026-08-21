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

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.system.domain.SysUserPost;
import com.ruoyi.system.domain.vo.SysUserPostVo;

/**
 * 用户与岗位关联表 数据层
 *
 */
public interface SysUserPostMapper extends BaseMapperPlus<SysUserPostMapper, SysUserPost, SysUserPostVo> {

	@Select("SELECT u.user_id as userId, post_id as postId, u.user_name as username "
			+ "from sys_user_post left join sys_user u on sys_user_post.user_id = u.user_id "
			+ "${ew.customSqlSegment}")
	public List<SysUserPostVo> getListJoinUser(@Param("ew") Wrapper wrapper);
}
