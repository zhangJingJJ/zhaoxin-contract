package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同资质申请业务对象 contract_certificate
 *
 * @author xiaolei
 * @date 2023-07-26
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同资质申请业务对象")
public class ContractCertificateBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 合同表id
     */
    @ApiModelProperty(value = "合同表id", required = true)
    @NotBlank(message = "合同表id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractDraftId;

    /**
     * 申请资质时间
     */
    @ApiModelProperty(value = "申请资质时间", required = true)
    @NotNull(message = "申请资质时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date applyCertificateTime;

    /**
     * 申请类型 0 合同资质 1 变更资质
     */
    @ApiModelProperty(value = "申请类型 0 合同资质 1 变更资质", required = true)
    @NotBlank(message = "申请类型 0 合同资质 1 变更资质不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ApiModelProperty(value = "生效状态 0 生效 1失效", required = true)
    @NotBlank(message = "生效状态 0 生效 1失效不能为空", groups = {AddGroup.class, EditGroup.class})
    private String takeEffectStatus;

    /**
     * 资质申请人
     */
    @ApiModelProperty(value = "资质申请人", required = true)
    @NotBlank(message = "资质申请人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateApplicant;

    /**
     * 资质签署状态 0 签署中 1 已签署 2 已拒绝
     */
    @ApiModelProperty(value = "资质签署状态 0 签署中 1 已签署 2 已拒绝", required = true)
    @NotBlank(message = "资质签署状态 0 签署中 1 已签署 2 已拒绝不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateSignStatus;

    /**
     * 0 未删除 2 已删除
     */
    @ApiModelProperty(value = "0 未删除 2 已删除", required = true)
    @NotBlank(message = "0 未删除 2 已删除不能为空", groups = {AddGroup.class, EditGroup.class})
    private String delFlag;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    @NotBlank(message = "租户id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String tenantId;

    /**
     * 审批单id
     */
    @ApiModelProperty(value = "审批单id", required = true)
    @NotBlank(message = "审批单id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String auditId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remarks;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 审批通过时间
     */
    private String[] contractApprovePassTime;

    private String changeCode;

    private String sealSignRefuseReason;
    /**
     * 资质申请人名称
     */
    private String certificateApplicantName;

}
