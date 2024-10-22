package com.ruoyi.coordinate.domain.bo;

import lombok.Data;

@Data
public class ContractCollabCheckInfoBo {
    /**
     * 所属的消息
     */
    private String infoId;
    /**
     * 状态 0没有意见 1有意见
     */
    private String status;
    /**
     * 审查意见
     */
    private String remark;
}
