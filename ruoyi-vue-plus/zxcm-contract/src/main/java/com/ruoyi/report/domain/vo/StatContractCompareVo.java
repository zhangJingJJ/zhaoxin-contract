package com.ruoyi.report.domain.vo;

import java.math.BigDecimal;

import com.ruoyi.util.StatDateUtil;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StatContractCompareVo {

    private String contractTypeName;

    private BigDecimal amount = BigDecimal.ZERO;

    private BigDecimal realAmount = BigDecimal.ZERO;

    private BigDecimal billAmount = BigDecimal.ZERO;

    private Integer total = 0;

    private BigDecimal oldAmount = BigDecimal.ZERO;

    private BigDecimal oldRealAmount = BigDecimal.ZERO;

    private BigDecimal oldBillAmount = BigDecimal.ZERO;

    private Integer oldTotal = 0;

    @ApiModelProperty(value = "增长金额")
    private BigDecimal addAmount;

    @ApiModelProperty(value = "增长率")
    private BigDecimal addRate;

    public BigDecimal getAddAmount() {
        return amount.subtract(oldAmount);
    }

    public BigDecimal getAddRate() {
        if (oldAmount.doubleValue() == 0) {
            return BigDecimal.ZERO;
        }
        return StatDateUtil.getDiv(amount, oldAmount);
    }
}
