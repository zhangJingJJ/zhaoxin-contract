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

package com.ruoyi.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


/**
 * 租户模块视图对象 sys_business_module
 *
 * @author zhaoxinms
 * @date 2022-03-21
 */
@Data
@ApiModel("租户模块视图对象")
@ExcelIgnoreUnannotated
public class SysBusinessModuleVo {

    private static final long serialVersionUID = 1L;

    /**
     * 模块ID
     */
    @ExcelProperty(value = "模块ID")
    @ApiModelProperty("模块ID")
    private Long id;

    /**
     * 模块名称
     */
    @ExcelProperty(value = "模块名称")
    @ApiModelProperty("模块名称")
    private String moduleName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remark;


    /**
     * 购买表的id
     */
    private Long tenantModuleId;
    /**
     * 模块购买结束时间
     */
    private Date endTime;
    /**
     * 开始时间
     */
    private Date beginTime;


}
