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

package com.ruoyi.contract.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同审批单对象 contract_audit_form
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_audit_form")
public class ContractAuditForm extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 审批单号
     */
    private String auditCode;
    /**
     * 审批状态
     */
    private String auditStatus;
    /**
     * 合同id
     */
    private Long contractId;
    /**
     * 合同名
     */
    private String contractName;
    /**
     * 合同主体
     */
    private String subjects;
    /**
     * 合同主体
     */
    private String subjectNames;
    /**
     * 合同相对方
     */
    private String partners;
    /**
     * 合同相对方
     */
    private String partnerNames;
    /**
     * 币种
     */
    private String currency;
    /**
     * 合同金额
     */
    private String amount;
    /**
     * 收支类型
     */
    private String inouttype;
    /**
     * 所属项目
     */
    private Long projectId;
    /**
     * 生效时间
     */
    private Date effectiveTime;
    /**
     * 截止时间
     */
    private Date endTime;
    /**
     * 盖章顺序
     */
    private String stampOrder;
    /**
     * 印章类型
     */
    private String stampType;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 扩展表单配置
     */
    private String extForm;
    /**
     * 扩展表单字段
     */
    private String extData;
    /**
     * 申请人
     */
    private String applyUserId;
    /**
     * 申请人名
     */
    private String applyUserName;
    /**
     * 申请部门
     */
    private String applyDept;
    /**
     * 申请部门名
     */
    private String applyDeptName;
    /**
     * 0 未删除 1 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 上传文件
     */
    private String uploadFile;
    /**
     * 流程id
     */
    private String instanceId;
    /**
     * 流程定义
     */
    private String instanceDefKey; 

    /**
     * 关联合同id
     */
    private String relatedContractId;
    /**
     * 关联合同名称
     */
    private String relatedContractName;
    /**
     * 关联合同编号
     */
    private String relatedContractCode;
    /**
     * 关联类型
     */
    private String relatedType;
    /**
     * 关联时间
     */
    private Date relatedTime;
    /**
     * 金额（不含税）
     */
    private BigDecimal excludeTaxAmount;
    /**
     * 税率
     */
    private String tax; 
    /**
     * 增值税税额
     */
    private BigDecimal taxAmount; 
    /**
     * 发票类型
     */
    private String invoiceType; 

    /**
     * 当前待办任务
     */
    private String currentTask;
    /**
     * 当前办理人
     */
    private String currentAssignee;
    /**
     * 资质类型
     */
    private String certificateType;

    /**
     * 是否是模板合同
     */
    private String isTemplate;
    /**
     * 合同项目名
     */
    private String projectName; 
    /**
     * 项目经理
     */
    private String projectManager; 
    /**
     * 项目编号
     */
    private String projectCode; 
    /**
     * 账期
     */
    private String moneyPeriod; 
    /**
     * 是否续约
     */
    private String renewal;
    /**
     * 续约条款
     */
    private String renewalText;

    /**
     * 条款
     */
    private String clauses;

    /**
     * 相对方的甲方乙方信息
     */
    private String merchant;

    /**
     * 修订文件json
     */
    private String modifyFiles;

    /**
     * 合同编号
     */
    private String contractCode;
    
    /**
     * 申请资质详情
     */
    private String qualificationsArray;
    
    /**
     * 资质申请天数
     */
    private String qualificationApplyDays;
    
    /**
     * 预计资质归还时间
     */
    private Date qualificationBackPreTime; 
    /**
     * 结束时间类型，有固定期限和无固定期限
     */
    private String endTimeType;
}
