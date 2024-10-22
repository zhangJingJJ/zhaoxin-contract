package com.ruoyi.notify.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;
import java.util.List;



/**
 * 消息推送计划任务视图对象 notify_schedule
 *
 * @author ruoyi
 * @date 2023-06-20
 */
@Data
@ApiModel("消息推送计划任务视图对象")
@ExcelIgnoreUnannotated
public class NotifyScheduleVo {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    @ApiModelProperty("ID")
    private String id;

    /**
     * 业务类型，1表是合同到期
     */
    @ExcelProperty(value = "业务类型，1表是合同到期")
    @ApiModelProperty("业务类型，1表是合同到期")
    private String bizType;

    private String toUsers;
    
    private String toUsersName;

    /**
     * 消息模板code
     */
    @ExcelProperty(value = "消息模板code")
    @ApiModelProperty("消息模板code")
    private String templateCode;

    /**
     * 时间，比如是30天前，7天前等
     */
    @ExcelProperty(value = "时间，比如是30天前，7天前等")
    @ApiModelProperty("时间，比如是30天前，7天前等")
    private Long spanTime;

    private String remarks;
    private List<Date> range;
}
