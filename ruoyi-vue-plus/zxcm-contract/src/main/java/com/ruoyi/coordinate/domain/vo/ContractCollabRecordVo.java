package com.ruoyi.coordinate.domain.vo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class ContractCollabRecordVo {

    private Long id;
    /**
     * 所属合同
     */
    private String contractId;
    /**
     * 所属文件
     */
    private String fileId;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 操作用户名
     */
    private String userName;
    /**
     * 操作人ID
     */
    private String userId;
    /**
     * 操作类型 1 发起协同 2 修改正文文档 3 退出协同 8 修改协同人 9 结束协同
     */
    private Integer type;
    /**
     * 涉及的正文内容
     */
    private String content;
    /**
     * 评论内容
     */
    private String remark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
