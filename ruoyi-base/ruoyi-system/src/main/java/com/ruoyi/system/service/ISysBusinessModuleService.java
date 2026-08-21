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

import com.ruoyi.system.domain.SysBusinessModule;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import com.ruoyi.system.domain.bo.SysBusinessModuleBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户模块Service接口
 *
 * @author zhaoxinms
 * @date 2022-03-21
 */
public interface ISysBusinessModuleService {

    /**
     * 查询租户模块
     *
     * @param id 租户模块主键
     * @return 租户模块
     */
    SysBusinessModuleVo queryById(Long id);

    /**
     * 查询租户模块的菜单
     *
     * @param moduleId 租户模块主键
     * @return 租户模块
     */
    List<Long> selectMenuListByModuleId(Long moduleId);

    /**
     * 查询租户模块列表
     *
     * @param sysBusinessModule 租户模块
     * @return 租户模块集合
     */
    TableDataInfo<SysBusinessModuleVo> queryPageList(SysBusinessModuleBo bo, PageQuery pageQuery);

    /**
     * 查询租户模块列表
     *
     * @param sysBusinessModule 租户模块
     * @return 租户模块集合
     */
    List<SysBusinessModuleVo> queryList(SysBusinessModuleBo bo);

    /**
     * 新增租户模块
     *
     * @param sysBusinessModule 租户模块
     * @return 结果
     */
    Boolean insertByBo(SysBusinessModuleBo bo);

    /**
     * 修改租户模块
     *
     * @param sysBusinessModule 租户模块
     * @return 结果
     */
    Boolean updateByBo(SysBusinessModuleBo bo);

    /**
     * 校验并批量删除租户模块信息
     *
     * @param ids     需要删除的租户模块主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return 结果
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
