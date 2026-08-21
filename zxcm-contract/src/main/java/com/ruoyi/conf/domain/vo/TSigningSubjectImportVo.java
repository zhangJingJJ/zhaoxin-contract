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

package com.ruoyi.conf.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 签约主体视图对象 t_signing_subject
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */
@Data
@ApiModel("签约主体视图对象")
@ExcelIgnoreUnannotated
public class TSigningSubjectImportVo {

    private static final long serialVersionUID = 1L;

    /**
     * 签约主体编号
     */
    @ExcelProperty(value = "签约主体编号")
    @ApiModelProperty("主体编号")
    private String signingSubjectCode;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "主体名称")
    @ApiModelProperty("签约主体名称")
    private String signingSubjectName;

//    /**
//     * 企业经营状态
//     */
//    @ExcelProperty(value = "企业经营状态", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(dictType = "business_status")
//    @ApiModelProperty("企业经营状态")
//    private String businessStatus;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    @ApiModelProperty("统一社会信用代码")
    private String uscc;

    /**
     * 法人姓名
     */
    @ExcelProperty(value = "法人姓名")
    private String legalPersonName;
    /**
     * 法人身份证
     */
    @ExcelProperty(value = "法人身份证")
    private String legalPersonIdCard;
    /**
     * 注册资本
     */
    @ExcelProperty(value = "注册资本")
    private String registeredCapital;
    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    private String tel;
    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    private String fax;
    /**
     * 地区编号
     */
    @ExcelProperty(value = "地区编号")
    private String areaCode;
    /**
     * 地区名
     */
    @ExcelProperty(value = "地区名")
    private String areaName;
    /**
     * 注册地址
     */
    @ExcelProperty(value = "注册地址")
    private String address;


    /**
     * 营业期限开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "营业期限开始时间")
    private Date businessStartDate;
    /**
     * 营业期限结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "营业期限结束时间")
    private Date businessEndDate;
    /**
     * 是否永久：1长期，0非长期
     */
    @ExcelProperty(value = "是否永久：1长期，0非长期")
    private Integer forever = 0;
    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;
}
