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

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 相对方导出vo
 */
@Data
@NoArgsConstructor
public class ContractCounterpartExportVo {

    private static final long serialVersionUID = 1L;

    /**
     * 相对方名称
     */
    @ExcelProperty(value = "相对方名称")
    private String contractCounterpartName;

    // @ExcelProperty(value = "相对方编号")
    // private String contractCounterpartCode;

    /**
     * 申请类型 0 合同资质 1 变更资质
     */
    @ExcelProperty(value = "申请类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "apply_type")
    private String applyType;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    private String uscc;

    /**
     * 经营状态
     */
    @ExcelProperty(value = "经营状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "business_status")
    private String businessStatus;

    /**
     * 法人姓名
     */
    @ExcelProperty(value = "法人姓名", converter = ExcelDictConvert.class)
    private String legalPersonName;
    /**
     * 法人身份证
     */
    @ExcelProperty(value = "法人身份证号", converter = ExcelDictConvert.class)
    private String legalPersonIdCard;
    /**
     * 企业类型
     */
    @ExcelProperty(value = "相对方类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "partner_type")
    private String companyType;
    /**
     * 相对方负责人
     */
    private String contractCounterpartHead;

    /**
     * 营业期限开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "注册开始时间", converter = ExcelDictConvert.class)
    private Date businessStartDate;
    /**
     * 营业期限结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "注册结束时间", converter = ExcelDictConvert.class)
    private Date businessEndDate;
    /**
     * 营业范围
     */
    @ExcelProperty(value = "营业范围", converter = ExcelDictConvert.class)
    private String businessScope;
    /**
     * 长期
     */
    @ExcelProperty(value = "长期", converter = ExcelDictConvert.class)
    private Integer forever;

}
