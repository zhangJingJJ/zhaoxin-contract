package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.system.domain.SysTenant;
import com.ruoyi.system.domain.SysTenantModule;
import com.ruoyi.system.domain.vo.SysTenantVo;

import java.util.List;

/**
 * 租户购买模块管理Mapper接口
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@InterceptorIgnore(tenantLine = "1")
public interface SysTenantModuleMapper extends BaseMapperPlus<SysTenantModuleMapper, SysTenantModule, SysTenant> {


}
