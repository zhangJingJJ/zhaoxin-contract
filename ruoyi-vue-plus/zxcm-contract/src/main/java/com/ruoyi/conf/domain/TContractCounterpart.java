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
import com.ruoyi.util.compare.Compare;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 相对方对象 t_contract_counterpart
 *
 * @author zhaoxinms
 * @date 2022-07-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_contract_counterpart")
public class TContractCounterpart extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 相对方名称
     */
    @Compare("相对方名称")
    private String contractCounterpartName;

    // /**
    // * 相对方编号
    // */
    // @Compare("相对方编码")
    // private String contractCounterpartCode;
    /**
     * 统一社会信用代码
     */
    @Compare("统一社会信用代码")
    private String uscc;
    /**
     * 经营状态
     */
    @Compare(value = "经营状态", dict = "BUSINESS_STATUS")
    private String businessStatus;
    /**
     * 法人姓名
     */
    @Compare("法人姓名")
    private String legalPersonName;
    /**
     * 法人身份证
     */
    @Compare("法人身份证")
    private String legalPersonIdCard;

    /**
     * 相对方类型
     */
    @Compare(value = "相对方类型", dict = "PARTNER_TYPE")
    private String companyType;

    /**
     * 注册日期开始时间
     */
    @Compare(value = "注册开始时间", dateFormat = "yyyy-MM-dd")
    private Date businessStartDate;
    /**
     * 注册日期结束时间
     */
    @Compare(value = "注册结束时间", dateFormat = "yyyy-MM-dd")
    private Date businessEndDate;
    /**
     * 是否长期 = 0； = 1长期
     */
    @Compare(value = "是否长期", dict = "FOREVER")
    private Integer forever = 0;
    /**
     * 注册资本
     */
    @Compare("注册资本")
    private String registeredCapital;
    /**
     * 电话
     */
    @Compare("电话")
    private String tel;
    /**
     * 传真
     */
    @Compare("传真")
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
     * 注册地址
     */
    @Compare("注册地址")
    private String address;
    /**
     * 联系人 [{name：”张三“,caller: "先生",depart: "财务部",position: "岗位",tel: "13698989898",email: "sss@qq.com"}]
     */
    @Size(min = 0, max = 4000, message = "联系人信息过多，请不要填写过多的联系人")
    @Compare(value = "联系人", showDetail = false)
    private String contacts;

    /**
     * 资质信息 [{"uid":"1629772356679385090","name":"示例资质文件.docx","from":"template","type":"0","url":"/profile/upload/contract/example.docx"}]
     */
    @Size(min = 0, max = 4000, message = "资质信息过多，请不要填写过多的资质信息")
    @Compare(value = "资质信息", showDetail = false)
    private String attachments;

    /**
     * 银行账号 数组[]，包含所属银行、开户行、账号 [{bankName:"中国银行",bankDeposit: "中国银行复兴路支行"cardNo: "122992929292"}]
     */
    @Size(min = 0, max = 4000, message = "银行信息过多，请不要填写过多的银行信息")
    @Compare(value = "银行账号", showDetail = false)
    private String bankJson;
    /**
     * 0 未删除 1 已删除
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
    /**
     * 可用状态 0可用 1不可用
     */
    @Compare("是否禁用")
    private Integer status = 1;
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
    // @Compare("相对方负责人")
    private String contractCounterpartHead;

    /**
     * 营业范围
     */
    @Compare("营业范围")
    private String businessScope;

    // 相对方评分的平均分
    private String averageScore;

    // 纠纷状态
    private String disputeStatus;

    // 信用查询结果
    private String tycResult;

    // 是否被拉黑
    private String ban;

    // 拉黑原因
    private String banReason;

    // 拉黑时间
    private Date banTime;
}
