package com.ruoyi.template.domain.bo;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板条款类型业务对象 template_clause_type
 *
 * @author xiaolei
 * @date 2022-08-08
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("模板条款类型业务对象")
public class TemplateClauseTypeBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 条款类型名称
     */
    @ApiModelProperty(value = "条款类型名称", required = true)
    @NotBlank(message = "条款类型名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String clauseTypeName;

    /**
     * 条款类型编号
     */
    @ApiModelProperty(value = "条款类型编号", required = true)
    @NotBlank(message = "条款类型编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String clauseTypeCode;
    
    /**
     * 排序字段
     */
    @ApiModelProperty(value = "条款类型排序", required = true)
    private Integer sorting;
}
