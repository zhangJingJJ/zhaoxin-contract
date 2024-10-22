package com.ruoyi.template.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同模板使用范围视图对象 template_scope
 *
 * @author xiaolei
 * @date 2022-08-18
 */
@Data
@ApiModel("合同模板使用范围视图对象")
@ExcelIgnoreUnannotated
public class TemplateScopeVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 模板id
     */
    @ExcelProperty(value = "模板id")
    @ApiModelProperty("模板id")
    private String templateId;

    /**
     * 适用部门
     */
    @ApiModelProperty(value = "部门id", required = true)
    private String deptId;
    
    /**
     * 员工id
     */
    @ApiModelProperty(value = "员工id", required = true)
    private String userId;
    /**
     * 适用类型 0 部门 1人员
     */
    @ApiModelProperty(value = "适用类型", required = true)
    private String scopeType;
    
    /**
     * name
     */
    private String name;
    /**
     * 人员名
     */
    private String nickName;
    /**
     * 部门名
     */
    private String deptName;
}
