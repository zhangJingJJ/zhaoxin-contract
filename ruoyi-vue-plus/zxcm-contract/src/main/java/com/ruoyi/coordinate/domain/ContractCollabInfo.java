package com.ruoyi.coordinate.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协同信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_collab_info")
public class ContractCollabInfo extends BaseEntity {

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 所属合同编号
     */
    private String contractId;

    private String fileId;

    /**
     * 类型 1提醒 2求助
     */
    private Integer type;
    /**
     * 原文位置
     */
    private String position;
    /**
     * 原文内容
     */
    private String content;
    /**
     * 书写的内容
     */
    private String remarks;
    /**
     * 0未审查（默认） 1 已审查
     */
    private Integer status;
    /**
     * 已经选择的审查人JSON，冗余 [{"id":"1629646797666590721","name":"赵六","parentId":"dept1629646060672851969"}]
     */
    private String checkers;

    private String createUserName;

}
