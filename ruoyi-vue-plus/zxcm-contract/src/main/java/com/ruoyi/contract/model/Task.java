package com.ruoyi.contract.model;

import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class Task {
    /**
     * 是否必须有附件
     */
    @ApiModelProperty("是否必须有附件")
    private boolean attachment;
    /**
     * 任务名
     */
    @ApiModelProperty("任务名")
    private String label;
    /**
     * 任务类型
     */
    @ApiModelProperty("任务类型")
    private String taskType;
    /**
     * 任务金额
     */
    @ApiModelProperty("任务金额")
    private String taskAmount;
    /**
     * 任务执行人
     */
    @ApiModelProperty("任务执行人")
    private List<String> taskExecutor;
    /**
     * 任务提醒设置
     */
    @ApiModelProperty("任务提醒设置")
    private Integer taskRemind;
    /***
     * 完成时间
     */
    @ApiModelProperty("完成时间")
    private Date doneTime;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String taskRemarks;
    /**
     * 合同相关条款
     */
    @ApiModelProperty("合同相关条款")
    private String taskClause;
    /**
     * id
     */
    @ApiModelProperty("id")
    private String id;
    /**
     * 类型
     */
    @ApiModelProperty("类型")
    private String type;
    /**
     * 父id
     */
    @ApiModelProperty("父id")
    private Long nodeId;
    /**
     * 截止时间
     */
    @ApiModelProperty("截止时间")
    private Long deadline;
    /**
     * 前置任务
     */
    @ApiModelProperty("前置任务")
    private Long preTaskId;
    /**
     * 任务id
     */
    @ApiModelProperty("任务id")
    private Long taskId;
    /**
     * 金额
     */
    @ApiModelProperty("金额")
    private String amount;
    /**
     * 状态
     */
    @ApiModelProperty("状态")
    private Long status;
}