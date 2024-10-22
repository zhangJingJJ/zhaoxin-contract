package com.ruoyi.notify.domain.bo;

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
 * 消息推送计划任务业务对象 notify_schedule
 *
 * @author ruoyi
 * @date 2023-06-20
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("消息推送计划任务业务对象")
public class NotifyScheduleBo extends BaseEntity {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID", required = true)
    @NotBlank(message = "ID不能为空", groups = { EditGroup.class })
    private String id;

    private String toUsers;

    /**
     * 业务类型，1表是合同到期
     */
    @ApiModelProperty(value = "业务类型，1表是合同到期", required = true)
    @NotBlank(message = "业务类型，1表是合同到期不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bizType;

    /**
     * 消息模板code
     */
    @ApiModelProperty(value = "消息模板code", required = true)
    @NotBlank(message = "消息模板code不能为空", groups = { AddGroup.class, EditGroup.class })
    private String templateCode;

    /**
     * 时间，比如是30天前，7天前等
     */
    @ApiModelProperty(value = "时间，比如是30天前，7天前等", required = true)
    @NotNull(message = "时间，比如是30天前，7天前等不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long spanTime;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;

    /**
     * 租户
     */
    @ApiModelProperty(value = "租户", required = true)
    private String tenantId;


}
