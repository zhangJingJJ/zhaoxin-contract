package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;


/**
 * 错误日志对象 sys_err_log
 *
 * @author ruoyi
 * @date 2023-06-21
 */
@Data
@TableName("sys_err_log")
public class SysErrLog  {

    private static final long serialVersionUID=1L;

    /**
     * 日志id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 类名称
     */
    private String className;
    /**
     * 方法名称
     */
    private String methodName;
    /**
     * 异常类型
     */
    private String exceptionName;
    /**
     * 错误信息
     */
    private String errMsg;
    /**
     * 异常堆栈信息
     */
    private String stackTrace;

    private Date createTime;

}
