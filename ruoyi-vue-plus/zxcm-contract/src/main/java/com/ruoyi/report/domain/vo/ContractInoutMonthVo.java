package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ContractInoutMonthVo {

    private String mon;

    private String inouttype;

    private Integer total;

    private BigDecimal amount;
}
