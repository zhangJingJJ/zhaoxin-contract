package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 资质申请记录对象 contract_qualification_apply_notes
 *
 * @author ruoyi
 * @date 2024-06-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_qualification_apply_notes")
public class ContractQualificationApplyNotes extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同id
     */
    private String contractId;
    /**
     * 资质id
     */
    private String qualificationId;
    /**
     * 资质申请id
     */
    private String qualificationApplyId;
    /**
     * 资质名称
     */
    private String qualificationName;
    /**
     * 资质申请状态
     */
    private String qualificationApplyStatus;
    /**
     * 资质申请类型 0 合同 1非合同
     */
    private String qualificationApplyType;
    /**
     * 资质申请人
     */
    private String qualificationApplyUser;
    /**
     * 资质申请人名称
     */
    private String applyUserName;
    /**
     * 资质申请天数
     */
    private String qualificationApplyDays;
    /**
     * 资质拒绝申请原因
     */
    private String qualificationRefuseReason;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 预计归还时间
     */
    private Date backPreTime; 
    /**
     * 实际归还时间
     */
    private Date backTime; 
    
    /**
     * 审批通过时间
     */
    private Date approvePassTime;

}
