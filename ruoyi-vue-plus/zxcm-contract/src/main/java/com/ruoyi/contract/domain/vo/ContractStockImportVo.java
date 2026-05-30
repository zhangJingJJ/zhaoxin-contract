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

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 存量合同视图对象
 */
@Data
@NoArgsConstructor
public class ContractStockImportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 合同名称
     */
    @ExcelProperty(value = "合同名称")
    private String contractName;

    /**
     * 合同类型名称
     */
    @ExcelProperty(value = "合同类型名称")
    private String contractTypeName;

    /**
     * 合同状态
     */
    @ExcelProperty(value = "合同状态")
    private String contractStatus;
    /**
     * 合同编号
     */
    @ExcelProperty(value = "合同编号")
    private String contractCode;

    /**
     * 合同负责人名称
     */
    @ExcelProperty(value = "合同负责人名称")
    private String contractChargeName;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "签约主体名称（多个以、分割）")
    private String subjectNames;
    /**
     * 相对方名称
     */
    @ExcelProperty(value = "相对方名称（多个以、分割）")
    private String partnerNames;
    /**
     * 盖章顺序
     */
    @ExcelProperty(value = "盖章顺序（我方先盖章 或 他方先盖章）", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_STAMP_ORDER")
    private String stampOrder;
    /**
     * 印章类型
     */
    @ExcelProperty(value = "印章类型（多个以、分割）")
    private String stampType;

    /**
     * 收支类型
     */
    @ExcelProperty(value = "收支类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_IN_OUT_CASH")
    private String inouttype;

    /**
     * 发票类型
     */
    @ExcelProperty(value = "开票类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "INVOICE_TYPE")
    private String invoiceType;
    /**
     * 合同金额（含税）
     */
    @ExcelProperty(value = "合同金额（含税）")
    private String amount;
    /**
     * 币种
     */
    @ExcelProperty(value = "币种", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_CURRENCY")
    private String currency;
    /**
     * 合同金额（不含税）
     */
    @ExcelProperty(value = "合同金额（不含税）")
    private BigDecimal excludeTaxAmount;
    /**
     * 税率
     */
    @ExcelProperty(value = "税率")
    private String tax;
    /**
     * 增值税税额
     */
    @ExcelProperty(value = "增值税额")
    private BigDecimal taxAmount;
    /**
     * 生效时间
     */
    @ExcelProperty(value = "生效时间")
    private Date effectiveTime;
    /**
     * 截止时间
     */
    @ExcelProperty(value = "截止时间")
    private Date endTime;

    /**
     * 是否为公司模板
     */
    @ExcelProperty(value = "是否为公司模板", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SYS_YES_NO")
    private String isTemplate;
    /**
     * 账期
     */
    @ExcelProperty(value = "账期")
    private String moneyPeriod;
    // /**
    // * 是否续约
    // */
    // @ExcelProperty(value = "是否续约", converter = ExcelDictConvert.class)
    // @ExcelDictFormat(dictType = "SYS_YES_NO")
    // private String renewal;
    // /**
    // * 续约条款
    // */
    // @ExcelProperty(value = "续约条款")
    // private String renewalText;

    /**
     * 合同正文位置
     */
    @ExcelProperty(value = "合同正文名")
    private String mainFilePath;

    /**
     * 合同附件位置
     */
    @ExcelProperty(value = "合同附件名（多个以;分割）")
    private String annexFilePath;
    /**
     * 合同档案编号
     */
    @ExcelProperty(value = "合同档案")
    private String archives;

    @ExcelProperty(value = "甲方（多个以、分割）")
    private String jia;

    @ExcelProperty(value = "乙方（多个以、分割）")
    private String yi;

    @ExcelProperty(value = "丙方（多个以、分割）")
    private String bing;

    @ExcelProperty(value = "丁方（多个以、分割）")
    private String ding;

    @ExcelProperty(value = "项目名")
    private String projectName;

    @ExcelProperty(value = "合同摘要")
    private String remarks;

    @ExcelProperty(value = "截止时间类型")
    private String endTimeType;
}
