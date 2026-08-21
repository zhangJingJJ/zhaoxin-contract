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

package com.ruoyi.conf.domain;

import java.util.Date;

import javax.validation.constraints.Size;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 签约主体对象 t_signing_subject
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_signing_subject")
public class TSigningSubject extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 签约主体编号
     */
    private String signingSubjectCode;
    /**
     * 签约主体名称
     */
    private String signingSubjectName;
    /**
     * 企业经营状态
     */
    private String businessStatus;
    /**
     * 统一社会信用代码
     */
    private String uscc;
    /**
     * 删除标记位
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;

    private String status = "0";

    private String legalPersonName;

    private String legalPersonIdCard;

    /**
     * 营业期限开始时间
     */
    private Date businessStartDate;
    /**
     * 营业期限结束时间
     */
    private Date businessEndDate;
    /**
     * 是否长期 = 0； = 1长期
     */
    private Integer forever = 0;
    /**
     * 注册资本
     */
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
    @Size(min = 0, max = 4000, message = "银行信息过多，请不要填写过多的银行信息")
    private String bankJson;
    /**
     * 联系人信息 数组[] 包括姓名、称呼、部门、岗位、联系方式、邮箱 [{name：”张三“,caller: "先生",depart: "财务部",position: "岗位",tel: "13698989898",email:
     * "sss@qq.com"}]
     */
    @Size(min = 0, max = 4000, message = "联系人信息过多，请不要填写过多的联系人")
    private String contacts;
}
