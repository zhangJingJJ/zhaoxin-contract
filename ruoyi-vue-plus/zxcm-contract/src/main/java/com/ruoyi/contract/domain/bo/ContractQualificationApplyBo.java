package com.ruoyi.contract.domain.bo;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 资质申请记录业务对象 contract_qualification_apply
 *
 * @author ruoyi
 * @date 2024-06-16
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("资质申请记录业务对象")
public class ContractQualificationApplyBo extends BaseEntity {
	
	public static final String BORROW_LIST = "0";
    public static final String HISTORY_LIST = "1";

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    private String contractId;

    /**
     * 资质id
     */
    @ApiModelProperty(value = "资质id", required = true)
    private String qualificationId;

    /**
     * 资质名称
     */
    @ApiModelProperty(value = "资质名称", required = true)
    private String qualificationName;

    /**
     * 资质申请状态
     */
    @ApiModelProperty(value = "资质申请状态", required = true)
    private String qualificationApplyStatus;

    /**
     * 资质申请类型 0 合同 1非合同
     */
    @ApiModelProperty(value = "资质申请类型 0 合同 1非合同", required = true)
    private String qualificationApplyType;

    /**
     * 资质申请人
     */
    @ApiModelProperty(value = "资质申请人", required = true)
    private String qualificationApplyUser;

    /**
     * 资质申请人名称
     */
    @ApiModelProperty(value = "资质申请人名称", required = true)
    private String applyUserName;

    /**
     * 资质拒绝申请原因
     */
    @ApiModelProperty(value = "资质拒绝申请原因")
    private String qualificationRefuseReason;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id")
    private String tenantId;
    
    /**
     * 资质申请天数
     */
    @ApiModelProperty(value = "资质申请天数")
    private String qualificationApplyDays;
    
    /**
     * 申请资质详情
     */
    @ApiModelProperty(value = "申请资质详情", required = true)
    private List<ContractQualificationApplyNotesBo> qualificationsArray;
    /**
     * 预计归还时间
     */
    @ApiModelProperty(value = "预计归还时间")
    private Date backPreTime; 
    
    /**
     * 实际归还时间
     */
    @ApiModelProperty(value = "预计归还时间")
    private Date backTime; 
    
    /**
     * 审批通过时间
     */
    @ApiModelProperty(value = "审批通过时间")
    private Date approvePassTime;
    
    /**
     * 查询的入口标识
     */
    private String tabFlag;


}
