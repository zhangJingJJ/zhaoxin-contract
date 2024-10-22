package com.ruoyi.contract.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractAuditService;
import com.ruoyi.contract.service.IContractFulfilTaskService;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 我的合同下的任务
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
@Validated
@Api(value = "我的合同下的任务管理", tags = {"我的合同下的任务管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/myContractTask")
public class MyContractTaskController extends BaseController {

    private final IContractFulfilTaskService iContractFulfilTaskService;
    private final ContractDraftMapper draftMapper;
    private final IContractAuditService contractAuditService;

    /**
     * 查询我的待办任务。
     */
    @ApiOperation("查询我的履约任务")
    @SaCheckPermission("contract:myContractTask:list")
    @GetMapping("/myContractList")
    public TableDataInfo<ContractDraftVo> todoList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();
        // 查询合同信息
        // 判断filter构建不同的查询sql

        Date yyddmm = DateUtil.parse(DateUtil.today());
        if (bo.getFilter().equals("全部")) {
            List<String> status = new ArrayList<String>();
            status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
            status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
            status.add(ContractEnums.ContractStatusEnums.done.getIndex());
            lqw.in("a.contract_status", status);
        } else if (bo.getFilter().equals("未生效")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());
            lqw.gt("a.effective_time", yyddmm);
            // lqw.ne("a.contract_change_status",
            // ContractEnums.ChangeStatusEnums.doing.getIndex());
        } else if (bo.getFilter().equals("已生效")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());
            lqw.le("a.effective_time", yyddmm);
            lqw.and(i -> i.ge("a.end_time", yyddmm).or().isNull("a.end_time"));
            // lqw.ne("a.contract_change_status",
            // ContractEnums.ChangeStatusEnums.doing.getIndex());
        } else if (bo.getFilter().equals("已截止")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());
            lqw.lt("a.end_time", yyddmm);
            lqw.ne("a.contract_change_status", ContractEnums.ChangeStatusEnums.doing.getIndex());
        } else if (bo.getFilter().equals("已结束")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.done.getIndex());
        } else if (bo.getFilter().equals("中止")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.suspend.getIndex());
        } else if (bo.getFilter().equals("变更中")) {
            lqw.eq("a.contract_status", ContractEnums.ContractStatusEnums.fulfil.getIndex());
            lqw.eq("a.contract_change_status", ContractEnums.ChangeStatusEnums.doing.getIndex());
        }
        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between("b.create_time", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");

        if (StringUtils.isNotEmpty(bo.getEffectiveTimeOrder())) {
            if ("ascending".equals(bo.getEffectiveTimeOrder())) {
                lqw.orderByAsc("a.effective_time");
                lqw.orderByAsc("a.id");
            } else {
                lqw.orderByDesc("a.effective_time");
                lqw.orderByAsc("a.id");
            }

        } else {
            lqw.orderByDesc("b.create_time");
            lqw.orderByAsc("a.id");
        }

        Page<ContractDraftVo> result = draftMapper.pageContractWidthTask(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询即将到期的合同
     */
    @ApiOperation("查询即将到期的合同")
    @SaCheckPermission("contract:myContractTask:list")
    @GetMapping("/contractRemid")
    public TableDataInfo<ContractDraftVo> remidList(ContractDraftBo bo, PageQuery pageQuery) {
        QueryWrapper<ContractDraft> lqw = Wrappers.query();

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        lqw.in("a.contract_status", status);
        lqw.eq(StringUtils.isNotEmpty(bo.getInouttype()), "a.inouttype", bo.getInouttype());
        //lqw.eq("a.contract_charge_id", LoginHelper.getLoginUser().getUserId());
        
        Date remindTime = DateUtils.getStepBeforeDay(new Date(), -45);
        lqw.le("a.end_time", remindTime);

        lqw.like(StringUtils.isNotBlank(bo.getContractName()), "a.contract_name", bo.getContractName());
        lqw.eq(StringUtils.isNotBlank(bo.getContractCode()), "a.contract_code", bo.getContractCode());
        lqw.eq("a.del_flag", "0");

        if (bo.getCreateTimeRange() != null && bo.getCreateTimeRange().size() == 2) {
            lqw.between("b.create_time", new Date(bo.getCreateTimeRange().get(0)),
                new Date(bo.getCreateTimeRange().get(1)));
        }

        if (StringUtils.isNotEmpty(bo.getEffectiveTimeOrder())) {
            if ("ascending".equals(bo.getEffectiveTimeOrder())) {
                lqw.orderByAsc("a.effective_time");
                lqw.orderByAsc("a.id");
            } else {
                lqw.orderByDesc("a.effective_time");
                lqw.orderByAsc("a.id");
            }

        } else {
            lqw.orderByAsc("a.end_time");
            lqw.orderByAsc("a.id");
        }

        Page<ContractDraftVo> result = draftMapper.pageContractWidthTask(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 关闭合同
     */
    @ApiOperation("关闭合同")
    @SaCheckPermission("contract:myContractTask:closeContract")
    @GetMapping("/closeContract")
    public void doneList(Long contractId) {
        contractAuditService.closeContract(contractId);
        R.ok();
    }
    
    /**
     * 续约设置
     */
    @ApiOperation("续约设置")
    @SaCheckPermission("contract:myContractTask:renewedContract")
    @GetMapping("/applySign")
    public void applySign(ContractDraft contractDraft) {
        contractAuditService.applySign(contractDraft);
        R.ok();
    }
}
