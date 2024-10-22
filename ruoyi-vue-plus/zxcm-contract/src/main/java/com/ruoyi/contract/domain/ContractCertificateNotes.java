package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 资质申请记录对象 contract_certificate_notes
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_certificate_notes")
public class ContractCertificateNotes extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "ID")
    private String id;
    /**
     * 合同id
     */
    private String contractDraftId;
    /**
     * 资质申请id
     */
    private String contractCertificateId;
    /**
     * 资质类型
     */
    private String certificateType;
    /**
     * 资质使用时间
     */
    private Date certificateUseTime;
    /**
     * 资质签署状态 0 待签署 1 确认签署 2 拒绝签署
     */
    private String certificateSignStatus;
    /**
     * 资质拒绝签署原因
     */
    private String certificateSignRefuseReason;
    /**
     * 签约主体名称
     */
    private String signingSubjectName;
    /**
     * 签约主体id
     */
    private String signingSubjectId;
    /**
     * 资质申请人名称
     */
    private String certificateApplicantName;
    /**
     * 资质申请人id
     */
    private String certificateApplicantId;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 盖章人id
     */
    private String sealStampedId;
    /**
     * 资质申请类型 0 合同用印 1 变更用印
     */
    private String applyType;

}
