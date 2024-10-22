package com.ruoyi.report.domain.bo;

import com.ruoyi.conf.domain.bo.TSigningSubjectBo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TSigningSubjectExBo extends TSigningSubjectBo {

    @ApiModelProperty(value = "类型：1 2 3 4")
    private String signType;
}
