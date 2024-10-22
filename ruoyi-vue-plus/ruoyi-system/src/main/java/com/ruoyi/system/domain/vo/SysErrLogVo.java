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
