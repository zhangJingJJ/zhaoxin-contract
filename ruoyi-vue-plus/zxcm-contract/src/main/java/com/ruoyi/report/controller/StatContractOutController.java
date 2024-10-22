package com.ruoyi.report.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.report.domain.vo.ContractBotStatVo;
import com.ruoyi.report.domain.vo.ContractMidStatVo;
import com.ruoyi.report.domain.vo.NameAmountInfo;
import com.ruoyi.report.domain.vo.NameCountInfo;
import com.ruoyi.report.domain.vo.StatContractDraftVo;
import com.ruoyi.report.service.IContractStatService;
import com.ruoyi.util.StatDateUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同付款统计", tags = {"合同付款统计"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/stat/contractOut")
public class StatContractOutController extends BaseController {
    @Autowired
    private IContractStatService contractStatService;

    @Autowired
    private IFormService formService;

    @ApiOperation("上半部分第1张图合同签约数统计")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/top1")
    public R<List<NameCountInfo>> top1(String startDate, String endDate) {
        List<Long> dates = StatDateUtil.getStartAndEndDate(startDate, endDate);
        ContractMidStatVo vo = new ContractMidStatVo();
        FormBo bo = new FormBo();
        bo.setParentId(0L);
        List<FormVo> forms = formService.queryList(bo);
        contractStatService.getContractCountByType(vo, forms, dates, null);
        return R.ok(vo.getOutCountList());
    }

    @ApiOperation("上半部分第2张图合同签约金额统计")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/top2")
    public R<List<NameAmountInfo>> top2(String startDate, String endDate) {
        List<Long> dates = StatDateUtil.getStartAndEndDate(startDate, endDate);
        ContractMidStatVo vo = new ContractMidStatVo();
        FormBo bo = new FormBo();
        bo.setParentId(0L);
        List<FormVo> forms = formService.queryList(bo);
        contractStatService.getContractAmountByType(vo, forms, dates, null);
        return R.ok(vo.getOutAmountList());
    }

    @ApiOperation("上半部分第3张图，已经金额统计")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/top3")
    public R<List<NameAmountInfo>> top3(String startDate, String endDate) {
        List<Long> dates = StatDateUtil.getStartAndEndDate(startDate, endDate);
        ContractMidStatVo vo = new ContractMidStatVo();
        FormBo bo = new FormBo();
        bo.setParentId(0L);
        List<FormVo> forms = formService.queryList(bo);
        contractStatService.getRealContractAmountByType(vo, forms, dates, null);
        return R.ok(vo.getOutRealAmountList());
    }

    @ApiOperation("中间部分第1张图，按月份统计")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/mid1")
    public R<ContractBotStatVo> mid1(String startDate, String endDate) {
        List<Long> dates = StatDateUtil.getStartAndEndDate(startDate, endDate);
        List<String> months = StatDateUtil.getMonths(startDate, endDate);

        ContractBotStatVo vo1 = new ContractBotStatVo();
        // 实际付款
        contractStatService.getContractRealOutAmountByMonth(vo1, months, dates);
        // 应付款
        contractStatService.getContractYsAmountByMonth(vo1, months, dates);
        // 合同总额
        contractStatService.getContractAmountByMonth(vo1, months, dates);
        return R.ok(vo1);
    }

    @ApiOperation("中间部分第2张图，统计履约状态")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/mid2")
    public R<List<NameCountInfo>> mid2(String startDate, String endDate) {
        List<Long> dates = StatDateUtil.getStartAndEndDate(startDate, endDate);
        ContractMidStatVo vo = new ContractMidStatVo();
        contractStatService.getContractCountByStatus(vo, dates);
        return R.ok(vo.getOutCountList());
    }

    @ApiOperation("下半部分统计- 合同列表")
    @SaCheckPermission("stat:contract:out")
    @GetMapping("/bot")
    public TableDataInfo<StatContractDraftVo> bot(ContractDraftBo bo, PageQuery pageQuery) {
        bo.setInouttype("2");
        TableDataInfo<StatContractDraftVo> tableDataInfo = contractStatService.pageContractDraft(bo, pageQuery);
        return tableDataInfo;
    }
}
