package com.ruoyi.contract.model;

import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class Node {
    /**
     * 节点名
     */
    @ApiModelProperty("节点名")
    private String label;
    /**
     * 节点金额
     */
    @ApiModelProperty("节点金额")
    private String nodeAmount;
    /**
     * 节点金额
     */
    @ApiModelProperty("节点金额")
    private String amount; 
    /**
     * id
     */
    @ApiModelProperty("id")
    private String id;
    /**
     * 节点类型
     */
    @ApiModelProperty("节点类型")
    private String type;
    /**
     * 下级任务
     */
    @ApiModelProperty("下级任务")
    private List<Task> children;
    /**
     * 截止时间
     */
    @ApiModelProperty("截止时间")
    private Long deadline;
    /**
     * 任务id
     */
    @ApiModelProperty("任务id")
    private Long taskId;
    /**
     * 节点状态
     */
    @ApiModelProperty("节点状态")
    private Long status;
    /**
     * 完成时间
     */
    @ApiModelProperty("完成时间")
    private Date doneTime;
}