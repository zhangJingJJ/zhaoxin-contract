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
 * 相对方视图对象 t_contract_counterpart
 *
 * @author zhaoxinms
 * @date 2022-07-18
 */
@Data
@ApiModel("相对方视图对象")
@ExcelIgnoreUnannotated
public class TContractCounterpartVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 相对方名称
     */
    @ExcelProperty(value = "相对方名称")
    @ApiModelProperty("相对方名称")
    private String contractCounterpartName;

    /**
     * 相对方编号
     */
    @ExcelProperty(value = "相对方编号")
    @ApiModelProperty("相对方编号")
    private String contractCounterpartCode;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    @ApiModelProperty("统一社会信用代码")
    private String uscc;

    /**
     * 企业类型
     */
    @ExcelProperty(value = "企业类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "company_type")
    @ApiModelProperty("企业类型")
    private String companyType;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人")
    private String contacts;

    /**
     * 资质信息
     */
    @ApiModelProperty(value = "资质信息")
    private String attachments;

    /**
     * 银行信息
     */
    @ApiModelProperty(value = "银行信息")
    private String bankJson;

    /**
     * 注册资本
     */
    private String registeredCapital;

    /**
     * 注册地址
     */
    private String address;
    /**
     * 法人姓名
     */
    private String legalPersonName;
    /**
     * 法人身份证
     */
    private String legalPersonIdCard;
    /**
     * 经营状态
     */
    @ExcelProperty(value = "经营状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "business_status")
    @ApiModelProperty("经营状态")
    private String businessStatus;
    /**
     * 营业期限开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date businessStartDate;
    /**
     * 营业期限结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date businessEndDate;
    /**
     * 备注
     */
    private String remarks;

    /**
     * 电话
     */
    private String tel;
    /**
     * 传真
     */
    private String fax;
    /**
     * 地区编号
     */
    private String areaCode;
    /**
     * 地区名
     */
    private String areaName;
    /**
     * 可用状态 0可用 1不可用
     */
    private Integer status;
    /**
     * 是否永久
     */
    private Integer forever;

    /**
     * 合作次数
     */
    private Integer collTimes = 0;
    /**
     * 最后一次信用查询时间
     */
    private Date lastCredit;
    /**
     * 信用状态
     */
    private String creditStatus;

    /**
     * 相对方负责人
     */
    private String contractCounterpartHead;

    /**
     * 营业范围
     */
    private String businessScope;

    /**
     * 负责人名称
     */
    private String headName;

    /**
     * 相对方评分的平均分
     */
    private String averageScore;

    /**
     * 纠纷状态
     */
    private String disputeStatus;

    /**
     * 信用查询结果
     */
    private String tycResult;

    /**
     * 是否被拉黑
     */
    private String ban;

    /**
     * 拉黑原因
     */
    private String banReason;

    /**
     * 拉黑时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String banTime;
}
