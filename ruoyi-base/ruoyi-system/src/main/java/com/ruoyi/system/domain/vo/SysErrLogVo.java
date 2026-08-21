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
 * 错误日志视图对象 sys_err_log
 *
 * @author ruoyi
 * @date 2023-06-21
 */
@Data
@ApiModel("错误日志视图对象")
@ExcelIgnoreUnannotated
public class SysErrLogVo {

    private static final long serialVersionUID = 1L;

    /**
     * 日志id
     */
    @ExcelProperty(value = "日志id")
    @ApiModelProperty("日志id")
    private Long id;

    /**
     * 类名称
     */
    @ExcelProperty(value = "类名称")
    @ApiModelProperty("类名称")
    private String className;

    /**
     * 方法名称
     */
    @ExcelProperty(value = "方法名称")
    @ApiModelProperty("方法名称")
    private String methodName;

    /**
     * 异常类型
     */
    @ExcelProperty(value = "异常类型")
    @ApiModelProperty("异常类型")
    private String exceptionName;

    /**
     * 错误信息
     */
    @ExcelProperty(value = "错误信息")
    @ApiModelProperty("错误信息")
    private String errMsg;

    /**
     * 异常堆栈信息
     */
    @ExcelProperty(value = "异常堆栈信息")
    @ApiModelProperty("异常堆栈信息")
    private String stackTrace;


}
