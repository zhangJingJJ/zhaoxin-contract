package com.ruoyi.conf.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import cn.hutool.json.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同印章视图对象 conf_seal
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */
@Data
@ApiModel("合同印章视图对象")
@ExcelIgnoreUnannotated
public class ConfSealVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 印章形态
     */
    @ExcelProperty(value = "印章形态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SEAL_FORM")
    @ApiModelProperty("印章形态")
    private String sealForm;

    /**
     * 签约主体id
     */
    @ExcelProperty(value = "签约主体id")
    @ApiModelProperty("签约主体id")
    private String signingSubjectId;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "签约主体名称")
    @ApiModelProperty("签约主体名称")
    private String signingSubjectName;

    /**
     * 印章类型
     */
    @ExcelProperty(value = "印章类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SEAL_TYPE")
    @ApiModelProperty("印章类型")
    private String sealType;

    /**
     * 印章名称
     */
    @ExcelProperty(value = "印章名称")
    @ApiModelProperty("印章名称")
    private String sealName;

    /**
     * 盖章人id
     */
    @ExcelProperty(value = "盖章人id")
    @ApiModelProperty("盖章人id")
    private String stampedById;

    /**
     * 盖章人名称
     */
    @ExcelProperty(value = "盖章人名称")
    @ApiModelProperty("盖章人名称")
    @JsonFormat
    private String stampedByName;

    /**
     * 保管部门id
     */
    @ExcelProperty(value = "保管部门id")
    @ApiModelProperty("保管部门id")
    private String custodyDepartmentId;

    /**
     * 保管部门名称
     */
    @ExcelProperty(value = "保管部门名称")
    @ApiModelProperty("保管部门名称")
    private String custodyDepartmentName;

    /**
     * 印章状态
     */
    @ExcelProperty(value = "印章状态")
    @ApiModelProperty("印章状态")
    private String sealStatus;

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

    private JSONArray stampedByNameArray = new JSONArray();

    private String stampedByIdPath;

}
