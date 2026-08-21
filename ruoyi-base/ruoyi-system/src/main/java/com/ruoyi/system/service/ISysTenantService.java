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

import com.ruoyi.system.domain.SysTenant;
import com.ruoyi.system.domain.SysTenantModule;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户管理Service接口
 *
 * @author ruoyi
 * @date 2022-03-20
 */
public interface ISysTenantService {

    /**
     * 查询租户管理
     *
     * @param id 租户管理主键
     * @return 租户管理
     */
    SysTenantVo queryById(Long id);

    /**
     * 查询租户购买模块
     *
     * @param tenantId
     * @return
     */
    List<SysBusinessModuleVo> queryBusinessModuleByTenantId(String tenantId);

    /**
     * 查询租户管理列表
     *
     * @param sysTenant 租户管理
     * @return 租户管理集合
     */
    TableDataInfo<SysTenantVo> queryPageList(SysTenantBo bo, PageQuery pageQuery);

    /**
     * 查询租户管理列表
     *
     * @param sysTenant 租户管理
     * @return 租户管理集合
     */
    List<SysTenantVo> queryList(SysTenantBo bo);

    /**
     * 修改租户管理
     *
     * @param sysTenant 租户管理
     * @return 结果
     */
    Boolean insertByBo(SysTenantBo bo);

    /**
     * 新增或修改租户购买模块
     *
     * @param tm
     * @return
     */
    Boolean insertOrUpdateBuyModule(List<SysTenantModule> tms);

    /**
     * 修改租户管理
     *
     * @param sysTenant 租户管理
     * @return 结果
     */
    Boolean updateByBo(SysTenantBo bo);

    /**
     * 校验并批量删除租户管理信息
     *
     * @param ids     需要删除的租户管理主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return 结果
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
