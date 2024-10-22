package com.ruoyi.report.domain.vo;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class ContractBotStatVo {
    // 收款合同签约数
    private List<NameCountInfo> inMonthCountList = new ArrayList<>();
    // 付款合同签约数
    private List<NameCountInfo> outMonthCountList = new ArrayList<>();
    // 收款合同金额月度统计
    private List<NameAmountInfo> inPreMonthAmountList = new ArrayList<>();

    private List<NameAmountInfo> outPreMonthAmountList = new ArrayList<>();
    // 收款合同金额月度统计 -实际
    private List<NameAmountInfo> inRealMonthAmountList = new ArrayList<>();
    // 付款合同金额月度统计 - 实际
    private List<NameAmountInfo> outRealMonthAmountList = new ArrayList<>();

    // 收款合同金额月度统计 -总额
    private List<NameAmountInfo> inMonthAmountList = new ArrayList<>();
    // 付款合同金额月度统计 - 总额
    private List<NameAmountInfo> outMonthAmountList = new ArrayList<>();

}
