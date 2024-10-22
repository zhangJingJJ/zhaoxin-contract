package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同备注对象 contract_remarks
 *
 * @author H
 * @date 2023-07-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_remarks")
public class ContractRemarks extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;
    /**
     * 合同id
     */
    private Long contractId;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 创建人id
     */
    private String createUserId;

}
