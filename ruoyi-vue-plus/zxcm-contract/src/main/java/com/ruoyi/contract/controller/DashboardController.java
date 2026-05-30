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

package com.ruoyi.contract.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.common.helper.DataPermissionHelper;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractBorrowService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.contract.service.WorkflowService;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我的任务
 *
 * @author zhaoxinms
 * @date 2022-10-14
 */
@Validated
@Api(value = "首页", tags = {"首页"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/dashboard")
public class DashboardController extends BaseController {

    private final IContractDraftService iContractDraftService;
    private final ContractDraftMapper contractDraftMapper;
    private final WorkflowService workflowService;
    private final IContractBorrowService iContractBorrowService;

    /**
     * 查询我的首页数据
     * 
     * @return
     */
    @ApiOperation("查询我的首页数据")
    @GetMapping("/contractCount")
    public R<Map> dashboard() {

        String s = DataPermissionHelper.getContractDataPermissionSql(LoginHelper.getLoginUser(), "contract_charge_id",
            DataPermissionResource.dashboardPermission);
        if (StringUtils.isNotEmpty(s)) {
            s = " AND " + s;
        }

        LambdaQueryWrapper<ContractDraft> draft = new LambdaQueryWrapper();
        draft.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.draft.getIndex());
        draft.last(s);
        Long draftCount = contractDraftMapper.selectCount(draft);

        LambdaQueryWrapper<ContractDraft> audit = new LambdaQueryWrapper();
        audit.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.audit.getIndex());
        audit.last(s);
        Long auditCount = contractDraftMapper.selectCount(audit);

        LambdaQueryWrapper<ContractDraft> signing = new LambdaQueryWrapper();
        signing.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.signing.getIndex());
        signing.last(s);
        Long signingCount = contractDraftMapper.selectCount(signing);

        LambdaQueryWrapper<ContractDraft> signed = new LambdaQueryWrapper();
        signed.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.signed.getIndex());
        signed.last(s);
        Long signedCount = contractDraftMapper.selectCount(signed);

        LambdaQueryWrapper<ContractDraft> fulfil = new LambdaQueryWrapper();
        Date yyddmm = DateUtil.parse(DateUtil.today());
        fulfil.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.fulfil.getIndex());
        fulfil.le(ContractDraft::getEffectiveTime, yyddmm);
        fulfil.and(i -> i.ge(ContractDraft::getEndTime, yyddmm).or().isNull(ContractDraft::getEndTime));
        fulfil.last(s);
        Long fulfilCount = contractDraftMapper.selectCount(fulfil);

        LambdaQueryWrapper<ContractDraft> suspend = new LambdaQueryWrapper();
        suspend.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.suspend.getIndex());
        suspend.last(s);
        Long suspendCount = contractDraftMapper.selectCount(suspend);

        LambdaQueryWrapper<ContractDraft> done = new LambdaQueryWrapper();
        done.eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.done.getIndex());
        done.last(s);
        Long doneCount = contractDraftMapper.selectCount(done);

        // 查询即将到期的合同
        LambdaQueryWrapper<ContractDraft> lqw = new LambdaQueryWrapper<ContractDraft>();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        lqw.in(ContractDraft::getContractStatus, status);
        Date remindTime = DateUtils.getStepBeforeDay(new Date(), -45);
        lqw.le(ContractDraft::getEndTime, remindTime);
        lqw.eq(ContractDraft::getDelFlag, "0");
        Long remindCount = contractDraftMapper.countNum(lqw);

        Map map = new HashMap();
        if (StpUtil.hasPermission("contract:seal:list")) {
            map.put("sealP", true);
        } else {
            map.put("sealP", false);
        }
        if (StpUtil.hasPermission("contract:review:list")) {
            map.put("reviewP", true);
        } else {
            map.put("reviewP", false);
        }

        map.put("draftCount", draftCount);
        map.put("signingCount", signingCount);
        map.put("signedCount", signedCount);
        map.put("fulfilCount", fulfilCount);
        map.put("doneCount", doneCount);
        map.put("suspendCount", suspendCount);
        map.put("auditCount", auditCount);
        map.put("remindCount", remindCount);
        return R.ok(map);
    }
    
    /**
     * 查询所有的菜单上的待办消息数量
     * @return
     */
    @ApiOperation("查询我的首页数据")
    @GetMapping("/todoCount")
    public R<Map> todoCount() {
        
        //待我审批数量
        long myAuditCount = workflowService.getMyTodoCount();
        //即将到期合同数量,并且未设置续约
        LambdaQueryWrapper<ContractDraft> lqw = new LambdaQueryWrapper<ContractDraft>();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        lqw.in(ContractDraft::getContractStatus, status);
        Date remindTime = DateUtils.getStepBeforeDay(new Date(), -45);
        lqw.le(ContractDraft::getEndTime, remindTime);
        lqw.eq(ContractDraft::getDelFlag, "0");
        lqw.isNull(ContractDraft::getRenewedStatus);
        String s = DataPermissionHelper.getContractDataPermissionSql(LoginHelper.getLoginUser(), "contract_charge_id",
            DataPermissionResource.dashboardPermission);
        if (StringUtils.isNotEmpty(s)) {
            s = " AND " + s;
        }
        lqw.last(s);
        Long remindCount = contractDraftMapper.countNum(lqw);
        
        //待我审批的档案
        long aaTotal = 0;
        if (StpUtil.hasPermission("contract:borrow:check")) {
            ContractBorrowBo bb = new ContractBorrowBo();
            bb.setStatus("0");
            PageQuery pageQuery = new PageQuery();
            TableDataInfo<ContractBorrowVo> aa = iContractBorrowService.pageBorrow(bb, pageQuery);
            aaTotal = aa.getTotal();
        }
        
        Map map = new HashMap();
        map.put("myAuditCount", myAuditCount);
        map.put("remindCount", remindCount);
        map.put("borrowAuditCount", aaTotal);
        return R.ok(map);
    }
    
    
    /**
     * 查询我的待办任务。
     */
    @ApiOperation("查询我的合同列表")
    @GetMapping("/myContractList")
    public TableDataInfo<ContractDraftVo> myContractList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.draft.getIndex());
        status.add(ContractEnums.ContractStatusEnums.audit.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());  
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());  
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());
        lqw.in("a.contract_status", status);
        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.like(StringUtils.isNotBlank(bo.getPartnerNames()), "a.partner_names", bo.getPartnerNames());
        lqw.eq("a.drafter_id", LoginHelper.getLoginUser().getUserId());
        lqw.eq("a.del_flag", "0");
        lqw.orderByDesc("a.create_time");
        Page<ContractDraftVo> result = contractDraftMapper.pageContractWithoutPermission(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
}
