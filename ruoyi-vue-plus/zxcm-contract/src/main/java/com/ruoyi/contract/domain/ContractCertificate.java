package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同资质申请对象 contract_certificate
 *
 * @author xiaolei
 * @date 2023-07-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_certificate")
public class ContractCertificate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同表id
     */
    private String contractDraftId;
    /**
     * 申请资质时间
     */
    private Date applyCertificateTime;
    /**
     * 申请类型 0 合同资质 1 变更资质
     */
    private String applyType;
    /**
     * 生效状态 0 生效 1失效
     */
    private String takeEffectStatus;
    /**
     * 资质申请人
     */
    private String certificateApplicant;
    /**
     * 资质签署状态 0 签署中 1 已签署 2 已拒绝
     */
    private String certificateSignStatus;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 审批单id
     */
    private String auditId;

}
