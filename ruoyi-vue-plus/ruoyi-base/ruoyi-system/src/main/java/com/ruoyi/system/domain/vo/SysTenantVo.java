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

package com.ruoyi.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


/**
 * 租户管理视图对象 sys_tenant
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@Data
@ApiModel("租户管理视图对象")
@ExcelIgnoreUnannotated
public class SysTenantVo {

    private static final long serialVersionUID = 1L;

    /**
     * 租户名称
     */
    @ApiModelProperty("租户主键")
    private Long id;

    /**
     * 租户编号
     */
    @ApiModelProperty("租户编号")
    @ExcelProperty(value = "租户编号")
    private String tenantId;

    /**
     * 租户名称
     */
    @ExcelProperty(value = "租户名称")
    @ApiModelProperty("租户名称")
    private String name;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @ApiModelProperty("联系人")
    private String contact;

    /**
     * 租户管理员账号
     */
    @ExcelProperty(value = "租户管理员账号")
    @ApiModelProperty("租户管理员账号")
    private String managerName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 租户管理员ID
     */
    private Long userId;
}
