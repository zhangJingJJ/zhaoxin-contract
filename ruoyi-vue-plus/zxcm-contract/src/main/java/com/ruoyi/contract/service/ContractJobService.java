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

/**
 * 计划任务执行
 *
 * @author huibi
 *
 */
@Service
public class ContractJobService {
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

//    /**
//     * 计划任务提醒
//     * @throws Exception
//     */
//    public void notifySchedule() throws Exception {
//        // 计划任务如果需要修改表的内容，这个是跳过用户登录状态校验的配置
//        List<NotifySchedule> list = notifyScheduleMapper.selectList();
//        for (NotifySchedule notifySchedule : list) {
//            try {
//                String templateCode = notifySchedule.getTemplateCode();
//
//                Long spanTime = notifySchedule.getSpanTime();
//                Date currentDate = new Date();
//                List<Date> dates = notifyScheduleService.getDateRange(currentDate, spanTime);
//
//                // 资质到期提醒
//                certificateEndNotify(notifySchedule, templateCode, dates);
//
//                // 合同到期提醒
//                contractEndNotify(notifySchedule, templateCode, dates);
//
//                // 盖章后的合同提醒收回合同
//                backContractNotify(notifySchedule, templateCode, dates);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//    }
//
//    private void certificateEndNotify(NotifySchedule notifySchedule, String templateCode, List<Date> dates) {
//        if (notifySchedule.getBizType().equals(MessageBizEnums.CERTIFICATE_END.getIndex())) {
//            TContractCounterpartBo bo = new TContractCounterpartBo();
//            List<TContractCounterpartVo> counterparts = counterpartService.queryList(bo);
//            for (TContractCounterpartVo t : counterparts) {
//                if (t.getAttachments() != null) {
//                    JSONArray array = JSONUtil.parseArray(t.getAttachments());
//                    for (int i = 0; i < array.size(); i++) {
//                        JSONObject current = array.getJSONObject(i);
//                        if (current.containsKey("endDate") && current.containsKey("forever")
//                            && current.getInt("forever") == 0) {
//                            String endDate = current.getStr("endDate");
//
//                            if (StringUtils.isNotEmpty(endDate)
//                                && DateUtil.format(dates.get(1), "yyyy-MM-dd").equals(endDate)) {
//                                Map<String, String> map = new HashMap<String, String>();
//                                map.put("partnerName", t.getContractCounterpartName());
//                                map.put("certificate", current.getStr("name"));
//                                map.put("date", endDate);
//
//                                sendPushNotify(notifySchedule, templateCode, t.getContractCounterpartHead(), map);
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//
//    private void backContractNotify(NotifySchedule notifySchedule, String templateCode, List<Date> dates)
//        throws ParseException {
//        if (notifySchedule.getBizType().equals(MessageBizEnums.BACK_CONTRACT.getIndex())) {
//            List<ContractDraft> endList = iContractDraftService.getBackContract(dates.get(0), dates.get(1));
//            for (ContractDraft vo : endList) {
//                Map<String, String> map = new HashMap<String, String>();
//                map.put("contractName", vo.getContractName());
//                map.put("contractCode", vo.getContractCode());
//
//                sendPushNotify(notifySchedule, templateCode, vo.getContractChargeId(), map);
//
//            }
//        }
//    }
//
//    private void contractEndNotify(NotifySchedule notifySchedule, String templateCode, List<Date> dates)
//        throws ParseException {
//        if (notifySchedule.getBizType().equals(MessageBizEnums.CONTRACT_END.getIndex())) {
//            List<ContractDraft> endList = iContractDraftService.getCloingContract(dates.get(0), dates.get(1));
//            for (ContractDraft vo : endList) {
//                Map<String, String> map = new HashMap<String, String>();
//                map.put("contractName", vo.getContractName());
//                map.put("date", DateUtils.parseDateToStr("yyyy-MM-dd", vo.getEndTime()));
//                map.put("contractCode", vo.getContractCode());
//
//                sendPushNotify(notifySchedule, templateCode, vo.getContractChargeId(), map);
//            }
//        }
//    }
//
//    // 查询某一天的推送计划
//    public void showNotifySchedule(NotifySchedule notifySchedule, Date date) throws ParseException {
//        // TODO 实现一个功能可以查看任意一天需要推送的合同信息
//    }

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
                        // 合同关闭异常，跳过。
                        e.printStackTrace();
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 档案收回任务
     *
     * @throws Exception
     */
    //@XxlJob("archiveReturnHandler")
    public void archiveReturnHandler() throws Exception {
        //XxlJobHelper.log("执行档案归还操作.");

        // 查询所有租户，如果是
        SysTenantBo bo = new SysTenantBo();
        List<SysTenantVo> tenants = sysTenantService.queryList(bo);

        for (SysTenantVo tenant : tenants) {
            LoginHelper.setIsNoLogin();
            LoginHelper.setCurrentTenantId(tenant.getTenantId());
            iContractBorrowService.returnContract();
        }

    }
    
//    private void sendPushNotify(NotifySchedule notifySchedule, String templateCode, String chargeId,
//        Map<String, String> map) {
//        // 推送负责人
//        if (StringUtils.isNotEmpty(notifySchedule.getToUsers())) {
//            String[] userIds = notifySchedule.getToUsers().split(",");
//            pushNotifyUtil.sendMessage(templateCode, map, notifySchedule.getToUsers());
//
//            // 如果userIds包含相对方负责人，就不需要再推送负责人
//            if (!ArrayUtil.contains(userIds, chargeId)) {
//                // 推送负责人
//                pushNotifyUtil.sendMessage(templateCode, map, chargeId);
//            }
//        } else {
//            // 推送负责人
//            pushNotifyUtil.sendMessage(templateCode, map, chargeId);
//        }
//    }
}
