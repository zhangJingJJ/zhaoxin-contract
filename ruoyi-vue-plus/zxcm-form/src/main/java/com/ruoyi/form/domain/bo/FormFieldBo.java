package com.ruoyi.form.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 元素管理业务对象 form_field
 *
 * @author fanhuibin
 * @date 2022-07-14
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("元素管理业务对象")
public class FormFieldBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 元素名称
     */
    @ApiModelProperty(value = "元素名称", required = true)
    @NotBlank(message = "元素名称不能为空", groups = { AddGroup.class })
    private String name;

    /**
     * 元素ID
     */
    @ApiModelProperty(value = "元素ID", required = true)
    @NotBlank(message = "元素ID不能为空", groups = { AddGroup.class })
    private String keyId;

    /**
     * 类型
     */
    @ApiModelProperty(value = "类型", required = true)
    @NotBlank(message = "类型不能为空", groups = { AddGroup.class })
    private String type;
    
    /**
     * 类型
     */
    @ApiModelProperty(value = "删除标记", required = true)
    private String delFlag;
}
