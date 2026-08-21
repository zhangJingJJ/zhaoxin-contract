package com.ruoyi.sync.domain.bo;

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
 * 第三方账号业务对象 sync_account
 *
 * @author xiaolei
 * @date 2024-06-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("第三方账号业务对象")
public class SyncAccountBo extends BaseEntity {

    /**
     * 自然主键
     */
    @ApiModelProperty(value = "自然主键", required = true)
    @NotBlank(message = "自然主键不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    @NotBlank(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userId;

    /**
     * 第三方类型
     */
    @ApiModelProperty(value = "第三方类型", required = true)
    @NotBlank(message = "第三方类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdType;

    /**
     * 第三方账号id
     */
    @ApiModelProperty(value = "第三方账号id", required = true)
    @NotBlank(message = "第三方账号id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdId;

    /**
     * 第三方账号名
     */
    @ApiModelProperty(value = "第三方账号名", required = true)
    @NotBlank(message = "第三方账号名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdName;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = true)
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sortCode;
}
