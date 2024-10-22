package com.ruoyi.report.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.report.domain.vo.ContractBotStatVo;
import com.ruoyi.report.domain.vo.ContractMidStatVo;
import com.ruoyi.report.domain.vo.ContractTopStatVo;
import com.ruoyi.report.service.IContractStatService;
import com.ruoyi.util.StatDateUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

@Validated
@Api(value = "合同相关报表", tags = {"合同相关报表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/stat/contract")
public class StatContractController extends BaseController {

    @Autowired
    private IContractStatService contractStatService;

    @Autowired
    private IFormService formService;

    @ApiOperation("合同界面上半部分统计")
    @SaCheckPermission("stat:contract")
    @GetMapping("/top")
    public R<ContractTopStatVo> top() {
        List<Long> dates = this.getNowRange();
        ContractTopStatVo vo = new ContractTopStatVo();
        contractStatService.getContractInoutStat(vo, dates, false);
        contractStatService.getContractInoutStat(vo, dates, true);
        contractStatService.getPreContractInoutCash(vo, dates);
        contractStatService.getRealContractInoutCash(vo, dates);

        List<Long> tbDates = this.getTbRange();
        ContractTopStatVo tbVo = new ContractTopStatVo();
        contractStatService.getContractInoutStat(tbVo, tbDates, false);
        contractStatService.getContractInoutStat(tbVo, tbDates, true);
        contractStatService.getPreContractInoutCash(tbVo, tbDates);
        contractStatService.getRealContractInoutCash(tbVo, tbDates);

        List<Long> hbDates = this.getHbRange();
        ContractTopStatVo hbVo = new ContractTopStatVo();
        contractStatService.getContractInoutStat(hbVo, hbDates, false);
        contractStatService.getContractInoutStat(hbVo, hbDates, true);
        contractStatService.getPreContractInoutCash(hbVo, hbDates);
        contractStatService.getRealContractInoutCash(hbVo, hbDates);
        // 环比//同比
        vo.setTBInCountRate(getDiv(vo.getInCount(), tbVo.getInCount()));
        vo.setTBOutCountRate(getDiv(vo.getOutCount(), tbVo.getOutCount()));
        vo.setTBInAmountRate(StatDateUtil.getDiv(vo.getPreInAmount(), tbVo.getPreInAmount()));
        vo.setTBOutAmountRate(StatDateUtil.getDiv(vo.getRealOutAmount(), tbVo.getRealOutAmount()));

        vo.setHBInCountRate(getDiv(vo.getInCount(), hbVo.getInCount()));
        vo.setHBOutCountRate(getDiv(vo.getOutCount(), hbVo.getOutCount()));
        vo.setHBInAmountRate(StatDateUtil.getDiv(vo.getPreInAmount(), hbVo.getPreInAmount()));
        vo.setHBOutAmountRate(StatDateUtil.getDiv(vo.getRealOutAmount(), hbVo.getRealOutAmount()));

        return R.ok(vo);
    }

    @ApiOperation("合同界面中间部分统计")
    @SaCheckPermission("stat:contract")
    @GetMapping("/mid")
    public R<ContractMidStatVo> mid() {

        FormBo bo = new FormBo();
        bo.setParentId(0L);
        List<FormVo> forms = formService.queryList(bo);
        // 计算合同分类数量
        List<Long> dates = this.getNowRange();
        ContractMidStatVo vo = new ContractMidStatVo();
        contractStatService.getContractCountByType(vo, forms, dates, null);
        contractStatService.getContractAmountByType(vo, forms, dates, null);

        return R.ok(vo);
    }

    @ApiOperation("合同界面下面部分统计")
    @SaCheckPermission("stat:contract")
    @GetMapping("/bot")
    public R<ContractBotStatVo> bot() {

        List<Long> dates = this.getMonthRange();
        List<String> months = getMonths(dates);
        ContractBotStatVo vo = new ContractBotStatVo();
        contractStatService.getContractCountByMonth(vo, months, dates);
        contractStatService.getContractYsAmountByMonth(vo, months, dates);
        contractStatService.getContractRealInAmountByMonth(vo, months, dates);
        contractStatService.getContractRealOutAmountByMonth(vo, months, dates);

        return R.ok(vo);
    }

    private List<Long> getNowRange() {
        Date now = new Date();
        Date beforeDay = DateUtil.offsetMonth(now, -2);
        Date startDate = DateUtil.beginOfMonth(beforeDay);
        return Arrays.asList(startDate.getTime(), now.getTime());
    }

    private List<Long> getMonthRange() {
        Date now = new Date();
        Date beforeDay = DateUtil.offsetMonth(now, -11);
        Date startDate = DateUtil.beginOfMonth(beforeDay);
        return Arrays.asList(startDate.getTime(), now.getTime());
    }

    private List<String> getMonths(List<Long> days) {
        List<String> months = new ArrayList<>();
        Date start = new Date(days.get(0));
        Date end = new Date(days.get(1));
        Date date = start;
        while (date.before(end)) {
            String month = DateUtil.format(date, "yyyyMM");
            months.add(month);
            date = DateUtil.offsetMonth(date, 1);
        }
        return months;
    }

    private List<Long> getTbRange() {
        Date now = new Date();
        Date beforeDay = DateUtil.offsetMonth(now, -5);
        Date startDate = DateUtil.beginOfMonth(beforeDay);
        Date endDate = DateUtil.offsetMonth(now, -3);
        return Arrays.asList(startDate.getTime(), endDate.getTime());
    }

    private List<Long> getHbRange() {
        Date now = new Date();
        Date beforeDay = DateUtil.offsetMonth(now, -14);
        Date startDate = DateUtil.beginOfMonth(beforeDay);
        Date endDate = DateUtil.offsetMonth(now, -12);

        return Arrays.asList(startDate.getTime(), endDate.getTime());
    }

    private BigDecimal getDiv(Integer count, Integer lastCount) {
        Integer betCount = count - lastCount;
        if (lastCount == 0 || betCount == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal a = BigDecimal.valueOf(lastCount);
        BigDecimal b = BigDecimal.valueOf(betCount);
        BigDecimal c = b.multiply(BigDecimal.valueOf(100)).divide(a, RoundingMode.HALF_UP);
        c.setScale(1);
        return c;
    }

}
