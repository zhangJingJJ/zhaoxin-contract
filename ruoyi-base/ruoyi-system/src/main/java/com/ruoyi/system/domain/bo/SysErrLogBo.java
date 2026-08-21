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


/**
 * 错误日志业务对象 sys_err_log
 *
 * @author ruoyi
 * @date 2023-06-21
 */

@Data
@ApiModel("错误日志业务对象")
public class SysErrLogBo {

    /**
     * 日志id
     */
    @ApiModelProperty(value = "日志id", required = true)
    @NotNull(message = "日志id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 类名称
     */
    @ApiModelProperty(value = "类名称", required = true)
    @NotBlank(message = "类名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String className;

    /**
     * 方法名称
     */
    @ApiModelProperty(value = "方法名称", required = true)
    @NotBlank(message = "方法名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String methodName;

    /**
     * 异常类型
     */
    @ApiModelProperty(value = "异常类型", required = true)
    @NotBlank(message = "异常类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String exceptionName;

    /**
     * 错误信息
     */
    @ApiModelProperty(value = "错误信息", required = true)
    @NotBlank(message = "错误信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String errMsg;

    /**
     * 异常堆栈信息
     */
    @ApiModelProperty(value = "异常堆栈信息", required = true)
    @NotBlank(message = "异常堆栈信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String stackTrace;

    private Date createTime;


}
