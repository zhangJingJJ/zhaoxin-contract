package com.ruoyi.contract.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同审批单对象 contract_change_form
 *
 * @author xiaolei
 * @date 2022-09-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_change_form")
public class ContractChangeForm extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 合同id
     */
    private Long contractId;

    /**
     * 合同历史id
     */
    private Long hisId;

    /**
     * 变更单号
     */
    private String changeCode;
    /**
     * 签约主体
     */
    private String subjects;
    /**
     * 合同相对方
     */
    private String partners;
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
     * 扩展表单字段
     */
    private String extData;
    /**
     * 申请人
     */
    private String applyUserId;
    /**
     * 申请部门
     */
    private String applyDept;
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
     * 申请人姓名
     */
    private String applyUserName;
    /**
     * 申请部门名
     */
    private String applyDeptName;
    /**
     * 扩展字段
     */
    private String extForm;
    /**
     * 文件上传
     */
    private String uploadFile;
    /**
     * 签约主体
     */
    private String subjectNames;
    /**
     * 相对方
     */
    private String partnerNames;
    /**
     * 合同名
     */
    private String contractName;
    /**
     * 变更原因
     */
    private String changeReason;
    /**
     * 是否中止原合同任务
     */
    private String stopTaskFlag;
    /**
     * 要中止的任务
     */
    private String stopTaskIds;
    /**
     * 是否需要盖章
     */
    private String stampFlag;
    /**
     * 变更类型
     */
    private String changeType;

    /**
     * 变更审批结果
     */
    private String changeAuditStatus;

    /**
     * 审批成功时间
     */
    private Date auditTime;

    /**
     * 变更状态
     */
    private String changeStatus;

    /**
     * 合同编号
     */
    private String contractCode;

    /**
     * 变更单用印状态
     */
    private String changeStampStatus;

    /**
     * 变更复核状态
     */
    private String changeReviewStatus;

    /**
     * 流程id
     */
    private String instanceId; 
    /**
     * 流程定义key
     */
    private String instanceDefKey; 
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
     * 当前任务
     */
    private String currentTask;
    /**
     * 当前任务办理人
     */
    private String currentAssignee;
}
