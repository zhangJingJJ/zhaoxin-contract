package com.ruoyi.coordinate.domain;

import java.sql.Timestamp;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协同表，与合同草拟表一一对应
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab")
public class ContractCollab extends BaseEntity {

    @TableId(value = "id")
    private Long id;
    /**
     * 对应的合同ID
     */
    private String contractId;

    /**
     * 发起协同描述
     */
    private String initRemark;

    /**
     * 结束协同描述
     */
    private String quitRemark;
    /**
     * 结束时间
     */
    private Timestamp quitTime;

}
