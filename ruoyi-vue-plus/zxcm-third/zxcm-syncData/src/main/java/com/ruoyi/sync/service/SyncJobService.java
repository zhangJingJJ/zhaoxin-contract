package com.ruoyi.sync.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.sync.domain.DingInfo;
import com.ruoyi.sync.util.SynDingTalkUtil;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.service.ISysTenantService;
import com.xxl.job.core.handler.annotation.XxlJob;

@Service
public class SyncJobService {
    @Autowired
    private ISysTenantService sysTenantService;
    @Autowired
    private SynThirdDingTalkService synThirdDingTalkService;
    @Value("${justauth.type.DINGTALK.enabled:false}")
    private boolean enabled;

    /**
     * 同步钉钉用户
     *
     * @throws Exception
     */
    @XxlJob("syncDing")
    public void taskRemindHandler() throws Exception {
        if (enabled) {
            // 查询所有租户，如果是
            SysTenantBo bo = new SysTenantBo();
            List<SysTenantVo> tenants = sysTenantService.queryList(bo);

            if (tenants == null || tenants.isEmpty()) {
                return;
            }

            for (SysTenantVo tenant : tenants) {
                if (tenant == null || StringUtils.isBlank(tenant.getTenantId())) {
                    continue;
                }
                try {
                    LoginHelper.setIsNoLogin();
                    LoginHelper.setCurrentTenantId(tenant.getTenantId());
                    DingInfo config = synThirdDingTalkService.getDingTalkConfig();

                    // 获取Token值
                    JSONObject tokenObject =
                        SynDingTalkUtil.getAccessToken(config.getDingSynAppKey(), config.getDingSynAppSecret());
                    if (!tokenObject.getBoolean("code")) {
                        throw new ServiceException("获取钉钉的access_token失败");
                    }
                    synThirdDingTalkService.syncDingDeptAndUser(tokenObject);
                } finally {
                    LoginHelper.setIsNoLogin(false);
                    LoginHelper.setCurrentTenantId(null);
                }
            }
        }
    }
}
