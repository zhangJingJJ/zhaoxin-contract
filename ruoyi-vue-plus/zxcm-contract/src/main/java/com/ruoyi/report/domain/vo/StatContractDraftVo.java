package com.ruoyi.report.domain.vo;

import java.util.Date;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StatContractDraftVo {

    @ApiModelProperty("主键")
    private String id;

    @ApiModelProperty("合同名称")
    private String contractName;

    private String contractCode;

    @ApiModelProperty(value = "合同类型名称")
    private String contractTypeName;

    private String contractChargeName;

    @ApiModelProperty("创建时间")
    private Date createTime;

    private String subjectNames;
    private String partnerNames;

    private String partnerLinkName;

    @ApiModelProperty("总金额")
    private String amount;

    @ApiModelProperty("应该金额")
    private String preAmount;

    @ApiModelProperty("真实发生金额")
    private String realAmount;

    private String contractStatus;
}
