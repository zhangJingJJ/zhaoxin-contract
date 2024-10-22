package com.ruoyi.conf.domain.vo;

import com.ruoyi.conf.domain.CounterpartEvaluate;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("合同印章视图对象")
public class CounterpartEvaluateVo extends CounterpartEvaluate {
    /**
     * 合同名
     */
    private String contractName;
    /**
     * 合同编号
     */
    private String contractCode;
    /**
     * 合同负责人id
     */
    private String contractChargeId;
    /**
     * 合同负责人名
     */
    private String contractChargeName;
}
