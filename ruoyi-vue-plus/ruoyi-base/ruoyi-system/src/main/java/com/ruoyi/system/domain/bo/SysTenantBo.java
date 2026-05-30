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
 * 租户管理业务对象 sys_tenant
 *
 * @author ruoyi
 * @date 2022-03-20
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("租户管理业务对象")
public class SysTenantBo extends BaseEntity {

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人", required = true)
    @NotBlank(message = "联系人不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contact;

    /**
     * 账号
     */
    @ApiModelProperty(value = "租户管理员账号", required = true)
    @NotBlank(message = "租户管理员账号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String managerName;

    /**
     * 租户名称
     */
    @ApiModelProperty(value = "租户名称", required = true)
    @NotBlank(message = "租户名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String name;

    /**
     * 租户编号
     */
    @ApiModelProperty(value = "租户编号", required = true)
    private String tenantId;

    /**
     * 租户主键
     */
    @ApiModelProperty(value = "租户主键")
    private String id;

}
