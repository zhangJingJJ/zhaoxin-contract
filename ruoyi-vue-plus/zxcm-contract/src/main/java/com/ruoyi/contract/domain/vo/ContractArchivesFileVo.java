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

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同归档文档视图对象 contract_archives_file
 *
 * @author zhaoxinms
 * @date 2022-08-26
 */
@Data
@ApiModel("合同归档文档视图对象")
@ExcelIgnoreUnannotated
public class ContractArchivesFileVo {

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

    /**
     * 归档类型：1合同文件或者 2履约凭证
     */
    @ExcelProperty(value = "归档类型：1合同文件或者 2履约凭证")
    @ApiModelProperty("归档类型：1合同文件或者 2履约凭证")
    private String contractFileType;

    /**
     * 合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票
     */
    @ExcelProperty(value = "合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票")
    @ApiModelProperty("合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票")
    private String contractArchiveType;

    /**
     * 文件ID
     */
    @ExcelProperty(value = "文件ID")
    @ApiModelProperty("文件ID")
    private Long fileId;

    /**
     * 归档状态:1待归档/2已归档
     */
    @ExcelProperty(value = "归档状态:1待归档/2已归档")
    @ApiModelProperty("归档状态:1待归档/2已归档")
    private String status;

    /**
     * 租户
     */
    @ExcelProperty(value = "租户")
    @ApiModelProperty("租户")
    private String tenantId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty("$column.columnComment")
    private String fileName;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty("$column.columnComment")
    private Long uploadUserId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty("$column.columnComment")
    private String uploadUserName;

    /**
     * 归档时间
     */
    @ExcelProperty(value = "归档时间")
    @ApiModelProperty("归档时间")
    private Date archiveTime;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @ApiModelProperty("$column.columnComment")
    private Long archiveUserId;

    @ApiModelProperty("其他的ID，包括DraftFile和Message")
    private String otherId;

}
