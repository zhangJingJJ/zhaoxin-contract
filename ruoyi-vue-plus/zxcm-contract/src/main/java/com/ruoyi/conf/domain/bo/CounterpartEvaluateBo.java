package com.ruoyi.conf.domain.bo;

import java.util.List;

import com.ruoyi.conf.domain.CounterpartEvaluate;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("相对方供应商评价")
public class CounterpartEvaluateBo extends CounterpartEvaluate {

    /**
     * 0 3分下， 1 3-4分， 2 4-5分
     */
    private String totalRange;

    /**
     * 创建时间范围
     */
    @ApiModelProperty(value = "创建时间范围", required = true)
    private List<Long> createTimeRange;

    /**
     * 开始时间
     */
    private String startTime;
    
    /**
     * 结束时间
     */
    private String endTime;
    
    /**
     * 合同编号
     */
    private String contractCode;
    
    /**
     * 合同名
     */
    private String contractName;
}
