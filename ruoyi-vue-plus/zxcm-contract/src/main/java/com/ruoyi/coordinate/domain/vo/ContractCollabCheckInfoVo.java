package com.ruoyi.coordinate.domain.vo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class ContractCollabCheckInfoVo {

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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;
}
