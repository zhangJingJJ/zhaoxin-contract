package com.ruoyi.contract.domain;

import java.sql.Timestamp;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同纠纷节点登记
 *
 * @author zhaoff
 * @date 2022-08-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_dispute_node")
public class ContractDisputeNode extends BaseEntity {

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 节点名称
     */
    @TableField(value = "name")
    private String name;
    /**
     * 节点时间
     */
    @TableField(value = "node_time")
    private Timestamp nodeTime;
    /**
     * 情况说明
     */
    @TableField(value = "remark")
    private String remark;
    /**
     * 文件ID
     */
    @TableField(value = "file_infos")
    private String fileInfos;

    /**
     * 草拟合同id
     */
    @TableField(value = "contract_draft_id")
    private String contractDraftId;

    /**
     * 租户id
     */
    private String tenantId;
}
