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
 * 微信、钉钉用户同步业务对象 sync_user
 *
 * @author fanhuibin
 * @date 2024-04-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("微信、钉钉用户同步业务对象")
public class SyncUserBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    private String thirdType;

    /**
     * 数据类型(1:组织(公司与部门)，2:用户)
     */
    @ApiModelProperty(value = "数据类型(1:组织(公司与部门)，2:用户)", required = true)
    @NotNull(message = "数据类型(1:组织(公司与部门)，2:用户)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long dataType;

    /**
     * 系统对象ID
     */
    @ApiModelProperty(value = "系统对象ID", required = true)
    @NotBlank(message = "系统对象ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sysObjId;

    /**
     * 第三对象ID
     */
    @ApiModelProperty(value = "第三对象ID", required = true)
    @NotBlank(message = "第三对象ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String thirdObjId;

    /**
     * 描述或说明
     */
    @ApiModelProperty(value = "描述或说明", required = true)
    @NotBlank(message = "描述或说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;

    /**
     * 有效标志(0:未同步，1:同步成功，2:同步失败)
     */
    @ApiModelProperty(value = "有效标志(0:未同步，1:同步成功，2:同步失败)", required = true)
    @NotNull(message = "有效标志(0:未同步，1:同步成功，2:同步失败)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long enabledMark;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = true)
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sortCode;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    @NotBlank(message = "租户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tenantId;


}
