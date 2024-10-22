package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同复核视图对象 contract_review
 *
 * @author xiaolei
 * @date 2022-10-05
 */
@Data
@ApiModel("合同复核视图对象")
@ExcelIgnoreUnannotated
public class ContractReviewVo {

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
     * 申请复核时间
     */
    @ExcelProperty(value = "申请复核时间")
    @ApiModelProperty("申请复核时间")
    private Date applyReviewTime;

    /**
     * 申请类型
     */
    @ExcelProperty(value = "申请类型")
    @ApiModelProperty("申请类型")
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ExcelProperty(value = "生效状态 0 生效 1失效")
    @ApiModelProperty("生效状态 0 生效 1失效")
    private String takeEffectStatus;

    /**
     * 复核申请人
     */
    @ExcelProperty(value = "复核申请人")
    @ApiModelProperty("复核申请人")
    private String reviewApplicant;

    /**
     * 复核签署状态 4 复核中 5 复核失败 6 复核通过
     */
    @ExcelProperty(value = "复核签署状态 4 复核中 5 复核失败 6 复核通过")
    @ApiModelProperty("复核签署状态 4 复核中 5 复核失败 6 复核通过")
    private String reviewSignStatus;

    /**
     * 上传双章时间
     */
    @ExcelProperty(value = "上传双章时间")
    @ApiModelProperty("上传双章时间")
    private Date uploadSealTime;

    /**
     * 复核人id
     */
    @ExcelProperty(value = "复核人id")
    @ApiModelProperty("复核人id")
    private String reviewerId;

    /**
     * 复核时间
     */
    @ExcelProperty(value = "复核时间")
    @ApiModelProperty("复核时间")
    private Date reviewTime;

    /**
     * 合同生效时间
     */
    @ExcelProperty(value = "合同生效时间")
    @ApiModelProperty("合同生效时间")
    private Date contractEffectiveTime;

    /**
     * 合同结束时间
     */
    @ExcelProperty(value = "合同结束时间")
    @ApiModelProperty("合同结束时间")
    private Date contractEndTime;

    /**
     * 合同负责人id
     */
    @ExcelProperty(value = "合同负责人id")
    @ApiModelProperty("合同负责人id")
    private String contractChargeId;

    /**
     * 双章合同文件组id
     */
    @ExcelProperty(value = "双章合同文件组id")
    @ApiModelProperty("双章合同文件组id")
    private String fileGroupsId;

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
     * 复核申请人名称
     */
    @ApiModelProperty("复核申请人名称")
    private String reviewApplicantName;

    /**
     * 合同类型
     */
    @ApiModelProperty("合同类型")
    private String contractTypeName;

    /**
     * 相对方
     */
    @ApiModelProperty("相对方")
    private String partners;

    /**
     * 相对方名称
     */
    @ApiModelProperty("相对方名称")
    private String partnerNames;

    /**
     * 变更类型（用印类型为变更用印时使用）
     */
    @ApiModelProperty("变更类型（用印类型为变更用印时使用）")
    private String changeType;

    /**
     * 变更单id
     */
    @ApiModelProperty("变更单id")
    private String changeId;

    /**
     * 合同负责人名称
     */
    @ApiModelProperty("合同负责人名称")
    private String contractChargeName;

    /**
     * 所属项目
     */
    @ApiModelProperty("所属项目")
    private String projectName;

    /**
     * 所属项目
     */
    @ApiModelProperty("所属项目")
    private String auditId;

    /**
     * 复核的文件
     */
    @ApiModelProperty("复核的文件")
    private String fileJson;

    /**
     * 变更code
     */
    @ApiModelProperty("变更code")
    private String changeCode;
    
    /**
     * 合同截止时间类型，是否有固定截止时间
     */
    private String endTimeType;
}
