package com.ruoyi.contract.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同复核对象 contract_review
 *
 * @author xiaolei
 * @date 2022-10-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_review")
public class ContractReview extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 复核类型-合同复核
     */
    public static final String APPLY_TYPE_CONTRACT = "0";

    /**
     * 复核类型-变更复核
     */
    public static final String APPLY_TYPE_CHANGE = "1";

    /**
     * 复核申请生效状态-生效
     */
    public static final String TAKE_EFFECT_STATUS_Y = "0";

    /**
     * 复核申请生效状态-失效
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
    private String contractDraftId;
    /**
     * 申请复核时间
     */
    private Date applyReviewTime;
    /**
     * 申请类型
     */
    private String applyType;
    /**
     * 生效状态 0 生效 1失效
     */
    private String takeEffectStatus;
    /**
     * 复核申请人
     */
    private String reviewApplicant;
    /**
     * 复核签署状态 4 复核中 5 复核失败 6 复核通过
     */
    private String reviewSignStatus;
    /**
     * 上传双章时间
     */
    private Date uploadSealTime;
    /**
     * 复核人id
     */
    private String reviewerId;
    /**
     * 复核时间
     */
    private Date reviewTime;
    /**
     * 合同生效时间
     */
    private Date contractEffectiveTime;
    /**
     * 合同结束时间
     */
    private Date contractEndTime;
    /**
     * 合同负责人id
     */
    private String contractChargeId;
    /**
     * 双章合同文件组id
     */
    private String fileGroupsId;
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
     * 审批单id
     */
    private String auditId;

}
