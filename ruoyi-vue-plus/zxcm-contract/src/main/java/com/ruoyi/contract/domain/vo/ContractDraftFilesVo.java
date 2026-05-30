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
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同文件视图对象 contract_draft_files
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
@Data
@ApiModel("合同文件视图对象")
@ExcelIgnoreUnannotated
public class ContractDraftFilesVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 草拟合同id
     */
    @ExcelProperty(value = "草拟合同id")
    @ApiModelProperty("草拟合同id")
    private String contractDraftId;

    /**
     * 文件id
     */
    @ExcelProperty(value = "文件id")
    @ApiModelProperty("文件id")
    private String mainFileId;

    /**
     * 主文件名
     */
    @ExcelProperty(value = "主文件名", converter = ExcelDictConvert.class)
    @ApiModelProperty("主文件名")
    private String mainFileName;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "文件版本", converter = ExcelDictConvert.class)
    @ApiModelProperty("文件版本")
    private String fileGroupsVersion;

    @ExcelProperty(value = "文件版本", converter = ExcelDictConvert.class)
    @ApiModelProperty("文件版本")
    private String fileGroupsVersionName;

    /**
     * 协同人
     */
    @ExcelProperty(value = "协同人")
    @ApiModelProperty("协同人")
    private String contractCollaborators;

    /**
     * 协同状态
     */
    @ExcelProperty(value = "协同状态")
    @ApiModelProperty("协同状态")
    private String coordinationStatus;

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
     * 文件组json
     */
    private String fileGroupsJson;

    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 创建者
     */
    private String createBy;

    private String createByName;

    private Date createTime;
}
