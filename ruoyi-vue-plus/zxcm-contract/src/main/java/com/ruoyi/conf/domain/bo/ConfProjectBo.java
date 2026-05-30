/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.conf.domain.bo;

import java.util.List;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目管理业务对象 conf_project
 *
 * @author zhaoxinms
 * @date 2022-07-20
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("项目管理业务对象")
public class ConfProjectBo extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "id", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 项目名称
     */
    @ApiModelProperty(value = "项目名称", required = true)
    @NotBlank(message = "项目名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String projectName;

    // /**
    // * 项目类型
    // */
    // @ApiModelProperty(value = "项目类型", required = true)
    // @NotNull(message = "项目类型不能为空", groups = { AddGroup.class, EditGroup.class })
    // private Long projectType;

    /**
     * 项目编号
     */
    @ApiModelProperty(value = "项目编号", required = true)
    @NotBlank(message = "项目编号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String projectNumber;

    // /**
    // * 项目经理
    // */
    // @ApiModelProperty(value = "项目经理", required = true)
    // @NotBlank(message = "项目经理不能为空", groups = { AddGroup.class, EditGroup.class })
    // private String projectManager;
    //
    // /**
    // * 项目状态
    // */
    // @ApiModelProperty(value = "项目状态", required = true)
    // @NotBlank(message = "项目状态不能为空", groups = { AddGroup.class, EditGroup.class })
    // private String projectStatus;
    //
    // /**
    // * 项目预算
    // */
    // @ApiModelProperty(value = "项目预算", required = true)
    // @NotNull(message = "项目预算不能为空", groups = { AddGroup.class, EditGroup.class })
    // private BigDecimal projectBudget;
    // /**
    // * 项目类型
    // */
    // @ApiModelProperty(value = "项目预算币种", required = true)
    // @NotBlank(message = "项目预算币种不能为空", groups = { AddGroup.class, EditGroup.class })
    // private String projectMoneyType;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;
    
    /**
     * 业务归口
     */
    private String ywgk;
    /**
     * 业务类型
     */
    private String ywlx;
    /**
     * 行业类型
     */
    private String hylx;
    /**
     * 业务类型list
     */
    private List<String> ywlxArray;
    /**
     * 使用状态
     */
    private String status;
}
