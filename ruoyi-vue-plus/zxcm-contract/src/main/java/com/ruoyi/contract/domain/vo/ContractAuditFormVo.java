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

package com.ruoyi.contract.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同审批单视图对象 contract_audit_form
 *
 * @author zhaoxinms
 * @date 2022-08-29
 */
@Data
@ApiModel("合同审批单视图对象")
@ExcelIgnoreUnannotated
public class ContractAuditFormVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 审批单号
     */
    @ExcelProperty(value = "审批单号")
    @ApiModelProperty("审批单号")
    private String auditCode;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @ApiModelProperty("审批状态")
    private String auditStatus;

    /**
     * 合同id
     */
    @ExcelProperty(value = "合同id")
    @ApiModelProperty("合同id")
    private Long contractId;

    /**
     * 合同名
     */
    @ExcelProperty(value = "合同名")
    @ApiModelProperty("合同名")
    private String contractName;

    /**
     * 合同主体
     */
    @ExcelProperty(value = "合同主体")
    @ApiModelProperty("合同主体")
    private String subjects;

    /**
     * 合同相对方
     */
    @ExcelProperty(value = "合同相对方")
    @ApiModelProperty("合同相对方")
    private String partners;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_CURRENCY")
    @ApiModelProperty("币种")
    private String currency;

    /**
     * 合同金额
     */
    @ExcelProperty(value = "合同金额")
    @ApiModelProperty("合同金额")
    private String amount;

    /**
     * 收支类型
     */
    @ExcelProperty(value = "收支类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_IN_OUT_CASH")
    @ApiModelProperty("收支类型")
    private String inouttype;

    /**
     * 所属项目
     */
    @ExcelProperty(value = "所属项目")
    @ApiModelProperty("所属项目")
    private Long projectId;

    /**
     * 生效时间
     */
    @ExcelProperty(value = "生效时间")
    @ApiModelProperty("生效时间")
    private Date effectiveTime;

    /**
     * 截止时间
     */
    @ExcelProperty(value = "截止时间")
    @ApiModelProperty("截止时间")
    private Date endTime;

    /**
     * 盖章顺序
     */
    @ExcelProperty(value = "盖章顺序", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_STAMP_ORDER")
    @ApiModelProperty("盖章顺序")
    private String stampOrder;

    /**
     * 印章类型
     */
    @ExcelProperty(value = "印章类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SEAL_TYPE")
    @ApiModelProperty("印章类型")
    private String stampType;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 扩展表单配置
     */
    @ExcelProperty(value = "扩展表单配置")
    @ApiModelProperty("扩展表单配置")
    private String extForm;

    /**
     * 扩展表单字段
     */
    @ExcelProperty(value = "扩展表单字段")
    @ApiModelProperty("扩展表单字段")
    private String extData;

    /**
     * 申请人
     */
    @ExcelProperty(value = "申请人")
    @ApiModelProperty("申请人")
    private String applyUserId;

    /**
     * 申请部门
     */
    @ExcelProperty(value = "申请部门")
    @ApiModelProperty("申请部门")
    private String applyDept;

    /**
     * 附件
     */
    @ApiModelProperty("审批附件")
    private String uploadFile;

    /**
     * 相对方名
     */
    @ApiModelProperty("相对方")
    private String partnerNames;

    /**
     * 签约主体信息
     */
    @ApiModelProperty("签约主体")
    private String subjectNames;

    /**
     * 流程id
     */
    private String instanceId; 
    /**
     * 流程定义key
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
     * 开票类型
     */
    private String invoiceType; 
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
     * 创建时间
     */
    private Date createTime;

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
     * 公司资质
     */
    private String certificateType;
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
     * 修订中的文件json
     */
    private String modifyFiles;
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
