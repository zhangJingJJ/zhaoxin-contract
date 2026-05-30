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
     * @author zhaoxinms
     * @date 2022年03月20日
     */
    String getMaxTenantId();

    /**
     * 通过用户名查租户列表
     *
     * @param userName
     * @return java.lang.String
     * @author zhaoxinms
     * @date 2022年03月22日
     */
    List<SysTenant> queryTenantListByUserName(String userName);
}
