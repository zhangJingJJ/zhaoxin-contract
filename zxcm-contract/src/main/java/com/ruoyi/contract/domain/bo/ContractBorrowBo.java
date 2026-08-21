/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同借阅记录业务对象 contract_borrow
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同借阅记录业务对象")
public class ContractBorrowBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键")
    private Long id;

    /**
     * 对应合同ID
     */
    @ApiModelProperty(value = "对应合同ID", required = true)
    @NotNull(message = "对应合同ID不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long contractDraftId;

    /**
     * 借阅人ID
     */
    @ApiModelProperty(value = "借阅人ID")
    private Long borrowUserId;

    /**
     * 申请人姓名
     */
    @ApiModelProperty(value = "申请人姓名")
    private String borrowUserName;

    /**
     * 借阅申请时间
     */
    @ApiModelProperty(value = "借阅申请时间")
    private Date borrowTime;

    /**
     * 审批人ID
     */
    @ApiModelProperty(value = "审批人ID")
    private Long checkUserId;

    /**
     * 审批时间
     */
    @ApiModelProperty(value = "审批时间")
    private Date checkTime;

    /**
     * 归还操作人ID
     */
    @ApiModelProperty(value = "归还操作人ID")
    private Long backUserId;

    /**
     * 归还时间
     */
    @ApiModelProperty(value = "归还时间")
    private Date backTime;

    /**
     * 理论归还时间
     */
    @ApiModelProperty(value = "理论归还时间")
    private Date backPreTime;

    /**
     */
    @ApiModelProperty(value = "状态: 0借阅申请中  1借阅审批同意  2借阅审批拒绝3 已经借出 4 已经归还")
    private String status;

    /**
     * 拒绝理由
     */
    @ApiModelProperty(value = "拒绝理由")
    private String refuseReason;

    /**
     * 租户
     */
    @ApiModelProperty(value = "租户")
    private String tenantId;

    @ApiModelProperty(value = "借阅申请理由")
    private String borrowReason;

    @ApiModelProperty(value = "合同编号")
    private String contractCode;
    @ApiModelProperty(value = "合同名称")
    private String contractName;

    /**
     * 借阅类型
     */
    private String borrowType;

    /**
     * 相对方名
     */
    private String partnerNames;
    /**
     * 主体名
     */
    private String subjectNames;
}
