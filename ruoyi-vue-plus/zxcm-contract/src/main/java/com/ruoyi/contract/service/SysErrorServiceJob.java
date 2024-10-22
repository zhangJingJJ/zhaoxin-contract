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

/***
 * @ClassName SysErrorServiceJob
 * @Description TODO
 * @Author Administrator
 * @Date 2023/6/21 12:36
 * @Version 1.0
 **/
@Service
public class SysErrorServiceJob {

    @Autowired
    private ISysErrLogService errLogService;
    @Autowired
    private ISysTenantService sysTenantService;

    @XxlJob("errorMsgScheduleHandler")
    public void delBeforeData() {

        // 查询所有租户，如果是
        SysTenantBo bo = new SysTenantBo();
        List<SysTenantVo> tenants = sysTenantService.queryList(bo);

        for (SysTenantVo tenant : tenants) {
            LoginHelper.setIsNoLogin();
            LoginHelper.setCurrentTenantId(tenant.getTenantId());
            errLogService.deleteBeforeData(30);
        }

    }
}
