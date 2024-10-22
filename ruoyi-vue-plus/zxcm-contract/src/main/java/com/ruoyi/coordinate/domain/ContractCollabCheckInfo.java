package com.ruoyi.coordinate.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审查意见
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_check_info")
public class ContractCollabCheckInfo extends BaseEntity {

    @TableId(value = "id")
    private Long id;

    /**
     * 所属的审查ID
     */
    private Long infoId;
    /**
     * 审查人ID
     */
    private String checkUserId;
    /**
     * 审查人姓名
     */
    private String checkUserName;
    /**
     * 状态 0没有意见 1有意见 2完成审查 3重新审查
     */
    private Integer status = 0;
    /**
     * 审查意见
     */
    private String remark;

}
