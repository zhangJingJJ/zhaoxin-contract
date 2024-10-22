package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ContractInoutMonthAmountVo {

    private String mon;

    private String inouttype;

    private BigDecimal total;
}
