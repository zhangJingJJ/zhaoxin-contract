package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同用印记录对象 CONTRACT_SEAL_NOTES
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_seal_notes")
public class ContractSaelNotes extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同id
     */
    private String contractDraftId;
    /**
     * 用印申请id
     */
    private String contractSealId;
    /**
     * 印章id
     */
    private String confSealId;
    /**
     * 用印时间
     */
    private Date sealUseTime;
    /**
     * 印章签署状态 0 待签署 1 确认签署 2 拒绝签署
     */
    private String sealSignStatus;
    /**
     * 印章拒绝签署原因
     */
    private String sealSignRefuseReason;
    /**
     * 签约主体名称
     */
    private String signingSubjectName;
    /**
     * 签约主体id
     */
    private String signingSubjectId;
    /**
     * 用印申请人名称
     */
    private String sealApplicantName;
    /**
     * 用印申请人id
     */
    private String sealApplicantId;
    /**
     * 0 未删除 1 已删除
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
     * 盖章人Id
     */
    private String sealStampedId;

    /**
     * 用印申请类型 0 合同用印 1 变更用印
     */
    private String applyType;

}
