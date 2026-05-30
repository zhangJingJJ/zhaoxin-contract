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

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 相对方业务对象 t_contract_counterpart
 *
 * @author zhaoxinms
 * @date 2022-07-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("相对方业务对象")
public class TContractCounterpartBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 相对方名称
     */
    @ApiModelProperty(value = "相对方名称", required = true)
    @NotBlank(message = "相对方名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractCounterpartName;

    // @ApiModelProperty(value = "相对方编号", required = true)
    // @NotBlank(message = "相对方编号不能为空", groups = { AddGroup.class, EditGroup.class })
    // private String contractCounterpartCode;

    /**
     * 统一社会信用代码
     */
    @ApiModelProperty(value = "统一社会信用代码", required = true)
    @NotBlank(message = "统一社会信用代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String uscc;

    /**
     * 企业类型
     */
    @ApiModelProperty(value = "企业类型")
    private String companyType;

    /**
     * 注册资本
     */
    @ApiModelProperty(value = "注册资本")
    private String registeredCapital;

    /**
     * 注册地址
     */
    @ApiModelProperty(value = "注册地址")
    private String address;

    /**
     * 法人姓名
     */
    @ApiModelProperty(value = "法人姓名")
    private String legalPersonName;

    /**
     * 法人身份证号
     */
    @ApiModelProperty(value = "法人身份证号")
    private String legalPersonIdCard;

    /**
     * 经营状态
     */
    @ApiModelProperty(value = "经营状态")
    private String businessStatus;

    /**
     * 营业期限开始时间
     */
    @ApiModelProperty(value = "营业期限开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date businessStartDate;

    /**
     * 营业期限结束时间
     */
    @ApiModelProperty(value = "营业期限结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date businessEndDate;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人")
    @Size(min = 0, max = 4000, message = "联系人信息过多，请不要填写过多的联系人")
    private String contacts;

    /**
     * 资质信息
     */
    @ApiModelProperty(value = "资质信息")
    @Length(max = 4000, message = "资质信息信息过多，请不要填写过多的资质信息")
    private String attachments;

    /**
     * 银行信息
     */
    @ApiModelProperty(value = "银行信息")
    @Length(max = 4000, message = "银行信息信息过多，请不要填写过多的银行信息")
    private String bankJson;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remarks;

    /**
     * 是否长期有效
     */
    @ApiModelProperty(value = "长期")
    private Integer forever;

    /**
     * 地区名
     */
    @ApiModelProperty(value = "地区名称")
    private String areaName;

    /**
     * 地区编号
     */
    @ApiModelProperty(value = "地区编号")
    private String areaCode;

    /**
     * 传真
     */
    @ApiModelProperty(value = "传真")
    private String fax;

    /**
     * 电话
     */
    @ApiModelProperty(value = "电话")
    private String tel;

    /**
     * 可用状态
     */
    @ApiModelProperty(value = "可用状态")
    private String status;

    /**
     * 相对方负责人
     */
    @ApiModelProperty(value = "负责人")
    private String contractCounterpartHead;

    /**
     * 营业范围
     */
    @ApiModelProperty(value = "营业范围")
    private String businessScope;

    /**
     * 是否已经拉黑
     */
    private String ban;
    /**
     * 纠纷状态
     */
    private String disputeStatus;
}
