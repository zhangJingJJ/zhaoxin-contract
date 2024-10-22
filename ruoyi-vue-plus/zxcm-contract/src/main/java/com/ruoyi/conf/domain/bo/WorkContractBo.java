package com.ruoyi.conf.domain.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("合同查询")
public class WorkContractBo {

    public WorkContractBo() {

    }

    public WorkContractBo(Long userId) {
        this.userId = userId;
    }

    @ApiModelProperty(value = "移交人", required = true)
    private Long userId;

    @ApiModelProperty(value = "合同名称或者编号", required = true)
    private String contractName;
}
