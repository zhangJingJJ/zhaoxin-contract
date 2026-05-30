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

package com.ruoyi.contract.domain.vo;

import java.sql.Timestamp;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同借阅记录视图对象 contract_borrow
 *
 * @author zhaoxinms
 * @date 2022-08-21
 */
@Data
@ApiModel("合同借阅记录视图对象")
@ExcelIgnoreUnannotated
public class ContractBorrowVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 对应合同ID
     */
    @ExcelProperty(value = "对应合同ID")
    @ApiModelProperty("对应合同ID")
    private String contractDraftId;

    @ApiModelProperty("合同信息")
    private String contractCode;
    private String contractName;

    @ApiModelProperty("档案ID")
    private String contractArchivesId;

    @ApiModelProperty("档案名称")
    private String contractArchivesName;

    @ApiModelProperty("档案密级")
    private String archivesSecretLevel;

    @ApiModelProperty("归档时间")
    private Timestamp archivesTime;

    /**
     * 借阅人ID
     */
    @ExcelProperty(value = "借阅人ID")
    @ApiModelProperty("借阅人ID")
    private Long borrowUserId;

    @ExcelProperty(value = "借阅人姓名")
    @ApiModelProperty("借阅人姓名")
    private String borrowUserName;

    @ApiModelProperty("借阅人部门")
    private String borrowUserDepartName;

    @ApiModelProperty("借阅人电话")
    private String borrowUserPhone;

    @ApiModelProperty("借阅人档案权限")
    private String borrowUserSecretLevel;

    /**
     * 借阅申请时间
     */
    @ExcelProperty(value = "借阅申请时间")
    @ApiModelProperty("借阅申请时间")
    private Date borrowTime;

    /**
     * 审批人ID
     */
    @ExcelProperty(value = "审批人ID")
    @ApiModelProperty("审批人ID")
    private Long checkUserId;

    /**
     * 审批时间
     */
    @ExcelProperty(value = "审批时间")
    @ApiModelProperty("审批时间")
    private Date checkTime;

    /**
     * 归还操作人ID
     */
    @ExcelProperty(value = "归还操作人ID")
    @ApiModelProperty("归还操作人ID")
    private Long backUserId;

    @ApiModelProperty(value = "拒绝理由")
    private String refuseReason;

    @ApiModelProperty(value = "状态: 0借阅申请中  1借阅审批同意  2借阅审批拒绝3 已经借出 4 已经归还")
    private String status;

    @ApiModelProperty(value = "预计归还时间")
    private Timestamp backPreTime;

    @ApiModelProperty(value = "归还时间")
    private Timestamp backTime;

    @ApiModelProperty(value = "借阅申请理由")
    private String borrowReason;

    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @ApiModelProperty(value = "借阅类型：1在线借阅 2合同原件借阅")
    private String borrowType;

}
