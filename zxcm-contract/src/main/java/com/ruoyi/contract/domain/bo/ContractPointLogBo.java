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

package com.ruoyi.contract.domain.bo;

import java.util.List;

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
 * 合同节点日志业务对象 contract_point_log
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("合同节点日志业务对象")
public class ContractPointLogBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotNull(message = "主键不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long id;

    /**
     * 合同id
     */
    @ApiModelProperty(value = "合同id", required = true)
    @NotBlank(message = "合同id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractId;

    /**
     * 节点
     */
    @ApiModelProperty(value = "节点", required = true)
    @NotBlank(message = "节点不能为空", groups = {AddGroup.class, EditGroup.class})
    private String point;

    /**
     * 节点描述
     */
    @ApiModelProperty(value = "节点描述", required = true)
    @NotBlank(message = "节点描述不能为空", groups = {AddGroup.class, EditGroup.class})
    private List<String> pointDescribe;

    /**
     * 业务基本数据
     */
    @ApiModelProperty(value = "业务基本数据", required = true)
    @NotBlank(message = "业务基本数据不能为空", groups = {AddGroup.class, EditGroup.class})
    private String businessJson;

    /**
     * 0 未删除 2 已删除
     */
    @ApiModelProperty(value = "0 未删除 2 已删除", required = true)
    @NotBlank(message = "0 未删除 2 已删除不能为空", groups = {AddGroup.class, EditGroup.class})
    private String delFlag;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String remark;

    /**
     * 租户标识
     */
    @ApiModelProperty(value = "租户标识", required = true)
    @NotBlank(message = "租户标识不能为空", groups = {AddGroup.class})
    private String tenantId;

    /**
     * 创建人id
     */
    @ApiModelProperty(value = "创建人id", required = true)
    private String createById;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同编号
     */
    private String contractCode;
    /**
     * 创建人名称
     */
    private String createByName;

    /**
     * 操作时间
     */
    private String[] operateTime;

}
