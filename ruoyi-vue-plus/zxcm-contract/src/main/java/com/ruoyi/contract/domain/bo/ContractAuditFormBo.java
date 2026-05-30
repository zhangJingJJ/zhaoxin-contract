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
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同审批单业务对象 contract_audit_form
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同审批单业务对象")
public class ContractAuditFormBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotNull(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long contractId;

    /**
     * 合同名
     */
    @ApiModelProperty(value = "合同名", required = true)
    @NotBlank(message = "合同名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractName;

    /**
     * 合同主体
     */
    @ApiModelProperty(value = "合同主体", required = true)
    @NotBlank(message = "合同主体不能为空", groups = {AddGroup.class, EditGroup.class})
    private String subjects;

    /**
     * 合同相对方
     */
    @ApiModelProperty(value = "合同相对方", required = true)
    @NotBlank(message = "合同相对方不能为空", groups = {AddGroup.class, EditGroup.class})
    private String partners;

    /**
     * 币种
     */
    @ApiModelProperty(value = "币种", required = true)
    @NotBlank(message = "币种不能为空", groups = {AddGroup.class, EditGroup.class})
    private String currency;

    /**
     * 合同金额
     */
    @ApiModelProperty(value = "合同金额", required = true)
    @NotNull(message = "合同金额不能为空", groups = {AddGroup.class, EditGroup.class})
    private String amount;

    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型", required = true)
    @NotBlank(message = "收支类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String inouttype;

    /**
     * 所属项目
     */
    @ApiModelProperty(value = "所属项目", required = true)
    private Long projectId;

    /**
     * 生效时间
     */
    @ApiModelProperty(value = "生效时间", required = true)
    @NotNull(message = "生效时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date effectiveTime;

    /**
     * 截止时间
     */
    @ApiModelProperty(value = "截止时间", required = true)
    private Date endTime;

    /**
     * 盖章顺序
     */
    @ApiModelProperty(value = "盖章顺序", required = true)
    @NotBlank(message = "盖章顺序不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stampOrder;

    /**
     * 印章类型
     */
    @ApiModelProperty(value = "印章类型", required = true)
    @NotBlank(message = "印章类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stampType;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;

    /**
     * 扩展表单配置
     */
    @ApiModelProperty(value = "扩展表单配置", required = true)
    @NotBlank(message = "扩展表单配置不能为空", groups = {AddGroup.class, EditGroup.class})
    private String extForm;

    /**
     * 扩展表单字段
     */
    @ApiModelProperty(value = "扩展表单字段", required = true)
    @NotBlank(message = "扩展表单字段不能为空", groups = {AddGroup.class, EditGroup.class})
    private String extData;

    /**
     * 申请人
     */
    @ApiModelProperty(value = "申请人", required = true)
    @NotBlank(message = "申请人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyUserId;

    /**
     * 申请部门
     */
    @ApiModelProperty(value = "申请部门", required = true)
    @NotBlank(message = "申请部门不能为空", groups = {AddGroup.class, EditGroup.class})
    private String applyDept;

    /**
     * 附件
     */
    @ApiModelProperty(value = "附件")
    private String uploadFile;

    /**
     * 流程定义key
     */
    @ApiModelProperty(value = "流程定义key")
    private String instanceDefKey;

    /**
     * 关联合同id
     */
    @ApiModelProperty(value = "关联合同id")
    private String relatedContractId;
    /**
     * 关联合同名称
     */
    @ApiModelProperty(value = "关联合同名称")
    private String relatedContractName;
    /**
     * 关联合同编号
     */
    @ApiModelProperty(value = "关联合同编号")
    private String relatedContractCode;
    /**
     * 关联类型
     */
    @ApiModelProperty(value = "关联类型")
    private String relatedType;
    /**
     * 关联时间
     */
    @ApiModelProperty(value = "关联时间")
    private Date relatedTime;
    /**
     * 开票类型
     */
    @ApiModelProperty(value = "开票类型")
    private String invoiceType; 
    /**
     * 金额（不含税）
     */
    @ApiModelProperty(value = "金额（不含税）")
    private BigDecimal excludeTaxAmount; 
    /**
     * 税率
     */
    @ApiModelProperty(value = "税率")
    private String tax; 
    /**
     * 增值税税额
     */
    @ApiModelProperty(value = "增值税税额")
    private BigDecimal taxAmount; 

    /**
     * 资质类型
     */
    @ApiModelProperty(value = "资质类型")
    private String certificateType;

    /**
     * 是否是模板合同
     */
    @ApiModelProperty(value = "是否是模板合同")
    private String isTemplate; 
    /**
     * 合同项目名
     */
    @ApiModelProperty(value = "合同项目名")
    private String projectName; 
    /**
     * 项目经理
     */
    @ApiModelProperty(value = "项目经理")
    private String projectManager; 
    /**
     * 项目编号
     */
    @ApiModelProperty(value = "项目编号")
    private String projectCode; 
    /**
     * 账期
     */
    @ApiModelProperty(value = "账期")
    private String moneyPeriod; 
    /**
     * 是否续约
     */
    @ApiModelProperty(value = "是否续约")
    private String renewal; 
    /**
     * 续约条款
     */
    @ApiModelProperty(value = "续约条款")
    private String renewalText;

    /**
     * 条款
     */
    @ApiModelProperty(value = "条款")
    private String clauses;

    /**
     * 相对方的甲方乙方信息
     */
    @ApiModelProperty(value = "相对方的甲方乙方信息")
    private String merchant;

    /**
     * 合同编号
     */
    @ApiModelProperty(value = "合同编号")
    private String contractCode;
    
    /**
     * 申请资质详情
     */
    @ApiModelProperty(value = "申请资质详情", required = true)
    private String qualificationsArray;
    
    /**
     * 资质申请天数
     */
    @ApiModelProperty(value = "资质申请天数")
    private String qualificationApplyDays;
    
    /**
     * 预计资质归还时间
     */
    @ApiModelProperty(value = "预计资质归还时间")
    private Date qualificationBackPreTime; 
    
    /**
     * 结束时间类型，有固定期限和无固定期限
     */
    private String endTimeType;
}
