package com.ruoyi.template.domain.bo;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TemplateJsonBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 自定表单JSON
     */
    @ApiModelProperty(value = "自定表单JSON", required = true)
    @NotBlank(message = "自定表单JSON不能为空", groups = {EditGroup.class})
    private String json;
}
