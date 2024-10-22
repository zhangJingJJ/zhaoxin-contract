package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 履约任务消息视图对象 contract_fulfil_task_message
 *
 * @author fanhuibin
 * @date 2022-08-18
 */
@Data
@ApiModel("履约任务消息视图对象")
@ExcelIgnoreUnannotated
public class ContractFulfilTaskMessageVo {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    @ApiModelProperty("ID")
    private Long id;

    /**
     * 名称
     */
    @ExcelProperty(value = "名称")
    @ApiModelProperty("名称")
    private String name;

    /**
     * 任务id
     */
    @ExcelProperty(value = "任务id")
    @ApiModelProperty("任务id")
    private Long taskId;

    /**
     * 消息
     */
    @ExcelProperty(value = "消息")
    @ApiModelProperty("消息")
    private String message;

    /**
     * 文件类型
     */
    @ExcelProperty(value = "文件类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "TASK_MESSAGE_FILE_TYPE")
    @ApiModelProperty("文件类型")
    private String fileType;

    /**
     * 文件id
     */
    @ExcelProperty(value = "文件id")
    @ApiModelProperty("文件id")
    private Long fileId;

    /**
     * 文件名
     */
    @ExcelProperty(value = "文件名")
    @ApiModelProperty("文件名")
    private String fileName;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "TASK_MESSAGE_TYPE")
    @ApiModelProperty("类型")
    private Long type;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    @ExcelProperty(value = "创建时间")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 草拟合同id
     */
    @ExcelProperty(value = "草拟合同id")
    @ApiModelProperty("草拟合同id")
    private String contractId;
    /**
     * 创建者
     */
    private String createBy;
}
