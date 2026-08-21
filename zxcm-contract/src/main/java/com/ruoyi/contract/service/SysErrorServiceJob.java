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

package com.ruoyi.contract.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.service.ISysErrLogService;
import com.ruoyi.system.service.ISysTenantService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.xxl.job.core.handler.annotation.XxlJob;

/**
 * 系统错误日志清理计划任务
 *
 * @author zhaoxinms
 */
@Service
public class SysErrorServiceJob {

    @Autowired
    private ISysErrLogService errLogService;
    @Autowired
    private ISysTenantService sysTenantService;

    @XxlJob("errorMsgScheduleHandler")
    public void delBeforeData() {

        // 查询所有租户，逐个清理过期错误日志
        SysTenantBo bo = new SysTenantBo();
        List<SysTenantVo> tenants = sysTenantService.queryList(bo);

        for (SysTenantVo tenant : tenants) {
            LoginHelper.setIsNoLogin();
            LoginHelper.setCurrentTenantId(tenant.getTenantId());
            errLogService.deleteBeforeData(30);
        }

    }
}
