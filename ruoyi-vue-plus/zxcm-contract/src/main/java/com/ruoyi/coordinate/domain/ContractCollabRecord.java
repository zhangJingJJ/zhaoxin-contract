package com.ruoyi.coordinate.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协同操作记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_record")
public class ContractCollabRecord extends BaseEntity {

    @TableId(value = "id")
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
}
