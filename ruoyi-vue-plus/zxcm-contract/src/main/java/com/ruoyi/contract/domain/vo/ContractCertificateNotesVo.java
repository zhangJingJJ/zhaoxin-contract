package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 资质申请记录视图对象 contract_certificate_notes
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@Data
@ApiModel("资质申请记录视图对象")
@ExcelIgnoreUnannotated
public class ContractCertificateNotesVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String ID;

    /**
     * 合同id
     */
    @ExcelProperty(value = "合同id")
    @ApiModelProperty("合同id")
    private String contractDraftId;

    /**
     * 资质申请id
     */
    @ExcelProperty(value = "资质申请id")
    @ApiModelProperty("资质申请id")
    private String contractCertificateId;

    /**
     * 资质类型
     */
    @ExcelProperty(value = "资质类型")
    @ApiModelProperty("资质类型")
    private String certificateType;

    /**
     * 资质使用时间
     */
    @ExcelProperty(value = "资质使用时间")
    @ApiModelProperty("资质使用时间")
    private Date certificateUseTime;

    /**
     * 资质签署状态 0 待签署 1 确认签署 2 拒绝签署
     */
    @ExcelProperty(value = "资质签署状态 0 待签署 1 确认签署 2 拒绝签署")
    @ApiModelProperty("资质签署状态 0 待签署 1 确认签署 2 拒绝签署")
    private String certificateSignStatus;

    /**
     * 资质拒绝签署原因
     */
    @ExcelProperty(value = "资质拒绝签署原因")
    @ApiModelProperty("资质拒绝签署原因")
    private String certificateSignRefuseReason;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "签约主体名称")
    @ApiModelProperty("签约主体名称")
    private String signingSubjectName;

    /**
     * 签约主体id
     */
    @ExcelProperty(value = "签约主体id")
    @ApiModelProperty("签约主体id")
    private String signingSubjectId;

    /**
     * 资质申请人名称
     */
    @ExcelProperty(value = "资质申请人名称")
    @ApiModelProperty("资质申请人名称")
    private String certificateApplicantName;

    /**
     * 资质申请人id
     */
    @ExcelProperty(value = "资质申请人id")
    @ApiModelProperty("资质申请人id")
    private String certificateApplicantId;

    /**
     * 创建人
     */
    @ExcelProperty(value = "创建人")
    @ApiModelProperty("创建人")
    private String createBy;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    @ApiModelProperty("更新者")
    private String updateBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    @ApiModelProperty("更新时间")
    private Date updateTime;

    /**
     * 盖章人id
     */
    @ExcelProperty(value = "盖章人id")
    @ApiModelProperty("盖章人id")
    private String sealStampedId;

    /**
     * 资质申请类型 0 合同用印 1 变更用印
     */
    @ExcelProperty(value = "资质申请类型 0 合同用印 1 变更用印")
    @ApiModelProperty("资质申请类型 0 合同用印 1 变更用印")
    private String applyType;

    /**
     * 合同名称
     */
    @ApiModelProperty(value = "合同名称")
    private String contractName;

    /**
     * 合同编号
     */
    @ApiModelProperty(value = "合同编号")
    private String contractCode;

    /**
     * 合同类型
     */
    private String contractTypeName;

    /**
     * 相对方
     */
    private String partners;

    /**
     * 相对方名称
     */
    private String partnerNames;

    /**
     * 变更类型（用印类型为变更用印时使用）
     */
    private String changeType;

    /**
     * 变更单id
     */
    private String changeId;

    /**
     * 用印申请人名称
     */
    private String applicantName;

}
