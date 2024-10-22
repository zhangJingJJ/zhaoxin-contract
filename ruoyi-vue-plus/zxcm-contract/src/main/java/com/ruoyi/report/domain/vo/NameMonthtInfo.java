package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class NameMonthtInfo {

    private String name;
    private String month;

    private BigDecimal total;
}
