package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同用印记录视图对象 contract_sael_notes
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Data
@ApiModel("合同用印记录视图对象")
@ExcelIgnoreUnannotated
public class ContractSaelNotesVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 合同id
     */
    @ExcelProperty(value = "合同id")
    @ApiModelProperty("合同id")
    private String contractDraftId;

    /**
     * 用印申请id
     */
    @ExcelProperty(value = "用印申请id")
    @ApiModelProperty("用印申请id")
    private String contractSealId;

    /**
     * 印章id
     */
    @ExcelProperty(value = "印章id")
    @ApiModelProperty("印章id")
    private String confSealId;

    /**
     * 用印时间
     */
    @ExcelProperty(value = "用印时间")
    @ApiModelProperty("用印时间")
    private Date sealUseTime;

    /**
     * 印章签署状态 1 待签署 2 确认签署 3 拒绝签署
     */
    @ExcelProperty(value = "印章签署状态 0 待签署 1 确认签署 2 拒绝签署")
    @ApiModelProperty("印章签署状态 0 待签署 1 确认签署 2 拒绝签署")
    private String sealSignStatus;

    /**
     * 印章拒绝签署原因
     */
    @ExcelProperty(value = "印章拒绝签署原因")
    @ApiModelProperty("印章拒绝签署原因")
    private String sealSignRefuseReason;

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
     * 用印申请人名称
     */
    @ExcelProperty(value = "用印申请人名称")
    @ApiModelProperty("用印申请人名称")
    private String applicantName;

    /**
     * 用印申请人id
     */
    @ExcelProperty(value = "用印申请人id")
    @ApiModelProperty("用印申请人id")
    private String sealApplicantId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;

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
     * 申请类型 0 合同用印 1 变更用印
     */
    @ApiModelProperty(value = "申请类型 0 合同用印 1 变更用印", required = true)
    private String applyType;

    /**
     * 用印申请时间
     */
    @ApiModelProperty(value = "用印申请时间")
    private Date createTime;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型")
    private String contractTypeName;

    /**
     * 相对方
     */
    @ApiModelProperty(value = "相对方")
    private String partners;

    /**
     * 相对方名称
     */
    @ApiModelProperty(value = "相对方名称")
    private String partnerNames;

    /**
     * 变更类型（用印类型为变更用印时使用）
     */
    @ApiModelProperty(value = "变更类型（用印类型为变更用印时使用）")
    private String changeType;

    /**
     * 变更单id
     */
    @ApiModelProperty(value = "变更单id")
    private String changeId;

    /**
     * 印章类型名称
     */
    @ApiModelProperty(value = "印章类型名称")
    private String sealTypeName;

    /**
     * 盖章人名称
     */
    @ApiModelProperty(value = "盖章人名称")
    private String sealStampedName;

}
