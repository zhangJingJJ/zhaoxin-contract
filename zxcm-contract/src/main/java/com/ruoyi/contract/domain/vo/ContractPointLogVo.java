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

package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同节点日志视图对象 contract_point_log
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
@Data
@ApiModel("合同节点日志视图对象")
@ExcelIgnoreUnannotated
public class ContractPointLogVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 节点
     */
    @ExcelProperty(value = "节点")
    @ApiModelProperty("节点")
    private String point;

    /**
     * 节点描述
     */
    @ExcelProperty(value = "节点描述")
    @ApiModelProperty("节点描述")
    private String pointDescribe;

    /**
     * 业务基本数据
     */
    @ExcelProperty(value = "业务基本数据")
    @ApiModelProperty("业务基本数据")
    private String businessJson;

    /**
     * 创建者
     */
    @ExcelProperty(value = "创建者")
    @ApiModelProperty("创建者")
    private String createBy;

    /**
     * 创建日期
     */
    @ExcelProperty(value = "创建日期")
    @ApiModelProperty("创建日期")
    private Date createTime;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    @ApiModelProperty("更新者")
    private String updateBy;

    /**
     * 更新日期
     */
    @ExcelProperty(value = "更新日期")
    @ApiModelProperty("更新日期")
    private Date updateTime;

    /**
     * 创建人名称
     */
    private String createByName;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同编号
     */
    private String contractCode;

}
