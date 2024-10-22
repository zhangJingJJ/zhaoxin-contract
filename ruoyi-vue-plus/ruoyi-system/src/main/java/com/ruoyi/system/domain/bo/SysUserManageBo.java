package com.ruoyi.system.domain.bo;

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
 * 用户数据管辖功能业务对象 sys_user_manage
 *
 * @author yueyang
 * @date 2024-06-22
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("用户数据管辖功能业务对象")
public class SysUserManageBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 管理用户
     */
    @ApiModelProperty(value = "管理用户", required = true)
    @NotBlank(message = "管理用户不能为空", groups = { AddGroup.class, EditGroup.class })
    private String managerUser;

    /**
     * 被管理用户
     */
    @ApiModelProperty(value = "被管理用户", required = true)
    @NotBlank(message = "被管理用户不能为空", groups = { AddGroup.class, EditGroup.class })
    private String managedUsers;

    /**
     * 说明
     */
    @ApiModelProperty(value = "说明", required = true)
    @NotBlank(message = "说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;
    
    /**
     * 管理员人名
     */
    private String managerUserName;
    
    /**
     * 被管理员人名
     */
    private String managedUserName;
    
}
