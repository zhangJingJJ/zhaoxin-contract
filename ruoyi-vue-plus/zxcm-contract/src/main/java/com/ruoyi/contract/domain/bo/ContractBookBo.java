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
 * 合同台账bo
 * 
 * @author zhaoxinms
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同台账")
public class ContractBookBo extends BaseEntity {

    @ApiModelProperty(value = "创建时间范围", required = true)
    private List<Long> createTimeRange;

    @ApiModelProperty(value = "生效时间范围", required = true)
    private List<Long> effectiveTimeRange;

    @ApiModelProperty(value = "截止时间范围", required = true)
    private List<Long> endTimeRange;

    /**
     * 合同名称
     */
    @ApiModelProperty(value = "合同名称", required = true)
    private String contractName;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    private List<String> contractTypeArray;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    private String contractType;

    /**
     * 合同类型名称
     */
    @ApiModelProperty(value = "合同类型名称", required = true)
    @NotBlank(message = "合同类型名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractTypeName;

    /**
     * 关联合同id
     */
    @ApiModelProperty(value = "关联合同id", required = true)
    private String relatedContractId;

    /**
     * 关联合同名称
     */
    @ApiModelProperty(value = "关联合同名称", required = true)
    private String relatedContractName;

    /**
     * 合同编号
     */
    private List<Long> contractStatus;

    /**
     * 关联合同编号
     */
    @ApiModelProperty(value = "关联合同编号", required = true)
    private String relatedContractCode;

    /**
     * 关联类型
     */
    @ApiModelProperty(value = "关联类型", required = true)
    private String relatedType;

    /**
     * 关联时间
     */
    @ApiModelProperty(value = "关联时间", required = true)
    private Date relatedTime;

    /**
     * 合同模板id
     */
    @ApiModelProperty(value = "合同模板id", required = true)
    private String contractTemplateId;

    /**
     * 合同模板类型
     */
    @ApiModelProperty(value = "合同模板类型", required = true)
    private String contractTemplateType;

    /**
     * 拟稿人
     */
    @ApiModelProperty(value = "拟稿人", required = true)
    private String drafterName;

    /**
     * 拟稿人id
     */
    @ApiModelProperty(value = "拟稿人id", required = true)
    private String drafterId;

    /**
     * 当前审批人
     */
    @ApiModelProperty(value = "当前审批人", required = true)
    private String currentReviewer;

    /**
     * 当前审批人id
     */
    @ApiModelProperty(value = "当前审批人id", required = true)
    private String currentReviewerId;

    /**
     * 所属项目id
     */
    @ApiModelProperty(value = "所属项目id", required = true)
    private String projectId;

    /**
     * 所属项目
     */
    @ApiModelProperty(value = "所属项目", required = true)
    private String projectName;

    /**
     * 所属项目编号
     */
    @ApiModelProperty(value = "所属项目编号", required = true)
    private String projectCode;

    /**
     * 合同编号
     */
    private String contractCode;

    /**
     * 合同备注
     */
    private String remarks;

    @ApiModelProperty(value = "所属档案名称", required = false)
    private String archivesName;

    @ApiModelProperty(value = "所属档案id", required = false)
    private String archivesId;

    @ApiModelProperty(value = "签约主体", required = false)
    private String subject;

    @ApiModelProperty(value = "相对方", required = false)
    private String partner;

    @ApiModelProperty(value = "收支类型", required = false)
    private String inouttype;

    @ApiModelProperty(value = "档案库id", required = false)
    private String archiveId;

    /**
     * 创建时间排序
     */
    private String createTimeOrder;

    /**
     * 生效时间排序
     */
    private String effectiveTimeOrder;

    /**
     * 审批通过时间排序
     */
    private String contractApprovePassTimeOrder;
    /**
     * 截止时间排序
     */
    private String endTimeOrder;

    /**
     * 合同名或者合同编号
     */
    private String searchKey;
    /**
     * 合同所属部门
     */
    private String drafterDepartId;
}
