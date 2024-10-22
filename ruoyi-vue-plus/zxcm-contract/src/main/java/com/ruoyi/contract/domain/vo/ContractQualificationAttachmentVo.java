package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 资质文件视图
 */
@Data
@ApiModel("资质文件视图")
@ExcelIgnoreUnannotated
public class ContractQualificationAttachmentVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 文件id
     */
    @ApiModelProperty("文件id")
    private Long uid;

    /**
     * 附件名称
     */
    @ExcelProperty(value = "附件名称")
    @ApiModelProperty("附件名称")
    private String name;

    /**
     * 附件名称
     */
    @ExcelProperty(value = "附件路径")
    @ApiModelProperty(value = "附件路径")
    private String url;

    
}
