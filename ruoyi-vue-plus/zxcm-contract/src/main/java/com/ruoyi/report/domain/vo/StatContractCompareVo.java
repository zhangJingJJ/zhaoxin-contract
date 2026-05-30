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
