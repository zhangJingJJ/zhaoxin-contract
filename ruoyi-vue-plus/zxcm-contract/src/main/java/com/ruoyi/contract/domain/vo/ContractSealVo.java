package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用印管理视图对象 contract_seal
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Data
@ApiModel("用印管理视图对象")
@ExcelIgnoreUnannotated
public class ContractSealVo {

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
     * 申请盖章时间
     */
    @ExcelProperty(value = "申请盖章时间")
    @ApiModelProperty("申请盖章时间")
    private Date applySealTime;

    /**
     * 申请类型 0 合同用印 1 变更用印
     */
    @ExcelProperty(value = "申请类型 0 合同用印 1 变更用印")
    @ApiModelProperty("申请类型 0 合同用印 1 变更用印")
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ExcelProperty(value = "生效状态 0 生效 1失效")
    @ApiModelProperty("生效状态 0 生效 1失效")
    private String takeEffectStatus;

    /**
     * 用印申请人
     */
    @ExcelProperty(value = "用印申请人")
    @ApiModelProperty("用印申请人")
    private String sealApplicant;

    /**
     * 用印申请人名称
     */
    @ApiModelProperty("用印申请人名称")
    private String sealApplicantName;

    /**
     * 盖章人
     */
    @ExcelProperty(value = "盖章人")
    @ApiModelProperty("盖章人")
    private String sealStampedIds;

    /**
     * 印章批签署状态 0 签署中 1 已签署 2 已拒绝
     */
    @ExcelProperty(value = "印章批签署状态 0 签署中 1 已签署 2 已拒绝")
    @ApiModelProperty("印章批签署状态 0 签署中 1 已签署 2 已拒绝")
    private String sealSignStatus;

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
    @ApiModelProperty("合同名称")
    private String contractName;

    /**
     * 合同编号
     */
    @ApiModelProperty("合同编号")
    private String contractCode;

    /**
     * 审批通过时间
     */
    @ApiModelProperty("审批通过时间")
    private Date contractApprovePassTime;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 审批单id
     */
    @ApiModelProperty("审批单id")
    private String auditId;

    /**
     * 变更类型
     */
    @ApiModelProperty("变更类型")
    private String changeType;

    /**
     * 变更编码
     */
    @ApiModelProperty("变更编码")
    private String changeCode;

    /**
     * 相对方名
     */
    @ApiModelProperty("相对方名")
    private String partnerNames;

}
