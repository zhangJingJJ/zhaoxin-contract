package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_fulfil_task")
public class ContractFulfilTask extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 合同id
     */
    private Long contractId;
    /**
     * 前置任务id
     */
    private Long preTaskId;
    /**
     * 截止时间
     */
    private Date deadline;
    /**
     * 收支类型
     */
    private String inOutCash;
    /**
     * 排序
     */
    private String taskOrder;
    /**
     * 消息提醒时间
     */
    private Date warnDate;
    /**
     * 消息状态
     */
    private String warnFlag;
    /**
     * 任务执行人
     */
    private String assignee;
    /**
     * 任务执行人
     */
    private Long assigneeUserId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 是否需要附件
     */
    private Long attachment;
    /**
     * 附件状态
     */
    private Long attachmentStatus;
    /**
     * 任务金额
     */
    private String amount;
    /**
     * 任务状态
     */
    private Long taskStatus;
    /**
     * 任务类型
     */
    private Long taskType;
    /**
     * nodeId
     */
    private Long nodeId;
    /**
     * type
     */
    private String type;
    /**
     * 任务结束时间
     */
    private Date doneTime;
    /**
     * 任务说明
     */
    private String taskDesc;
//    /**
//     * 收款状态
//     */
//    private String incomeStatus;
//    /**
//     * 付款状态
//     */
//    private String paymentStatus;
//    /**
//     * 开票状态
//     */
//    private String invoiceStatus;
//    /**
//     * 收款时间
//     */
//    private Date incomeTime;
//    /**
//     * 收款金额
//     */
//    private String incomeMoney; //已收款金额
//    /**
//     * 付款时间
//     */
//    private Date paymentTime;
//    /**
//     * 付款申请单
//     */
//    private String paymentApplyForm;
//    /**
//     * 付款申请时间
//     */
//    private Date paymentApplyTime;
//    /**
//     * 付款金额
//     */
//    private String PaymentMoney;
//    /**
//     * 开票表单
//     */
//    private String invoiceForm;
//    /**
//     * 开票截止时间
//     */
//    private Date invoiceDeadline;
//    /**
//     * 开票时间
//     */
//    private Date invoiceTime;
//    /**
//     * 收款人
//     */
//    private String incomeUserName;
//    /**
//     * 收款人名
//     */
//    private Long incomeUserId;
//    /**
//     * 付款用户名
//     */
//    private String paymentUserName;
//    /**
//     * 付款用户id
//     */
//    private Long paymentUserId;
}
