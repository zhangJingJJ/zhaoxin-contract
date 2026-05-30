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
 * 合同草拟视图对象 contract_draft
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
@Data
@ApiModel("合同草拟视图对象")
@ExcelIgnoreUnannotated
public class ContractDraftVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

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

    /**
     * 合同正文文件组
     */
    @ApiModelProperty("合同正文文件组")
    private String fileGroup;

    /**
     * 合同正文文件组
     */
    @ApiModelProperty("合同正文文件组")
    private String fileGroupsVersion;

    /**
     * 文件组id
     */
    @ApiModelProperty("文件组id")
    private String fileGroupsId;

    /**
     * 合同状态
     */
    @ApiModelProperty("合同状态")
    private String contractStatus;
    /**
     * 印章状态
     */
    @ApiModelProperty("印章状态")
    private String contractStampedStatus;
    /**
     * 归档状态
     */
    @ApiModelProperty("归档状态")
    private String contractFilingStatus;
    /**
     * 归档时间
     */
    @ApiModelProperty("归档时间")
    private Date contractFilingTime;
    /**
     * 复核状态
     */
    @ApiModelProperty("复核状态")
    private String contractReviewStatus;
    /**
     * 变更状态
     */
    @ApiModelProperty("变更状态")
    private String contractChangeStatus;

    /**
     * 审批状态
     */
    @ApiModelProperty("审批状态")
    private String contractApproveStatus;
    /**
     * 审批申请时间
     */
    @ApiModelProperty("审批申请时间")
    private Date contractApproveApplyTime;
    /**
     * 审批通过时间
     */
    @ApiModelProperty("审批通过时间")
    private Date contractApprovePassTime;
    /**
     * 纠纷状态
     */
    @ApiModelProperty("纠纷状态")
    private String contractDisputeStatus;
    /**
     * 纠纷登记人名称
     */
    @ApiModelProperty("纠纷登记人名称")
    private String disputeRegistrantName;

    /**
     * 纠纷登记人id
     */
    @ApiModelProperty("纠纷登记人id")
    private String disputesRegistrantId;
    /**
     * 纠纷原因
     */
    @ApiModelProperty("纠纷原因")
    private String contractDisputesReason;
    /**
     * 纠纷登记时间
     */
    @ApiModelProperty("纠纷登记时间")
    private Date disputesRegisterTime;
    /**
     * 合同编号
     */
    @ApiModelProperty("合同编号")
    private String contractCode;
    /**
     * 协同人名称展示
     */
    @ApiModelProperty("协同人名称展示")
    private String contractCollaboratorsName;

    /**
     * 归档-档案ID
     */
    @ApiModelProperty("归档-档案ID")
    private String contractArchivesId;
    /**
     * 档案名称
     */
    @ApiModelProperty("档案名称")
    private String archivesName;
    /**
     * 档案密级
     */
    @ApiModelProperty("档案密级")
    private String archivesClassified;
    /**
     * 归档时间
     */
    @ApiModelProperty("归档时间")
    private Date contractArchivesTime;

    /**
     * 所属项目id
     */
    @ApiModelProperty("所属项目id")
    private String projectId;
    /**
     * 所属项目
     */
    @ApiModelProperty("所属项目")
    private String projectName;
    /**
     * 所属项目编号
     */
    @ApiModelProperty("所属项目编号")
    private String projectCode;
    /**
     * 拟稿人
     */
    @ApiModelProperty("拟稿人")
    private String drafterName;
    /**
     * 主合同正文是否归档 0 未归档 1归档
     */
    @ApiModelProperty("主合同正文是否归档 0 未归档 1归档")
    private String mainFileToArchive = "0";
    /**
     * 是否包含未归档文件 0 没有 1有
     */
    @ApiModelProperty("是否包含未归档文件 0 没有 1有")
    private String noArchive = "0";
    /**
     * 是否包含合同阅读权限
     */
    @ApiModelProperty("是否包含合同阅读权限")
    private String hasBorrowP = "0";

    /**
     * 合同负责人id
     */
    @ApiModelProperty("合同负责人id")
    private String contractChargeId;

    /**
     * 合同负责人名称
     */
    @ApiModelProperty("合同负责人名称")
    private String contractChargeName;

    /**
     * 合同申请表
     */
    @ApiModelProperty("合同申请表")
    private ContractAuditForm auditForm;

    /**
     * 合同主体
     */
    @ApiModelProperty("合同主体")
    private String subjects;

    /**
     * 合同相对方
     */
    @ApiModelProperty("合同相对方")
    private String partners;
    /**
     * 关联合同id
     */
    @ApiModelProperty("关联合同id")
    private String relatedContractId;
    /**
     * 关联合同名称
     */
    @ApiModelProperty("关联合同名称")
    private String relatedContractName;
    /**
     * 关联合同编号
     */
    @ApiModelProperty("关联合同编号")
    private String relatedContractCode;
    /**
     * 关联类型
     */
    @ApiModelProperty("关联类型")
    private String relatedType;
    /**
     * 关联时间
     */
    @ApiModelProperty("关联时间")
    private Date relatedTime;

    /**
     * 我方主体名，多个、隔开
     */
    @ApiModelProperty("我方主体名，多个、隔开")
    private String subjectNames;
    /**
     * 相对方主体名，多个、隔开
     */
    @ApiModelProperty("相对方主体名，多个、隔开")
    private String partnerNames;
    /**
     * 币种
     */
    @ApiModelProperty(" 币种")
    private String currency;
    /**
     * 合同金额
     */
    @ApiModelProperty("合同金额")
    private String amount;
    /**
     * 收支类型
     */
    @ApiModelProperty("收支类型")
    private String inouttype;
    /**
     * 生效时间
     */
    @ApiModelProperty("生效时间")
    private Date effectiveTime;
    /**
     * 截止时间
     */
    @ApiModelProperty("截止时间")
    private Date endTime;
    /**
     * 扩展表单配置
     */
    @ApiModelProperty("扩展表单配置")
    private String extForm;
    /**
     * 扩展表单字段
     */
    @ApiModelProperty("扩展表单字段")
    private String extData;

    /**
     * 变更单id
     */
    @ApiModelProperty("变更单id")
    private Long changeId;

    /**
     * 审核单id
     */
    @ApiModelProperty("审核单id")
    private Long auditId;
    /**
     * 合同身份 拟稿和负责
     */
    @ApiModelProperty("合同身份 拟稿和负责")
    private String contractRole;
    /**
     * 拟稿人id
     */
    @ApiModelProperty("拟稿人id")
    private String drafterId;

    /**
     * 双章文件id
     */
    @ApiModelProperty("双章文件id")
    private Long sealFilesId;

    /**
     * 未完成任务数量
     */
    @ApiModelProperty("未完成任务数量")
    private int undoTaskNum;

    /**
     * 已完成任务数量
     */
    @ApiModelProperty("已完成任务数量")
    private int doneTaskNum;

    /**
     * 金额（不含税）
     */
    @ApiModelProperty("金额（不含税）")
    private BigDecimal excludeTaxAmount;
    /**
     * 税率
     */
    @ApiModelProperty("税率")
    private String tax;
    /**
     * 增值税税额
     */
    @ApiModelProperty("增值税税额")
    private BigDecimal taxAmount;
    /**
     * 发票类型
     */
    @ApiModelProperty("发票类型")
    private String invoiceType;
    /**
     * 是否是模板合同
     */
    @ApiModelProperty("是否是模板合同")
    private String isTemplate;
    /**
     * 项目经理
     */
    @ApiModelProperty("项目经理")
    private String projectManager;
    /**
     * 账期
     */
    @ApiModelProperty("账期")
    private String moneyPeriod;
    /**
     * 公司资质
     */
    @ApiModelProperty("公司资质")
    private String certificateType;
    /**
     * 是否续约
     */
    @ApiModelProperty("是否续约")
    private String renewal;
    /**
     * 续约条款
     */
    @ApiModelProperty("续约条款")
    private String renewalText;
    /**
     * 合同摘要
     */
    @ApiModelProperty("合同摘要")
    private String remarks;
    /**
     * 合同模板id
     */
    @ApiModelProperty("合同模板id")
    private String contractTemplateId;
    /**
     * 合同模板类型
     */
    @ApiModelProperty("合同模板类型")
    private String contractTemplateType;
    /**
     * 拟稿人部门
     */
    @ApiModelProperty("拟稿人部门")
    private String drafterDepartName;
    /**
     * 拟稿人部门id
     */
    @ApiModelProperty("拟稿人部门id")
    private String drafterDepartId;
    /**
     * 条款
     */
    @ApiModelProperty("条款")
    private String clauses;

    /**
     * 相对方的甲方乙方信息
     */
    @ApiModelProperty("相对方的甲方乙方信息")
    private String merchant;

    /**
     * 履约状态
     */
    @ApiModelProperty("履约状态")
    private String fulfilStatus;

    /**
     * 合同作废 0 未作废 1 已作废
     */
    @ApiModelProperty("合同作废 0 未作废 1 已作废")
    private String contractCancel;
    /**
     * 合同作废原因
     */
    @ApiModelProperty("合同作废原因")
    private String contractCancelRemark;

    /**
     * 是否存量合同，1是，0否
     */
    @ApiModelProperty("是否存量合同，1是，0否")
    private String contractStock;
    
    /**
     * 结束时间类型，有固定期限和无固定期限
     */
    private String endTimeType;

    /**
     * 审核中的状态显示
     */
    @ApiModelProperty("审核中显示的状态")
    private String statusDetailShow;

    public String getFulfilStatus() {
        return ContractDraftServiceImpl.getFulfilStatus(this.getEffectiveTime(), this.getEndTime(),
            this.getContractChangeStatus());
    }

    public String getStatusDetailShow() {
        return ContractDraftServiceImpl.getContractStatusShow(this);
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
                if (this.getEndTime().getTime() - System.currentTimeMillis() > 30L * 24L * 60L * 60L * 1000L) {
                    return "primary";
                } else if (this.getEndTime().getTime() - System.currentTimeMillis() > -1L * 24L * 60L * 60L * 1000L) {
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
                        + ((this.getEndTime().getTime() - System.currentTimeMillis()) / (24L * 60L * 60L * 1000L) + 1L)
                        + "天";
                } else if (this.getEndTime().getTime() - System.currentTimeMillis() > -1L * 24L * 60L * 60L * 1000L) {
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
    
    /**
     * 续约状态,2已续约，3不续约
     */
    private String renewedStatus;
    /**
     * 是否批处理合同
     */
    private String batch;
}
