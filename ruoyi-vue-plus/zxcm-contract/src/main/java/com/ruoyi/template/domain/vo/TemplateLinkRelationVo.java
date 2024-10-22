package com.ruoyi.template.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 模板关联视图对象 template_link_relation
 *
 * @author xiaolei
 * @date 2022-08-18
 */
@Data
@ApiModel("模板关联视图对象")
@ExcelIgnoreUnannotated
public class TemplateLinkRelationVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 主模板id
     */
    @ExcelProperty(value = "主模板id")
    @ApiModelProperty("主模板id")
    private String parentId;

    /**
     * 子模板id
     */
    @ExcelProperty(value = "子模板id")
    @ApiModelProperty("子模板id")
    private String childId;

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

}
