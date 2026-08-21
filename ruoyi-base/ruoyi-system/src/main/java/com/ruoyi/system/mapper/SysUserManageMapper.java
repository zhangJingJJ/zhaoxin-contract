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

import com.ruoyi.system.domain.SysUserManage;
import com.ruoyi.system.domain.vo.SysUserManageVo;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

/**
 * 用户数据管辖功能Mapper接口
 *
 * @author zhaoxinms
 * @date 2024-06-22
 */
public interface SysUserManageMapper extends BaseMapperPlus<SysUserManageMapper, SysUserManage, SysUserManageVo> {

    @Select("SELECT m.*,u1.nick_name as 'managerUserName', u2.nick_name as 'managedUserName' FROM sys_user_manage m "
        + "left join sys_user u1 on u1.user_id = m.manager_user "
        + "left join sys_user u2 on u2.user_id = m.managed_users ${ew.customSqlSegment}")
    Page<SysUserManageVo> selectUserManageListData(Page<SysUserManageVo> page,
        @Param(Constants.WRAPPER) Wrapper<SysUserManage> queryWrapper);
}
