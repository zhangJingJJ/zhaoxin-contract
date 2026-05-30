/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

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
 * @author zhaoxinms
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
