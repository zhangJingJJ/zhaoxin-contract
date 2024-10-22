package com.ruoyi.form.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;



/**
 * 子表管理视图对象 form_table_field
 *
 * @author fanhuibin
 * @date 2022-07-16
 */
@Data
@ApiModel("子表管理视图对象")
@ExcelIgnoreUnannotated
public class FormTableFieldVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 表头名称
     */
    @ExcelProperty(value = "表头名称")
    @ApiModelProperty("表头名称")
    private String name;

    /**
     * 表头ID
     */
    @ExcelProperty(value = "表头ID")
    @ApiModelProperty("表头ID")
    private String keyId;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型")
    @ApiModelProperty("类型")
    private String type;

    /**
     * 字段的设置
     */
    @ExcelProperty(value = "字段的设置")
    @ApiModelProperty("字段的设置")
    private String json;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;

    /**
     * 父id
     */
    @ExcelProperty(value = "父id")
    @ApiModelProperty("父id")
    private Long fieldId;


}
