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
 * @author pengju.liao
 * @date 2022-03-21
 */
public interface SysBusinessModuleMapper extends BaseMapperPlus<SysBusinessModuleMapper, SysBusinessModule, SysBusinessModuleVo> {


    List<SysBusinessModuleVo> selectBusinessModuleByTenantId(@Param("tenantId") String tenantId);
}
