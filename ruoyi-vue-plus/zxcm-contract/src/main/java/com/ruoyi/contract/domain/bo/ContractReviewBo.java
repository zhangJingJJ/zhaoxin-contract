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
 * 合同复核业务对象 contract_review
 *
 * @author xiaolei
 * @date 2022-10-05
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同复核业务对象")
public class ContractReviewBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotBlank(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractDraftId;

    /**
     * 申请复核时间
     */
    @ApiModelProperty(value = "申请复核时间", required = true)
    @NotNull(message = "申请复核时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date applyReviewTime;

    /**
     * 申请类型
     */
    @ApiModelProperty(value = "申请类型", required = true)
    @NotBlank(message = "申请类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ApiModelProperty(value = "生效状态 0 生效 1失效", required = true)
    @NotBlank(message = "生效状态 0 生效 1失效不能为空", groups = {AddGroup.class, EditGroup.class})
    private String takeEffectStatus;

    /**
     * 复核申请人
     */
    @ApiModelProperty(value = "复核申请人", required = true)
    @NotBlank(message = "复核申请人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String reviewApplicant;

    /**
     * 复核签署状态 4 复核中 5 复核失败 6 复核通过
     */
    @ApiModelProperty(value = "复核签署状态 4 复核中 5 复核失败 6 复核通过", required = true)
    @NotBlank(message = "复核签署状态 4 复核中 5 复核失败 6 复核通过不能为空", groups = {AddGroup.class, EditGroup.class})
    private String reviewSignStatus;

    /**
     * 上传双章时间
     */
    @ApiModelProperty(value = "上传双章时间", required = true)
    @NotNull(message = "上传双章时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date uploadSealTime;

    /**
     * 复核人id
     */
    @ApiModelProperty(value = "复核人id", required = true)
    @NotBlank(message = "复核人id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String reviewerId;

    /**
     * 复核时间
     */
    @ApiModelProperty(value = "复核时间", required = true)
    @NotNull(message = "复核时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date reviewTime;

    /**
     * 合同生效时间
     */
    @ApiModelProperty(value = "合同生效时间", required = true)
    @NotNull(message = "合同生效时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date contractEffectiveTime;

    /**
     * 合同结束时间
     */
    @ApiModelProperty(value = "合同结束时间", required = true)
    @NotNull(message = "合同结束时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date contractEndTime;

    /**
     * 合同负责人id
     */
    @ApiModelProperty(value = "合同负责人id", required = true)
    @NotBlank(message = "合同负责人id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractChargeId;

    /**
     * 双章合同文件组id
     */
    @ApiModelProperty(value = "双章合同文件组id", required = true)
    @NotBlank(message = "双章合同文件组id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fileGroupsId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    @NotBlank(message = "租户id不能为空", groups = {AddGroup.class, EditGroup.class})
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
     * 审批单id
     */
    @ApiModelProperty(value = "审批单id")
    private String auditId;

    /**
     * 上传双章时间范围
     */
    @ApiModelProperty(value = "上传双章时间范围")
    private List<Long> uploadSealTimeRange;

    /**
     * 变更编码
     */
    @ApiModelProperty(value = "变更编码")
    private String changeCode;
    /**
     * 查询key
     */
    @ApiModelProperty(value = "查询key")
    private String searchKey;
}
