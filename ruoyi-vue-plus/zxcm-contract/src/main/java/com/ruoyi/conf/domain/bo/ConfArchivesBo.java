package com.ruoyi.conf.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案管理业务对象 conf_archives
 *
 * @author 风轻云淡
 * @date 2022-07-19
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("档案管理业务对象")
public class ConfArchivesBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 档案名称
     */
    @ApiModelProperty(value = "档案名称", required = true)
    @NotBlank(message = "档案名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String archivesName;

    /**
     * 档案年份
     */
    @ApiModelProperty(value = "档案年份", required = true)
    @NotNull(message = "档案年份不能为空", groups = {AddGroup.class, EditGroup.class})
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date archivesYear;

    /**
     * 档案编号
     */
    @ApiModelProperty(value = "档案编号", required = true)
    private String archivesCode;

    /**
     * 档案密级
     */
    @ApiModelProperty(value = "档案密级", required = true)
    @NotBlank(message = "档案密级不能为空", groups = {AddGroup.class, EditGroup.class})
    private String archivesClassified;

    /**
     * 档案存放地点
     */
    @ApiModelProperty(value = "档案存放地点", required = true)
    private String archivesStorageLocation;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;

}
