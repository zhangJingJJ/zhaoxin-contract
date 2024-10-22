package com.ruoyi.contract.domain.bo;

import java.util.Date;
import java.util.List;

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
 * 资质申请记录业务对象 contract_certificate_notes
 *
 * @author xiaolei
 * @date 2023-07-26
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("资质申请记录业务对象")
public class ContractCertificateNotesBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String ID;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotBlank(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractDraftId;

    /**
     * 资质申请id
     */
    @ApiModelProperty(value = "资质申请id", required = true)
    @NotBlank(message = "资质申请id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractCertificateId;

    /**
     * 资质类型
     */
    @ApiModelProperty(value = "资质类型", required = true)
    @NotBlank(message = "资质类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateType;

    /**
     * 资质使用时间
     */
    @ApiModelProperty(value = "资质使用时间", required = true)
    @NotNull(message = "资质使用时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date certificateUseTime;

    /**
     * 资质签署状态 0 待签署 1 确认签署 2 拒绝签署
     */
    @ApiModelProperty(value = "资质签署状态 0 待签署 1 确认签署 2 拒绝签署", required = true)
    @NotBlank(message = "资质签署状态 0 待签署 1 确认签署 2 拒绝签署不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateSignStatus;

    /**
     * 资质拒绝签署原因
     */
    @ApiModelProperty(value = "资质拒绝签署原因", required = true)
    @NotBlank(message = "资质拒绝签署原因不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateSignRefuseReason;

    /**
     * 签约主体名称
     */
    @ApiModelProperty(value = "签约主体名称", required = true)
    @NotBlank(message = "签约主体名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signingSubjectName;

    /**
     * 签约主体id
     */
    @ApiModelProperty(value = "签约主体id", required = true)
    @NotBlank(message = "签约主体id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signingSubjectId;

    /**
     * 资质申请人名称
     */
    @ApiModelProperty(value = "资质申请人名称", required = true)
    @NotBlank(message = "资质申请人名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateApplicantName;

    /**
     * 资质申请人id
     */
    @ApiModelProperty(value = "资质申请人id", required = true)
    @NotBlank(message = "资质申请人id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String certificateApplicantId;

    /**
     * 盖章人id
     */
    @ApiModelProperty(value = "盖章人id", required = true)
    @NotBlank(message = "盖章人id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealStampedId;

    /**
     * 资质申请类型 0 合同用印 1 变更用印
     */
    @ApiModelProperty(value = "资质申请类型 0 合同用印 1 变更用印", required = true)
    @NotBlank(message = "资质申请类型 0 合同用印 1 变更用印不能为空", groups = {AddGroup.class, EditGroup.class})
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
     * 申请时间范围
     */
    private List<Long> createTimeRange;

}
