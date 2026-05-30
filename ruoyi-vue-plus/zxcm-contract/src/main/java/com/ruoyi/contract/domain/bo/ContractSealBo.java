/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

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
 * 用印管理业务对象 contract_seal
 *
 * @author zhaoxinms
 * @date 2022-09-07
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("用印管理业务对象")
public class ContractSealBo extends BaseEntity {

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
     * 申请盖章时间
     */
    @ApiModelProperty(value = "申请盖章时间", required = true)
    @NotNull(message = "申请盖章时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date applySealTime;

    /**
     * 申请类型 0 合同用印 1 变更用印
     */
    @ApiModelProperty(value = "申请类型 0 合同用印 1 变更用印", required = true)
    @NotBlank(message = "申请类型 0 合同用印 1 变更用印不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyType;

    /**
     * 生效状态 0 生效 1失效
     */
    @ApiModelProperty(value = "生效状态 0 生效 1失效", required = true)
    @NotBlank(message = "生效状态 0 生效 1失效不能为空", groups = {AddGroup.class, EditGroup.class})
    private String takeEffectStatus;

    /**
     * 用印申请人
     */
    @ApiModelProperty(value = "用印申请人", required = true)
    @NotBlank(message = "用印申请人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealApplicant;

    /**
     * 用印申请人名称
     */
    @ApiModelProperty(value = "用印申请人名称")
    private String sealApplicantName;

    /**
     * 盖章人
     */
    @ApiModelProperty(value = "盖章人", required = true)
    @NotBlank(message = "盖章人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealStampedIds;

    /**
     * 印章批签署状态 0 签署中 1 已签署 2 已拒绝
     */
    @ApiModelProperty(value = "印章批签署状态 0 签署中 1 已签署 2 已拒绝", required = true)
    @NotBlank(message = "印章批签署状态 0 签署中 1 已签署 2 已拒绝不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealSignStatus;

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
     * 审批单id,结合applyType = 0 存储合同审批单id applyType = 1 存储变更合同审批单id
     */
    @ApiModelProperty(value = "审批单id,结合applyType = 0 存储合同审批单id applyType = 1 存储变更合同审批单id")
    private String auditId;

    /**
     * 审批通过时间
     */
    @ApiModelProperty(value = "审批通过时间")
    private String[] contractApprovePassTime;

    @ApiModelProperty(value = "变更code")
    private String changeCode;

    @ApiModelProperty(value = "拒绝原因")
    private String sealSignRefuseReason;

    @ApiModelProperty(value = "查询关键字")
    private String searchKey;
}
