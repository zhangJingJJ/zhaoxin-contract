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

package com.ruoyi.contract.domain;

import java.io.Serializable;
import java.sql.Timestamp;

import org.apache.ibatis.type.JdbcType;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 借阅记录
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */

@Data
@TableName("contract_borrow")
public class ContractBorrow implements Serializable {

    @ApiModelProperty(value = "主键")
    @TableId(value = "id")
    private Long id;

    @ApiModelProperty(value = "对应合同ID")
    @TableField(value = "contract_draft_id")
    private String contractDraftId;

    @ApiModelProperty(value = "借阅人")
    @TableField(value = "borrow_user_id")
    private Long borrowUserId;

    @ApiModelProperty(value = "借阅人")
    @TableField(value = "borrow_user_name")
    private String borrowUserName;

    @ApiModelProperty(value = "借阅申请时间")
    @TableField(value = "borrow_time")
    private Timestamp borrowTime;

    @ApiModelProperty(value = "借阅申请理由")
    @TableField(value = "borrow_reason")
    private String borrowReason;

    @ApiModelProperty(value = "审批人")
    @TableField(value = "check_user_id")
    private Long checkUserId;

    @ApiModelProperty(value = "审批时间")
    @TableField(value = "check_time")
    private Timestamp checkTime;

    @ApiModelProperty(value = "归还时间")
    @TableField(value = "back_time")
    private Timestamp backTime;

    @ApiModelProperty(value = "预计归还时间")
    @TableField(value = "back_pre_time")
    private Timestamp backPreTime;

    @ApiModelProperty(value = "归还人：可以借阅人归还；也可以是其他人强制更新")
    @TableField(value = "back_user_id")
    private Long backUserId;

    @ApiModelProperty(value = "状态: 0借阅申请中  1借阅审批同意  2借阅审批拒绝3 已经借出 4 已经归还")
    @TableField(value = "status")
    private String status = "0";

    @ApiModelProperty(value = "拒绝理由")
    @TableField(value = "refuse_reason", jdbcType = JdbcType.VARCHAR)
    private String refuseReason;

    @ApiModelProperty(value = "借阅类型：1在线借阅 2合同原件借阅")
    private String borrowType;
}
