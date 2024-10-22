package com.ruoyi.conf.domain.bo;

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
 * 资质信息业务对象 conf_qualification
 *
 * @author ruoyi
 * @date 2024-06-13
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("资质信息业务对象")
public class ConfQualificationBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 资质名称
     */
    @ApiModelProperty(value = "资质名称", required = true)
    @NotBlank(message = "资质名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String qualificationName;

    /**
     * 公司id
     */
    @ApiModelProperty(value = "公司id", required = true)
    @NotBlank(message = "公司id不能为空", groups = { AddGroup.class, EditGroup.class })
    private String companyId;

    /**
     * 资质管理员
     */
    @ApiModelProperty(value = "资质管理员", required = true)
    private String qualificationManagerId;

    /**
     * 资质文件
     */
    @ApiModelProperty(value = "资质文件", required = true)
    private String qualificationFiles;

    /**
     * 可用状态 0 可用 1 不可用
     */
    @ApiModelProperty(value = "可用状态 0 可用 1 不可用", required = true)
    private String status;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    private String tenantId;

    /**
     * 0 未删除 2 已删除
     */
    @ApiModelProperty(value = "0 未删除 2 已删除", required = true)
    private String delFlag;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;


}
