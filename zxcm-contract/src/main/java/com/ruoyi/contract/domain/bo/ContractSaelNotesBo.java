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
 * 合同用印记录业务对象 contract_sael_notes
 *
 * @author zhaoxinms
 * @date 2022-09-07
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同用印记录业务对象")
public class ContractSaelNotesBo extends BaseEntity {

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
     * 用印申请id
     */
    @ApiModelProperty(value = "用印申请id", required = true)
    @NotBlank(message = "用印申请id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractSealId;

    /**
     * 印章id
     */
    @ApiModelProperty(value = "印章id", required = true)
    @NotBlank(message = "印章id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String confSealId;

    /**
     * 用印时间
     */
    @ApiModelProperty(value = "用印时间")
    private Date sealUseTime;

    /**
     * 印章签署状态 0 待签署 1 确认签署 2 拒绝签署
     */
    @ApiModelProperty(value = "印章签署状态 1 待签署 2 确认签署 3 拒绝签署")
    private String sealSignStatus;

    /**
     * 印章拒绝签署原因
     */
    @ApiModelProperty(value = "印章拒绝签署原因")
    private String sealSignRefuseReason;

    /**
     * 签约主体名称
     */
    @ApiModelProperty(value = "签约主体名称")
    private String signingSubjectName;

    /**
     * 签约主体id
     */
    @ApiModelProperty(value = "签约主体id")
    private String signingSubjectId;

    /**
     * 用印申请人名称
     */
    @ApiModelProperty(value = "用印申请人名称")
    private String sealApplicantName;

    /**
     * 用印申请人id
     */
    @ApiModelProperty(value = "用印申请人id")
    private String sealApplicantId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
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
     * 申请时间范围
     */
    private List<Long> createTimeRange;

}
