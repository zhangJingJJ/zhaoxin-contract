package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ContractYsAmoutTypeVo {

    private String contractType;

    private BigDecimal paymentTotal;

    private BigDecimal incomeTotal;

    private String inOutCash;
}
