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

import java.math.BigDecimal;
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
 * 合同草拟业务对象 contract_draft
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同草拟业务对象")
public class ContractDraftBo extends BaseEntity {

    /**
     * 存量合同标识
     */
    public static final String IS_STOCK = "1";

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    @ApiModelProperty(value = "发起审批时间范围", required = true)
    private List<Long> createTimeRange;

    /**
     * 合同名称
     */
    @ApiModelProperty(value = "合同名称", required = true)
    @NotBlank(message = "合同名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractName;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    @NotBlank(message = "合同类型不能为空", groups = {AddGroup.class, EditGroup.class})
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
     * 文件组版本
     */
    @ApiModelProperty(value = "文件组版本", required = true)
    private String fileGroupsVersion;

    /**
     * 文件组版本名称
     */
    @ApiModelProperty(value = "文件组版本名称", required = true)
    private String fileGroupsVersionName;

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
     * 文件组id
     */
    @ApiModelProperty(value = "文件组id", required = true)
    private String fileGroupsId;

    /**
     * 协同状态
     */
    @ApiModelProperty(value = "协同状态", required = true)
    private String coordinationStatus;

    /**
     * 协同人
     */
    @ApiModelProperty(value = "协同人", required = true)
    private String contractCollaborators;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    private String tenantId;

    /**
     * 文件类型
     */
    @ApiModelProperty(value = "文件组")
    private String fileGroup;

    /**
     * 合同编号
     */
    @ApiModelProperty(value = "合同编号")
    private String contractCode;

    /**
     * 合同状态
     */
    @ApiModelProperty(value = "合同状态")
    private String contractStatus;

    /**
     * 纠纷原因
     */
    @ApiModelProperty(value = "纠纷原因", required = true)
    private String contractDisputesReason;

    /**
     * 纠纷状态
     */
    @ApiModelProperty(value = "纠纷状态", required = true)
    private String contractDisputeStatus;

    /**
     * 所属档案名称
     */
    @ApiModelProperty(value = "所属档案名称", required = true)
    private String archivesName;

    /**
     * 所属档案id
     */
    @ApiModelProperty(value = "所属档案id", required = true)
    private String archivesId;

    /**
     * 金额（不含税）
     */
    @ApiModelProperty(value = "金额（不含税）")
    private BigDecimal excludeTaxAmount; // 金额（不含税）
    /**
     * 税率
     */
    @ApiModelProperty(value = "税率")
    private String tax; // 税率
    /**
     * 增值税税额
     */
    @ApiModelProperty(value = "增值税税额")
    private BigDecimal taxAmount; // 增值税税额
    /**
     * 发票类型
     */
    @ApiModelProperty(value = "发票类型")
    private String invoiceType; // 发票类型
    /**
     * 合同作废 0 未作废 1 已作废
     */
    @ApiModelProperty(value = "合同作废 0 未作废 1 已作废")
    private String contractCancel;
    /**
     * 合同作废原因
     */
    @ApiModelProperty(value = "合同作废原因")
    private String contractCancelRemark;
    
    /**
     * 是否是模板合同
     */
    @ApiModelProperty(value = "是否是模板合同")
    private String isTemplate;
    /**
     * 项目经理
     */
    @ApiModelProperty(value = "项目经理")
    private String projectManager;
    /**
     * 账期
     */
    @ApiModelProperty(value = "账期")
    private String moneyPeriod; // 账期
    /**
     * 公司资质
     */
    @ApiModelProperty(value = "公司资质")
    private String certificateType;// 公司资质
    /**
     * 是否续约
     */
    @ApiModelProperty(value = "是否续约")
    private String renewal; // 是否续约
    /**
     * 续约条款
     */
    @ApiModelProperty(value = "续约条款")
    private String renewalText; // 续约条款

    /**
     * 过滤条件
     */
    @ApiModelProperty(value = "过滤条件")
    private String filter;
    /**
     * 创建时间排序
     */
    @ApiModelProperty(value = "创建时间排序")
    private String createTimeOrder;
    /**
     * 生效时间排序
     */
    @ApiModelProperty(value = "生效时间排序")
    private String effectiveTimeOrder;
    /**
     * 相对方名
     */
    @ApiModelProperty(value = "相对方名")
    private String partnerNames;
    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型")
    private String inouttype;

    /**
     * 草拟人部门id
     */
    @ApiModelProperty(value = "草拟人部门id")
    private String drafterDepartId;
    /**
     * 草拟人部门名
     */
    @ApiModelProperty(value = "草拟人部门名")
    private String drafterDepartName;
    /**
     * 相对方的甲方乙方信息
     */
    @ApiModelProperty(value = "相对方的甲方乙方信息")
    private String merchant;
    
    /**
     * 关键字
     */
    @ApiModelProperty(value = "关键字")
    private String keyword;
    /**
     * 是否存量合同
     */
    @ApiModelProperty(value = "是否存量合同")
    private String contractStock;
    
    /**
     * 结束时间类型，有固定期限和无固定期限
     */
    private String endTimeType;
    
    /**
     * 我方主体名
     */
    private String subjectNames;
    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    private List<String> contractTypeArray;
    
    /**
     * 合同批量提交的json
     */
    private List<ContractBatchData> batchJson;
}
