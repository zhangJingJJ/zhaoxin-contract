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
