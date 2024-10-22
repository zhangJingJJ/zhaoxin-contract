package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 履约任务消息对象 contract_fulfil_task_message
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_fulfil_task_message")
public class ContractFulfilTaskMessage extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 名称
     */
    private String name;
    /**
     * 任务id
     */
    private Long taskId;
    /**
     * 消息
     */
    private String message;
    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 文件id
     */
    private Long fileId;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 类型
     */
    private Long type;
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

}
