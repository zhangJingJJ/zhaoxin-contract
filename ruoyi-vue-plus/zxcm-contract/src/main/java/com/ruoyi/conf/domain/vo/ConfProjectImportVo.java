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

import java.io.Serializable;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 项目导入vo
 */
@Data
@NoArgsConstructor
public class ConfProjectImportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String projectName;

    /**
     * 项目编号
     */
    @ExcelProperty(value = "项目编号")
    private String projectNumber;

//    @ExcelProperty(value = "业务归口", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "PROJECT_YWGK")
//    private String ywgk;
//
//    @ExcelProperty(value = "业务类型", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "PROJECT_YWLX")
//    private String ywlx;
//
//    @ExcelProperty(value = "行业类型", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "PROJECT_HYLX")
//    private String hylx;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

}
