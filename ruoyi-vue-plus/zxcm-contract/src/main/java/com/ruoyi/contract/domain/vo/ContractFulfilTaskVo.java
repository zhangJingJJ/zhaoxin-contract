package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 履约任务视图对象 contract_fulfil_task
 *
 * @author fanhuibin
 * @date 2022-08-09
 */
@Data
@ApiModel("履约任务视图对象")
@ExcelIgnoreUnannotated
public class ContractFulfilTaskVo {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    @ApiModelProperty("ID")
    private Long id;

    /**
     * 名称
     */
    @ExcelProperty(value = "名称")
    @ApiModelProperty("名称")
    private String name;

    /**
     * 合同编号
     */
    @ExcelProperty(value = "合同编号")
    @ApiModelProperty("合同编号")
    private String contractCode;

    /**
     * 合同名
     */
    @ExcelProperty(value = "合同名")
    @ApiModelProperty("合同名")
    private String contractName;

    /**
     * 合同id
     */
    @ExcelProperty(value = "合同id")
    @ApiModelProperty("合同id")
    private Long contractId;

    /**
     * 前置任务id
     */
    @ExcelProperty(value = "前置任务id")
    @ApiModelProperty("前置任务id")
    private Long preTaskId;

    /**
     * 截止时间
     */
    @ExcelProperty(value = "截止时间")
    @ApiModelProperty("截止时间")
    private Date deadline;

    /**
     * 截止时间
     */
    @ExcelProperty(value = "完成时间")
    @ApiModelProperty("完成时间")
    private Date doneTime;

    /**
     * 收支类型
     */
    @ExcelProperty(value = "收支类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_IN_OUT_CASH")
    @ApiModelProperty("收支类型")
    private String inOutCash;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    @ApiModelProperty("排序")
    private String taskOrder;

    /**
     * 消息提醒时间
     */
    @ExcelProperty(value = "消息提醒时间")
    @ApiModelProperty("消息提醒时间")
    private Date warnDate;

    /**
     * 任务执行人
     */
    @ExcelProperty(value = "任务执行人")
    @ApiModelProperty("任务执行人")
    private String assignee;
    
    /**
     * 合同负责人
     */
    @ExcelProperty(value = "合同负责人")
    @ApiModelProperty("合同负责人")
    private String contractChargeName;

    /**
     * 任务执行人
     */
    @ExcelProperty(value = "任务执行人")
    @ApiModelProperty("任务执行人")
    private Long assigneeUserId;
    
    /**
     * 任务执行人
     */
    private String assigneeUserName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;

    /**
     * 是否需要附件
     */
    @ExcelProperty(value = "是否需要附件")
    @ApiModelProperty("是否需要附件")
    private Long attachment;

    /**
     * 附件状态
     */
    @ExcelProperty(value = "附件状态")
    @ApiModelProperty("附件状态")
    private Long attachmentStatus;

    /**
     * 任务金额
     */
    @ExcelProperty(value = "任务金额")
    @ApiModelProperty("任务金额")
    private String amount;

    /**
     * 任务状态
     */
    @ExcelProperty(value = "任务状态")
    @ApiModelProperty("任务状态")
    private Long taskStatus;

    /**
     * 任务类型
     */
    @ExcelProperty(value = "任务类型")
    @ApiModelProperty("任务类型")
    private Long taskType;

    /**
     * 超期提醒
     */
    @ApiModelProperty("超期提醒")
    private String warnColor;
    /**
     * 超期提醒重要等级
     */
    @ApiModelProperty("超期提醒重要等级")
    private String warnLevel;

    /**
     * 前置任务名
     */
    @ApiModelProperty("前置任务名")
    private String preTaskName;

    /**
     * 合同状态
     */
    @ExcelProperty(value = "合同状态")
    @ApiModelProperty("合同状态")
    private String contractStatus;

    /**
     * 角色
     */
    @ApiModelProperty("角色")
    private String contractRole = "任务执行人";
    
    /**
     * 任务说明
     */
    private String taskDesc;

    /**
     * 预警信息
     */
    @ApiModelProperty("预警信息")
    private String warnText;

    public String getWarnText() {
        if (this.getDeadline() == null) {
            return "无";
        } else if ((this.getDeadline().getTime() - System.currentTimeMillis()) > 0) {
            return "剩" + ((this.getDeadline().getTime() - System.currentTimeMillis()) / (24L * 60L * 60L * 1000L) + 1L)
                + "天";
        } else if (this.getDeadline().getTime() - System.currentTimeMillis() > -1L * 24L * 60L * 60L * 1000L) {
            return "今日到期";
        } else {
            return "逾期" + ((System.currentTimeMillis() - this.getDeadline().getTime()) / (24L * 60L * 60L * 1000L))
                + "天";
        }
    }
}
