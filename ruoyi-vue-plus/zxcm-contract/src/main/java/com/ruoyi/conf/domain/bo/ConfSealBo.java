package com.ruoyi.conf.domain.bo;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import cn.hutool.json.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同印章业务对象 conf_seal
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同印章业务对象")
public class ConfSealBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 印章形态
     */
    @ApiModelProperty(value = "印章形态", required = true)
    @NotBlank(message = "印章形态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealForm = "1";

    /**
     * 签约主体id
     */
    @ApiModelProperty(value = "签约主体id", required = true)
    @NotBlank(message = "签约主体id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signingSubjectId;

    /**
     * 签约主体名称
     */
    @ApiModelProperty(value = "签约主体名称", required = true)
    @NotBlank(message = "签约主体名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signingSubjectName;

    /**
     * 印章类型
     */
    @ApiModelProperty(value = "印章类型", required = true)
    @NotBlank(message = "印章类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealType;

    /**
     * 印章名称
     */
    @ApiModelProperty(value = "印章名称", required = true)
    @NotBlank(message = "印章名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealName;

    /**
     * 盖章人id
     */
    @ApiModelProperty(value = "盖章人id", required = true)
    @NotBlank(message = "盖章人id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String stampedById;

    /**
     * 盖章人名称
     */
    // @ApiModelProperty(value = "盖章人名称", required = true)
    // @NotBlank(message = "盖章人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String stampedByName;

    private JSONArray stampedByNameArray;

    private String stampedByIdPath;

    /**
     * 保管部门id
     */
    @ApiModelProperty(value = "保管部门id", required = true)
    @NotBlank(message = "保管部门id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String custodyDepartmentId;

    /**
     * 保管部门名称
     */
    @ApiModelProperty(value = "保管部门名称", required = true)
    @NotBlank(message = "保管部门名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String custodyDepartmentName;

    /**
     * 印章状态
     */
    @ApiModelProperty(value = "印章状态", required = true)
    @NotBlank(message = "印章状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sealStatus;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;

    /**
     * 租户id
     */
    @ApiModelProperty(value = "租户id", required = true)
    private String tenantId;

}
