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

import javax.validation.constraints.NotBlank;

import com.alibaba.druid.util.StringUtils;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.service.impl.ContractDraftServiceImpl;
import com.ruoyi.form.domain.vo.FormVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同草拟视图对象
 *
 */
@Data
@ApiModel("合同历史对象")
@ExcelIgnoreUnannotated
public class ContractHisVo {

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
    private String draftId;

    /**
     * 合同名称
     */
    @ExcelProperty(value = "合同名称")
    @ApiModelProperty("合同名称")
    private String contractName;

    /**
     * 合同类型
     */
    @ExcelProperty(value = "合同类型")
    @ApiModelProperty("合同类型")
    private String contractType;

    /**
     * 合同类型名称
     */
    @ApiModelProperty(value = "合同类型名称", required = true)
    @NotBlank(message = "合同类型名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractTypeName;

    /**
     * 合同类型明细
     */
    private FormVo form;

    /**
     * 文件组版本名称
     */
    @ExcelProperty(value = "文件组版本名称")
    @ApiModelProperty("文件组版本名称")
    private String fileGroupsVersionName;

    /**
     * 协同状态
     */
    @ExcelProperty(value = "协同状态")
    @ApiModelProperty("协同状态")
    private String coordinationStatus;

    /**
     * 协同人
     */
    @ExcelProperty(value = "协同人")
    @ApiModelProperty("协同人")
    private String contractCollaborators;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @ApiModelProperty("创建时间")
    private Date createTime;

    private String fileGroup;

    private String fileGroupsVersion;

    /**
     * 文件组id
     */
    private String fileGroupsId;

    /**
     * 合同状态
     */
    private String contractStatus;
    /**
     * 印章状态
     */
    private String contractStampedStatus;
    /**
     * 归档状态
     */
    private String contractFilingStatus;
    /**
     * 归档时间
     */
    private Date contractFilingTime;
    /**
     * 复核状态
     */
    private String contractReviewStatus;
    /**
     * 变更状态
     */
    private String contractChangeStatus;

    /**
     * 审批状态
     */
    private String contractApproveStatus;
    /**
     * 审批申请时间
     */
    private Date contractApproveApplyTime;
    /**
     * 审批通过时间
     */
    private Date contractApprovePassTime;
    /**
     * 纠纷状态
     */
    private String contractDisputeStatus;
    /**
     * 纠纷登记人名称
     */
    private String disputeRegistrantName;

    /**
     * 纠纷登记人id
     */
    private String disputesRegistrantId;
    /**
     * 纠纷原因
     */
    private String contractDisputesReason;
    /**
     * 纠纷登记时间
     */
    private Date disputesRegisterTime;
    /**
     * 合同编号
     */
    private String contractCode;
    /**
     * 协同人名称展示
     */
    private String contractCollaboratorsName;

    /**
     * 归档-档案ID
     */
    private String contractArchivesId;
    /**
     * 档案名称
     */
    private String archivesName;
    /**
     * 档案密级
     */
    private String archivesClassified;
    /**
     * 归档时间
     */
    private Date contractArchivesTime;

    /**
     * 所属项目id
     */
    private String projectId;
    /**
     * 所属项目
     */
    private String projectName;
    /**
     * 所属项目编号
     */
    private String projectCode;
    /**
     * 拟稿人
     */
    private String drafterName;
    /**
     * 主合同正文是否归档 0 未归档 1归档
     */
    private String mainFileToArchive = "0";
    /**
     * 是否包含未归档文件 0 没有 1有
     */
    private String noArchive = "0";
    /**
     * 是否包含合同阅读权限
     */
    private String hasBorrowP = "0";

    /**
     * 合同负责人id
     */
    private String contractChargeId;

    /**
     * 合同负责人名称
     */
    private String contractChargeName;

    /**
     * 合同申请表
     */
    private ContractAuditForm auditForm;

    /**
     * 合同主体
     */
    private String subjects;

    /**
     * 合同相对方
     */
    private String partners;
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

    private String subjectNames;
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
     * 生效时间
     */
    private Date effectiveTime;
    /**
     * 截止时间
     */
    private Date endTime;
    /**
     * 扩展表单配置
     */
    private String extForm;
    /**
     * 扩展表单字段
     */
    private String extData;

    private Long changeId;

    private Long auditId;
    /**
     * 合同身份 拟稿和负责
     */
    private String contractRole;
    /**
     * 拟稿人id
     */
    private String drafterId;

    private Long sealFilesId;

    private int undoTaskNum;

    private int doneTaskNum;

    private BigDecimal excludeTaxAmount; // 金额（不含税）
    private String tax; // 税率
    private BigDecimal taxAmount; // 增值税税额
    private String invoiceType; // 发票类型

    private String fulfilStatus;

    public String getFulfilStatus() {
        return ContractDraftServiceImpl.getFulfilStatus(this.getEffectiveTime(), this.getEndTime(),
            this.getContractChangeStatus());
    }

    // 合同距离到期的显示颜色
    private String warnType;

    public String getWarnType() {
        if (StringUtils.isEmpty(this.getContractStatus())) {
            return "";
        }
        if (this.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())
            || this.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getIndex())) {
            if (this.getEffectiveTime().getTime() > System.currentTimeMillis()) {
                return "primary";
            } else if (this.getEndTime() == null) {
                return "primary";
            } else {
                if (this.getEndTime().getTime() - System.currentTimeMillis() > 30l * 24L * 60L * 60L * 1000L) {
                    return "primary";
                } else if (this.getEndTime().getTime() - System.currentTimeMillis() > -1l * 24L * 60L * 60L * 1000L) {
                    return "warning";
                } else {
                    return "danger";
                }
            }
        } else if (this.getContractStatus().equals(ContractEnums.ContractStatusEnums.done.getIndex())) {
            return "success";
        } else {
            return "";
        }

    }

    // 合同距离到期的显示文字
    private String warnText;

    public String getWarnText() {
        if (StringUtils.isEmpty(this.getContractStatus())) {
            return "";
        }
        if (this.getContractStatus().equals(ContractEnums.ContractStatusEnums.fulfil.getIndex())
            || this.getContractStatus().equals(ContractEnums.ContractStatusEnums.suspend.getIndex())) {
            if (this.getEffectiveTime().getTime() > System.currentTimeMillis()) {
                return "未生效";
            } else if (this.getEndTime() == null) {
                return "无";
            } else {
                if (this.getEndTime().getTime() - System.currentTimeMillis() > 0) {
                    return "剩"
                        + ((this.getEndTime().getTime() - System.currentTimeMillis()) / (24L * 60L * 60L * 1000L) + 1l)
                        + "天";
                } else if (this.getEndTime().getTime() - System.currentTimeMillis() > -1l * 24L * 60L * 60L * 1000L) {
                    return "今日到期";
                } else {
                    return "逾期"
                        + ((System.currentTimeMillis() - this.getEndTime().getTime()) / (24L * 60L * 60L * 1000L))
                        + "天";
                }
            }
        } else if (this.getContractStatus().equals(ContractEnums.ContractStatusEnums.done.getIndex())) {
            return "已结束";
        } else {
            return "";
        }
    }
}
