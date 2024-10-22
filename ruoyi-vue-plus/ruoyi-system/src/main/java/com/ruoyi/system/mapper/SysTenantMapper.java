package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.system.domain.SysTenant;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 租户管理Mapper接口
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@InterceptorIgnore(tenantLine = "1")
public interface SysTenantMapper extends BaseMapperPlus<SysTenantMapper, SysTenant, SysTenantVo> {

    /**
     * 获取数据库中最大的租户ID
     *
     * @param
     * @return java.lang.String
     * @author pengju.liao
     * @date 2022年03月20日
     */
    String getMaxTenantId();

    /**
     * 通过用户名查租户列表
     *
     * @param userName
     * @return java.lang.String
     * @author pengju.liao
     * @date 2022年03月22日
     */
    List<SysTenant> queryTenantListByUserName(String userName);
}
