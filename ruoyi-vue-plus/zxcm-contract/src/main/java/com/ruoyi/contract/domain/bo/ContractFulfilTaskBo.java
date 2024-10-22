package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 履约任务业务对象 contract_fulfil_task
 *
 * @author fanhuibin
 * @date 2022-08-09
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("履约任务业务对象")
public class ContractFulfilTaskBo extends BaseEntity {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID", required = true)
    @NotNull(message = "ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 名称
     */
    @ApiModelProperty(value = "名称", required = true)
    @NotBlank(message = "名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 合同编号
     */
    @ApiModelProperty(value = "合同编号", required = true)
    @NotBlank(message = "合同编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractCode;

    /**
     * 合同名
     */
    @ApiModelProperty(value = "合同名", required = true)
    @NotBlank(message = "合同名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractName;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotNull(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long contractId;

    /**
     * 前置任务id
     */
    @ApiModelProperty(value = "前置任务id", required = true)
    @NotNull(message = "前置任务id不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long preTaskId;

    /**
     * 截止时间
     */
    @ApiModelProperty(value = "截止时间", required = true)
    @NotNull(message = "截止时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date deadline;

    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型", required = true)
    @NotBlank(message = "收支类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String inOutCash;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = true)
    @NotBlank(message = "排序不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taskOrder;

    /**
     * 消息提醒时间
     */
    @ApiModelProperty(value = "消息提醒时间", required = true)
    @NotNull(message = "消息提醒时间不能为空", groups = {AddGroup.class, EditGroup.class})
    private Date warnDate;

    /**
     * 任务执行人
     */
    @ApiModelProperty(value = "任务执行人", required = true)
    @NotBlank(message = "任务执行人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String assignee;

    /**
     * 任务执行人
     */
    @ApiModelProperty(value = "任务执行人", required = true)
    @NotNull(message = "任务执行人不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long assigneeUserId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    @NotBlank(message = "租户id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String tenantId;

    /**
     * 是否需要附件
     */
    @ApiModelProperty(value = "是否需要附件", required = true)
    @NotNull(message = "是否需要附件不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long attachment;

    /**
     * 附件状态
     */
    @ApiModelProperty(value = "附件状态", required = true)
    @NotNull(message = "附件状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long attachmentStatus;

    /**
     * 任务金额
     */
    @ApiModelProperty(value = "任务金额", required = true)
    private String amount;

    /**
     * 任务状态
     */
    @ApiModelProperty(value = "任务状态", required = true)
    @NotNull(message = "任务状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long taskStatus;

    /**
     * 任务类型
     */
    @ApiModelProperty(value = "任务类型", required = true)
    @NotNull(message = "任务类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long taskType;

    /**
     * 签约相对方
     */
    @ApiModelProperty(value = "相对方", required = true)
    private String partner;

    /**
     * 过滤条件
     */
    private String filter;

    /**
     * 合同负责人
     */
    private String contractChargeName;

    /**
     * 查询关键字
     */
    private String keyword;
}
