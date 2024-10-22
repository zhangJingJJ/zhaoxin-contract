package com.ruoyi.notify.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;



/**
 * 消息通知视图对象 notify_template
 *
 * @author fanhuibin
 * @date 2022-07-22
 */
@Data
@ApiModel("消息通知视图对象")
@ExcelIgnoreUnannotated
public class NotifyTemplateVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 模板标题
     */
    @ExcelProperty(value = "模板标题")
    @ApiModelProperty("模板标题")
    private String templateName;

    /**
     * 模板CODE
     */
    @ExcelProperty(value = "模板CODE")
    @ApiModelProperty("模板CODE")
    private String templateCode;

    /**
     * 模板类型：1短信 2邮件 3微信
     */
    @ExcelProperty(value = "模板类型：1短信 2邮件 3微信")
    @ApiModelProperty("模板类型：1短信 2邮件 3微信")
    private String templateType;

    /**
     * 模板内容
     */
    @ExcelProperty(value = "模板内容")
    @ApiModelProperty("模板内容")
    private String templateContent;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     * 消息对应的链接
     */
    private String openPage;
}
