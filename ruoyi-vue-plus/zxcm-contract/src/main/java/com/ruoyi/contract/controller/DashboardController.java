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
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.ContractReview;
import com.ruoyi.contract.domain.bo.ContractBorrowBo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyBo;
import com.ruoyi.contract.domain.vo.ContractBorrowVo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.mapper.ContractFulfilTaskMapper;
import com.ruoyi.contract.mapper.ContractReviewMapper;
import com.ruoyi.contract.service.IContractBorrowService;
import com.ruoyi.contract.service.IContractDraftService;
import com.ruoyi.contract.service.IContractQualificationApplyService;
import com.ruoyi.contract.service.IContractReviewService;
import com.ruoyi.contract.service.IContractSealService;
import com.ruoyi.contract.service.WorkflowService;
import com.ruoyi.contract.service.impl.ContractFulfilTaskServiceImpl;
import com.ruoyi.coordinate.service.IContractCollabUsersService;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我的任务
 *
 * @author fanhuibin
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
    private final IContractSealService contractSealService;
    private final IContractReviewService contractReviewService;
    private final IContractCollabUsersService collabService;
    private final IContractSealService sealService;
    private final WorkflowService workflowService;
    private final IContractQualificationApplyService iContractQualificationApplyService;
    private final IContractBorrowService iContractBorrowService;
    private final ContractFulfilTaskMapper contractFulfilTaskMapper;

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
        //待我协同数量
        int coorCount = collabService.getMyTodoCount();
        
        //待我用印数量
        int sealCount = sealService.getMytodoCount();
        //待我上传双章数量
        //contractStatus == '4' && contractStampedStatus == '2'  用完印的
        //contractStatus == '5' && contractReviewStatus == '5'  复核失败的
        LambdaQueryWrapper<ContractDraft> lqw = new LambdaQueryWrapper<ContractDraft>();
        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
        status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
        lqw.in(ContractDraft::getContractStatus, status);
        
        lqw.and(wq-> 
            wq.and( wq1 -> wq1.eq(ContractDraft::getContractStampedStatus, ContractEnums.StampStatusEnums.pass.getIndex())
                .eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.signing.getIndex()))
            .or( wq1 -> wq1.eq(ContractDraft::getContractReviewStatus, ContractEnums.ReviewStatusEnums.fail.getIndex())
                .eq(ContractDraft::getContractStatus, ContractEnums.ContractStatusEnums.signed.getIndex())));
        

        lqw.eq(ContractDraft::getDelFlag, "0");
        lqw.eq(ContractDraft::getDrafterId, LoginHelper.getLoginUser().getUserId());
        Long uploadSealCount = contractDraftMapper.countNum(lqw);
        
        //待复核数量
        long toReviewCount = 0;
        if (StpUtil.hasPermission("contract:review:list")) {
            toReviewCount = contractReviewService.getToReviewCount();
        }
        
        //待我修订数量
        long myEditCount = workflowService.getMyEditCount();
        //待我审批数量
        long myAuditCount = workflowService.getMyTodoCount();
        //即将到期合同数量,并且未设置续约
        lqw = new LambdaQueryWrapper<ContractDraft>();
        status = new ArrayList<String>();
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
        
        //待我审批的资质
        long qaTotal = 0;
        if (StpUtil.hasPermission("contract:qualificationApply:applySign")) {
            ContractQualificationApplyBo bo = new ContractQualificationApplyBo();
            bo.setQualificationApplyStatus("1");
            PageQuery pageQuery = new PageQuery();
            TableDataInfo<ContractQualificationApplyVo> qa = iContractQualificationApplyService.queryPageList(bo, pageQuery);
            qaTotal = qa.getTotal();
        }
        
        //待我审批的档案
        long aaTotal = 0;
        if (StpUtil.hasPermission("contract:borrow:check")) {
            ContractBorrowBo bb = new ContractBorrowBo();
            bb.setStatus("0");
            PageQuery pageQuery = new PageQuery();
            TableDataInfo<ContractBorrowVo> aa = iContractBorrowService.pageBorrow(bb, pageQuery);
            aaTotal = aa.getTotal();
        }

        
        //我的待办任务
        LambdaQueryWrapper<ContractFulfilTask> queryWrapper = new LambdaQueryWrapper<ContractFulfilTask>();
        queryWrapper.eq(ContractFulfilTask::getTaskStatus, ContractFulfilTaskServiceImpl.STATUS_UNDO)
        .eq(ContractFulfilTask::getAssigneeUserId, LoginHelper.getUserId())
        .isNotNull(ContractFulfilTask::getDeadline)
        .eq(ContractFulfilTask::getType, "task");
        Long todoTaskCount = contractFulfilTaskMapper.selectCount(queryWrapper);
        
        Map map = new HashMap();
        map.put("coorCount", coorCount);
        map.put("sealCount", sealCount);
        map.put("uploadSealCount", uploadSealCount);
        map.put("toReviewCount", toReviewCount);
        map.put("myEditCount", myEditCount);
        map.put("myAuditCount", myAuditCount);
        map.put("remindCount", remindCount);
        map.put("qualificationAuditCount", qaTotal);
        map.put("borrowAuditCount", aaTotal);
        map.put("todoTaskCount", todoTaskCount);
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
