package com.ruoyi.contract.model;

import java.util.Date;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ContractUseSealNotesModel {

    /**
     * 签约主体id
     */
    @ApiModelProperty(value = "签约主体id")
    private String signingSubjectId;
    /**
     * 签约主体名称
     */
    @ApiModelProperty(value = "签约主体名称")
    private String signingSubjectName;
    /**
     * 印章形态
     */
    @ApiModelProperty(value = "印章形态")
    private String sealForm;
    /**
     * 印章类型
     */
    @ApiModelProperty(value = "印章类型")
    private String sealType;

    /**
     * 印章名称
     */
    @ApiModelProperty(value = "印章名称")
    private String sealName;

    /**
     * 盖章人id
     */
    @ApiModelProperty(value = "盖章人id")
    private String stampedById;

    /**
     * 盖章人名称
     */
    @ApiModelProperty(value = "盖章人名称")
    private String stampedByName;

    /**
     * 保管部门id
     */
    @ApiModelProperty(value = "保管部门id")
    private String custodyDepartmentId;

    /**
     * 保管部门名称
     */
    @ApiModelProperty(value = "保管部门名称")
    private String custodyDepartmentName;

    /**
     * 印章状态
     */
    @ApiModelProperty(value = "印章状态")
    private String sealStatus;
    /**
     * 印章签署状态 1 待签署 2 确认签署 3 拒绝签署
     */
    @ApiModelProperty(value = "印章签署状态 1 待签署 2 确认签署 3 拒绝签署")
    private String sealSignStatus;
    /**
     * 用印时间
     */
    @ApiModelProperty(value = "用印时间")
    private Date sealUseTime;

    /**
     * 用印申请id
     */
    @ApiModelProperty(value = "用印申请id")
    private String sealStampedId;

    /**
     * 盖章人名称
     */
    @ApiModelProperty(value = "盖章人名称")
    private String sealStampedName;
}