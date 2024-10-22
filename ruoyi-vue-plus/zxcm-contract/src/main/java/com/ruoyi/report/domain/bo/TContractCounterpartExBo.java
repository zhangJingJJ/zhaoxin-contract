package com.ruoyi.report.domain.bo;

import com.ruoyi.conf.domain.bo.TContractCounterpartBo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TContractCounterpartExBo extends TContractCounterpartBo {

    @ApiModelProperty(value = "类型：1 2 3 4")
    private String signType;
}
