package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ContractParnterStatVo {

    private String partnerNames;

    private String type;

    private BigDecimal total;

    private BigDecimal realTotal;
}
