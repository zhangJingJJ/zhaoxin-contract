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

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.system.domain.SysBusinessModule;
import com.ruoyi.system.domain.SysTenantModule;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 租户模块Mapper接口
 *
 * @author zhaoxinms
 * @date 2022-03-21
 */
public interface SysBusinessModuleMapper extends BaseMapperPlus<SysBusinessModuleMapper, SysBusinessModule, SysBusinessModuleVo> {


    List<SysBusinessModuleVo> selectBusinessModuleByTenantId(@Param("tenantId") String tenantId);
}
