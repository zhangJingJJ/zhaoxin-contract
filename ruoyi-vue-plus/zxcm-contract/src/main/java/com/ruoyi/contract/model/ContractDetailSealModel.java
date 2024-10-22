package com.ruoyi.contract.model;

import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ContractDetailSealModel {

    /**
     * 签署状态
     */
    @ApiModelProperty("签署状态")
    private String sealSignStatus;

    /**
     * 申请时间
     */
    @ApiModelProperty("申请时间")
    private Date createTime;

    /**
     * 用印详情
     */
    @ApiModelProperty("用印详情")
    private List<ContractDetailSealNotesModel> sealDetailList;

}