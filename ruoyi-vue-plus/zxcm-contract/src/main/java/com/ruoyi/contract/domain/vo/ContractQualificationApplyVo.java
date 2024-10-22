package com.ruoyi.contract.domain.vo;

import java.util.Date;
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;



/**
 * 资质申请记录视图对象 contract_qualification_apply
 *
 * @author ruoyi
 * @date 2024-06-16
 */
@Data
@ApiModel("资质申请记录视图对象")
@ExcelIgnoreUnannotated
public class ContractQualificationApplyVo {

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
    private String contractId;

    /**
     * 资质id
     */
    @ExcelProperty(value = "资质id")
    @ApiModelProperty("资质id")
    private String qualificationId;

    /**
     * 资质名称
     */
    @ExcelProperty(value = "资质名称")
    @ApiModelProperty("资质名称")
    private String qualificationName;

    /**
     * 资质申请状态
     */
    @ExcelProperty(value = "资质申请状态")
    @ApiModelProperty("资质申请状态")
    private String qualificationApplyStatus;

    /**
     * 资质申请类型 0 合同 1非合同
     */
    @ExcelProperty(value = "资质申请类型 0 合同 1非合同")
    @ApiModelProperty("资质申请类型 0 合同 1非合同")
    private String qualificationApplyType;

    /**
     * 资质申请人
     */
    @ExcelProperty(value = "资质申请人")
    @ApiModelProperty("资质申请人")
    private String qualificationApplyUser;

    /**
     * 资质申请人名称
     */
    @ExcelProperty(value = "资质申请人名称")
    @ApiModelProperty("资质申请人名称")
    private String applyUserName;

    /**
     * 资质拒绝申请原因
     */
    @ExcelProperty(value = "资质拒绝申请原因")
    @ApiModelProperty("资质拒绝申请原因")
    private String qualificationRefuseReason;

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
     * 资质申请天数
     */
    @ApiModelProperty(value = "资质申请天数")
    private String qualificationApplyDays;
    
    /**
     * 申请资质详情
     */
    @ApiModelProperty(value = "申请资质详情", required = true)
    private List<ContractQualificationApplyNotesVo> qualificationsArray;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 资质文件
     */
    private List<ContractQualificationAttachmentVo> qualificationFilesArray;
    /**
     * 预计归还时间
     */
    private Date backPreTime; 
    
    /**
     * 实际归还时间
     */
    private Date backTime; 
    
    /**
     * 审批通过时间
     */
    private Date approvePassTime;
    
    /**
     * 申请人部门信息
     */
    private String applyUserDepts;
}
