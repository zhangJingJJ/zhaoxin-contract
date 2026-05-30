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
public class TSigningSubjectVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 签约主体编号
     */
    @ExcelProperty(value = "签约主体编号")
    @ApiModelProperty("签约主体编号")
    private String signingSubjectCode;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "签约主体名称")
    @ApiModelProperty("签约主体名称")
    private String signingSubjectName;

    /**
     * 企业经营状态
     */
    @ExcelProperty(value = "企业经营状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "business_status")
    @ApiModelProperty("企业经营状态")
    private String businessStatus;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    @ApiModelProperty("统一社会信用代码")
    private String uscc;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    @ExcelProperty(value = "可用状态")
    @ApiModelProperty(value = "可用状态")
    private String status;

    private Boolean disabled;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "法人姓名")
    private String legalPersonName;

    @ApiModelProperty(value = "法人身份证号")
    private String legalPersonIdCard;

    private String registeredCapital;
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
     * 地址
     */
    private String address;

    /**
     * 银行账号 数组[]，包含所属银行、开户行、账号 [{bankName:"中国银行",bankDeposit: "中国银行复兴路支行"cardNo: "122992929292"}]
     */
    private String bankJson;
    /**
     * 联系人信息 数组[] 包括姓名、称呼、部门、岗位、联系方式、邮箱 [{name：”张三“,caller: "先生",depart: "财务部",position: "岗位",tel: "13698989898",email:
     * "sss@qq.com"}]
     *
     */
    private String contacts;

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
     * 是否长期 = 0； = 1长期
     */
    private Integer forever = 0;
}
