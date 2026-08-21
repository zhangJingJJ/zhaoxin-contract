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

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.service.ITContractCounterpartService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.notify.util.PushNotifyUtil;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysTenantService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 计划任务执行
 *
 * @author zhaoxinms
 *
 */
@Service
public class ContractJobService {

    private static final Logger log = LoggerFactory.getLogger(ContractJobService.class);

    @Autowired
    private PushNotifyUtil pushNotifyUtil;
    @Autowired
    private IContractBorrowService iContractBorrowService;
    @Autowired
    private IContractDraftService iContractDraftService;
    @Autowired
    private ITContractCounterpartService counterpartService;
    @Autowired
    private ISysConfigService sysConfigService;
    @Autowired
    private IContractAuditService contractAuditService;
    @Autowired
    private ISysTenantService sysTenantService;
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private SysLoginService sysLoginService;

    /**
     * 合同完成自动关闭
     */
    public void closeContract() {
        String closeContractAuto = sysConfigService.selectConfigByKey("sys.closeContract.auto");
        if ("true".equals(closeContractAuto)) {
            // 查询已经到期的合同，全部关闭
            try {
                List<ContractDraft> drafts = iContractDraftService.getClosedContract();
                for (ContractDraft draft : drafts) {
                    try {
                        this.contractAuditService.closeContract(Long.valueOf(draft.getId()));
                    } catch (Exception e) {
                        // 单个合同关闭异常，记录后跳过，避免影响其他合同
                        log.error("自动关闭合同失败，合同ID：{}", draft.getId(), e);
                    }
                }
            } catch (ParseException e) {
                log.error("自动关闭合同任务执行失败", e);
            }
        }
    }

    /**
     * 档案收回任务
     *
     * @throws Exception
     */
    @XxlJob("archiveReturnHandler")
    public void archiveReturnHandler() throws Exception {
        XxlJobHelper.log("执行档案归还操作.");

        // 查询所有租户，依次执行档案归还
        SysTenantBo bo = new SysTenantBo();
        List<SysTenantVo> tenants = sysTenantService.queryList(bo);

        for (SysTenantVo tenant : tenants) {
            LoginHelper.setIsNoLogin();
            LoginHelper.setCurrentTenantId(tenant.getTenantId());
            iContractBorrowService.returnContract();
        }

    }
}
