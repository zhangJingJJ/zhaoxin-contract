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

package com.ruoyi.conf.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 档案管理视图对象 conf_archives
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@Data
@ApiModel("档案管理视图对象")
@ExcelIgnoreUnannotated
public class ConfArchivesVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 档案名称
     */
    @ExcelProperty(value = "档案名称")
    @ApiModelProperty("档案名称")
    private String archivesName;

    /**
     * 档案年份
     */
    @ExcelProperty(value = "档案年份")
    @ApiModelProperty("档案年份")
    private Date archivesYear;

    /**
     * 档案编号
     */
    @ExcelProperty(value = "档案编号")
    @ApiModelProperty("档案编号")
    private String archivesCode;

    /**
     * 档案密级
     */
    @ExcelProperty(value = "档案密级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "business_status")
    @ApiModelProperty("档案密级")
    private String archivesClassified;

    /**
     * 档案存放地点
     */
    @ExcelProperty(value = "档案存放地点")
    @ApiModelProperty("档案存放地点")
    private String archivesStorageLocation;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

}
