package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同资质申请视图对象 contract_certificate
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@Data
@ApiModel("合同资质申请视图对象")
@ExcelIgnoreUnannotated
public class ContractCertificateVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 合同表id
     */
    @ExcelProperty(value = "合同表id")
    @ApiModelProperty("合同表id")
    private String contractDraftId;

    /**
     * 申请资质时间
     */
    @ExcelProperty(value = "申请资质时间")
    @ApiModelProperty("申请资质时间")
    private Date applyCertificateTime;

    /**
     * 申请类型 0 合同资质 1 变更资质
     */
    @ExcelProperty(value = "申请类型 0 合同资质 1 变更资质")
    @ApiModelProperty("申请类型 0 合同资质 1 变更资质")
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ExcelProperty(value = "生效状态 0 生效 1失效")
    @ApiModelProperty("生效状态 0 生效 1失效")
    private String takeEffectStatus;

    /**
     * 资质申请人
     */
    @ExcelProperty(value = "资质申请人")
    @ApiModelProperty("资质申请人")
    private String certificateApplicant;

    /**
     * 资质签署状态 0 签署中 1 已签署 2 已拒绝
     */
    @ExcelProperty(value = "资质签署状态 0 签署中 1 已签署 2 已拒绝")
    @ApiModelProperty("资质签署状态 0 签署中 1 已签署 2 已拒绝")
    private String certificateSignStatus;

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
     * 0 未删除 2 已删除
     */
    @ExcelProperty(value = "0 未删除 2 已删除")
    @ApiModelProperty("0 未删除 2 已删除")
    private String delFlag;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;

    /**
     * 审批单id
     */
    @ExcelProperty(value = "审批单id")
    @ApiModelProperty("审批单id")
    private String auditId;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同编号
     */
    private String contractCode;

    /**
     * 审批通过时间
     */
    private Date contractApprovePassTime;

    private String changeType;

    private String changeCode;

    /**
     * 资质申请人名称
     */
    private String certificateApplicantName;

    private String partnerNames;
}
