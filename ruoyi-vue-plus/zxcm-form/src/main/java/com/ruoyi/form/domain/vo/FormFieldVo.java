package com.ruoyi.form.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;
import java.util.List;



/**
 * 元素管理视图对象 form_field
 *
 * @author fanhuibin
 * @date 2022-07-14
 */
@Data
@ApiModel("元素管理视图对象")
@ExcelIgnoreUnannotated

public class FormFieldVo {

    private static final long serialVersionUID = 1L;

    public FormFieldVo() {
    }
    
    public FormFieldVo(Long id, String keyId, String name) {
    	this.id = id;
        this.name = name;
        this.keyId = keyId;
    }

    public FormFieldVo(String keyId, String name) {
        this.name = name;
        this.keyId = keyId;
    }

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    /**
     * 元素名称
     */
    @ExcelProperty(value = "元素名称")
    @ApiModelProperty("元素名称")
    private String name;

    /**
     * 元素ID
     */
    @ExcelProperty(value = "元素ID")
    @ApiModelProperty("元素ID")
    private String keyId;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "INPUT_TYPE")
    @ApiModelProperty("类型")
    private String type;

    /**
     * 字段的设置
     */
    @ExcelProperty(value = "字段的设置")
    @ApiModelProperty("字段的设置")
    private String json;

    private boolean hasChildren;

    private List<FormTableFieldVo> children;
}
