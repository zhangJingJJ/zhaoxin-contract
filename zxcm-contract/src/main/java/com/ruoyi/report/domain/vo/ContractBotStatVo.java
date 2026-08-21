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
