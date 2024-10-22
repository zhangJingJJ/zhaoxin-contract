package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ContractTopStatVo {
    // 收入合同数量
    private Integer inCount = 0;
    // 支出合同数量
    private Integer outCount = 0;
    // 履约收入合同数量
    private Integer taskInCount = 0;
    // 履约支出合同数量
    private Integer taskOutCount = 0;
    // 同比收入增长率
    private BigDecimal tBInCountRate = BigDecimal.ZERO;
    // 环比收入增长率
    private BigDecimal hBInCountRate = BigDecimal.ZERO;
    // 同比支出增长率
    private BigDecimal tBOutCountRate = BigDecimal.ZERO;
    // 环比支出增长率
    private BigDecimal hBOutCountRate = BigDecimal.ZERO;
    // 应该收入
    private BigDecimal preInAmount = BigDecimal.ZERO;
    // 实际收入
    private BigDecimal realInAmount = BigDecimal.ZERO;
    // 应该支出
    private BigDecimal preOutAmount = BigDecimal.ZERO;
    // 实际支出
    private BigDecimal realOutAmount = BigDecimal.ZERO;

    // 同比收入增长率
    private BigDecimal tBInAmountRate = BigDecimal.ZERO;
    // 环比收入增长率
    private BigDecimal hBInAmountRate = BigDecimal.ZERO;
    // 同比支出增长率
    private BigDecimal tBOutAmountRate = BigDecimal.ZERO;
    // 环比支出增长率
    private BigDecimal hBOutAmountRate = BigDecimal.ZERO;
}
