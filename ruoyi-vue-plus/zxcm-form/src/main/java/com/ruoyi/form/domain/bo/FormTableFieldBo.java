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
 * 子表管理业务对象 form_table_field
 *
 * @author fanhuibin
 * @date 2022-07-16
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("子表管理业务对象")
public class FormTableFieldBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 表头名称
     */
    @ApiModelProperty(value = "表头名称", required = true)
    @NotBlank(message = "表头名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 表头ID
     */
    @ApiModelProperty(value = "表头ID", required = true)
    @NotBlank(message = "表头ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String keyId;

    /**
     * 类型
     */
    @ApiModelProperty(value = "类型", required = true)
    @NotBlank(message = "类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 父id
     */
    @ApiModelProperty(value = "父id", required = true)
    @NotNull(message = "父id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fieldId;

    private String delFlag;
}
