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
 * @author yueyang
 * @date 2024-06-22
 */
public interface SysUserManageMapper extends BaseMapperPlus<SysUserManageMapper, SysUserManage, SysUserManageVo> {

    @Select("SELECT m.*,u1.nick_name as 'managerUserName', u2.nick_name as 'managedUserName' FROM sys_user_manage m "
        + "left join sys_user u1 on u1.user_id = m.manager_user "
        + "left join sys_user u2 on u2.user_id = m.managed_users ${ew.customSqlSegment}")
    Page<SysUserManageVo> selectUserManageListData(Page<SysUserManageVo> page,
        @Param(Constants.WRAPPER) Wrapper<SysUserManage> queryWrapper);
}
