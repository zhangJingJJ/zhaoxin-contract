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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 签约主体业务对象 t_signing_subject
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("签约主体业务对象")
public class TSigningSubjectBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 签约主体编号
     */
    @ApiModelProperty(value = "签约主体编号", required = true)
    // @NotBlank(message = "签约主体编号不能为空", groups = { AddGroup.class, EditGroup.class
    // })
    private String signingSubjectCode;

    /**
     * 签约主体名称
     */
    @ApiModelProperty(value = "签约主体名称", required = true)
    @NotBlank(message = "签约主体名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signingSubjectName;

    /**
     * 企业经营状态
     */
    @ApiModelProperty(value = "企业经营状态")
    private String businessStatus;

    /**
     * 统一社会信用代码
     */
    @ApiModelProperty(value = "统一社会信用代码", required = true)
    @NotBlank(message = "统一社会信用代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String uscc;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remarks;

    @ApiModelProperty(value = "可用状态")
    private String status;

    @ApiModelProperty(value = "法人姓名")
    private String legalPersonName;

    @ApiModelProperty(value = "法人身份证号")
    private String legalPersonIdCard;

    @ApiModelProperty(value = "长期")
    private Integer forever;

    @ApiModelProperty(value = "地图名称")
    private String areaName;

    @ApiModelProperty(value = "地区编号")
    private String areaCode;

    @ApiModelProperty(value = "传真")
    private String fax;

    @ApiModelProperty(value = "电话")
    private String tel;

    /**
     * 联系人
     */
    @ApiModelProperty(value = "联系人")
    private String contacts;

    @ApiModelProperty(value = "银行信息")
    private String bankJson;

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
     * 注册资本
     */
    private String registeredCapital;
    /**
     * 地址
     */
    private String address;

}
