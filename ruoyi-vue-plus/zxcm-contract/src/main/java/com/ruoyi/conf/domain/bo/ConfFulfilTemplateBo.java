package com.ruoyi.conf.domain.bo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 履约范例配置业务对象 conf_fulfil_template
 *
 * @author fanhuibin
 * @date 2022-07-25
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("履约范例配置业务对象")
public class ConfFulfilTemplateBo extends BaseEntity {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID", required = true)
    @NotNull(message = "ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 履约范例名
     */
    @ApiModelProperty(value = "履约范例名", required = true)
    @NotBlank(message = "履约范例名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    @ApiModelProperty(value = "合同类型", required = true)
    @NotNull(message = "合同类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractType;

    @ApiModelProperty(value = "合同类型", required = true)
    @NotNull(message = "合同类型不能为空", groups = {EditGroup.class})
    private Long contractTypeId;

    @ApiModelProperty(value = "描述", required = true)
    private String remarks;

    /**
     * 模板配置
     */
    @ApiModelProperty(value = "模板配置", required = true)
    @NotBlank(message = "模板配置不能为空", groups = {AddGroup.class, EditGroup.class})
    private String json;
}
