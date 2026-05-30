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

package com.ruoyi.system.service;

import com.ruoyi.system.domain.SysUserManage;
import com.ruoyi.system.domain.vo.SysUserManageVo;
import com.ruoyi.system.domain.bo.SysUserManageBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户数据管辖功能Service接口
 *
 * @author zhaoxinms
 * @date 2024-06-22
 */
public interface ISysUserManageService {

    /**
     * 查询用户数据管辖功能
     */
    SysUserManageVo queryById(String id);

    /**
     * 查询用户数据管辖功能列表
     */
    TableDataInfo<SysUserManageVo> queryPageList(SysUserManageBo bo, PageQuery pageQuery);

    /**
     * 查询用户数据管辖功能列表
     */
    List<SysUserManageVo> queryList(SysUserManageBo bo);

    /**
     * 修改用户数据管辖功能
     */
    Boolean insertByBo(SysUserManageBo bo);

    /**
     * 修改用户数据管辖功能
     */
    Boolean updateByBo(SysUserManageBo bo);

    /**
     * 校验并批量删除用户数据管辖功能信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
