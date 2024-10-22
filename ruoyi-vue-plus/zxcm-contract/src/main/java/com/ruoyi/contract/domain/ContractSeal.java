package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用印管理对象 contract_seal
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_seal")
public class ContractSeal extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 用印类型-合同用印
     */
    public static final String APPLY_TYPE_CONTRACT = "0";

    /**
     * 用印类型-变更用印
     */
    public static final String APPLY_TYPE_CHANGE = "1";

    /**
     * 印章申请生效状态-生效
     */
    public static final String TAKE_EFFECT_STATUS_Y = "0";

    /**
     * 印章申请生效状态-失效
     */
    public static final String TAKE_EFFECT_STATUS_N = "1";

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同id
     */
    @TableField(value = "contract_draft_id")
    private String contractDraftId;
    /**
     * 申请盖章时间
     */
    @TableField(value = "apply_seal_time")
    private Date applySealTime;
    /**
     * 申请类型 0 合同用印 1 变更用印
     */
    @TableField(value = "apply_type")
    private String applyType;
    /**
     * 生效状态 0 生效 1失效
     */
    @TableField(value = "take_effect_status")
    private String takeEffectStatus;
    /**
     * 用印申请人
     */
    @TableField(value = "seal_applicant")
    private String sealApplicant;
    /**
     * 盖章人
     */
    @TableField(value = "seal_stamped_ids")
    private String sealStampedIds;
    /**
     * 印章批签署状态 0 签署中 1 已签署 2 已拒绝
     */
    @TableField(value = "seal_sign_status")
    private String sealSignStatus;
    /**
     * 0 未删除 1 已删除
     */
    @TableLogic
    @TableField(value = "del_flag")
    private String delFlag;
    /**
     * 备注
     */
    @TableField(value = "remarks")
    private String remarks;
    /**
     * 租户id
     */
    @TableField(value = "tenant_id")
    private String tenantId;

    /**
     * 审批单id,结合applyType = 0 存储合同审批单id applyType = 1 存储变更合同审批单id
     */
    private String auditId;
}
