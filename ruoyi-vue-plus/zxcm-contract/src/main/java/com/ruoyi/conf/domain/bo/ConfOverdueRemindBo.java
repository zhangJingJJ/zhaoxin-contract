package com.ruoyi.conf.domain.bo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 超期提醒业务对象 conf_overdue_remind
 *
 * @author xiaolei
 * @date 2022-07-24
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("超期提醒业务对象")
public class ConfOverdueRemindBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 任务类型
     */
    @ApiModelProperty(value = "任务类型", required = true)
    @NotNull(message = "任务类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long taskType;

    /**
     * 提醒规则
     */
    @ApiModelProperty(value = "提醒规则", required = true)
    @NotBlank(message = "提醒规则不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remindRule;

    /**
     * 高级第一个类型
     */
    @ApiModelProperty(value = "高级第一个类型", required = true)
    @NotBlank(message = "高级第一个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String highFirstType;

    /**
     * 高级第一个天数
     */
    @ApiModelProperty(value = "高级第一个天数", required = true)
    @NotNull(message = "高级第一个天数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer highFirstDay;

    /**
     * 高级第二个类型
     */
    @ApiModelProperty(value = "高级第二个类型", required = true)
    @NotBlank(message = "高级第二个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String highSecondType;

    /**
     * 高级第二个天
     */
    @ApiModelProperty(value = "高级第二个天", required = true)
    @NotNull(message = "高级第二个天不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer highSecondDay;

    /**
     * 中间第一个类型
     */
    @ApiModelProperty(value = "中间第一个类型", required = true)
    @NotBlank(message = "中间第一个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String middleFirstType;

    /**
     * 中间第一个天数
     */
    @ApiModelProperty(value = "中间第一个天数", required = true)
    @NotNull(message = "中间第一个天数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer middleFirstDay;

    /**
     * 中间第二个类型
     */
    @ApiModelProperty(value = "中间第二个类型", required = true)
    @NotBlank(message = "中间第二个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String middleSecondType;

    /**
     * 中间第二个天数
     */
    @ApiModelProperty(value = "中间第二个天数", required = true)
    @NotNull(message = "中间第二个天数不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer middleSecondDay;

    /**
     * 低第一个类型
     */
    @ApiModelProperty(value = "低第一个类型", required = true)
    @NotBlank(message = "低第一个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String lowFirstType;

    /**
     * 低第一个天
     */
    @ApiModelProperty(value = "低第一个天", required = true)
    @NotNull(message = "低第一个天不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer lowFirstDay;

    /**
     * 低第二个类型
     */
    @ApiModelProperty(value = "低第二个类型", required = true)
    @NotBlank(message = "低第二个类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String lowSecondType;

    /**
     * 低第二个天
     */
    @ApiModelProperty(value = "低第二个天", required = true)
    @NotNull(message = "低第二个天不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer lowSecodeDay;

}
