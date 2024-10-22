package com.ruoyi.conf.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * 相对方视图对象 t_contract_counterpart
 *
 * @author xiaolei
 * @date 2022-07-18
 */
@Data
@ApiModel("相对方视图对象")
@ExcelIgnoreUnannotated
public class TContractCounterpartImportVo {

    private static final long serialVersionUID = 1L;

    /**
     * 相对方名称
     */
    @ExcelProperty(value = "相对方名称")
    private String contractCounterpartName;
    //
    // @ExcelProperty(value = "相对方编号")
    // private String contractCounterpartCode;

    /**
     * 统一社会信用代码
     */
    @ExcelProperty(value = "统一社会信用代码")
    private String uscc;

    /**
     * 企业类型
     */
    @ExcelProperty(value = "相对方类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "PARTNER_TYPE")
    private String companyType;

    /**
     * 注册资本
     */
    @ExcelProperty(value = "注册资本")
    private String registeredCapital;

    /**
     * 注册地址
     */
    @ExcelProperty(value = "注册地址")
    private String address;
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
     * 经营状态
     */
    @ExcelProperty(value = "经营状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "business_status")
    private String businessStatus;
    /**
     * 营业期限开始时间
     */
    @ExcelProperty(value = "营业期限开始时间")
    private String businessStartDate;
    /**
     * 营业期限结束时间
     */
    @ExcelProperty(value = "营业期限结束时间")
    private String businessEndDate;

    /**
     * 是否永久：1长期，0非长期
     */
    @ExcelProperty(value = "是否永久：1长期，0非长期")
    private Integer forever;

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
     * 可用状态 0可用 1不可用
     */
    @ExcelProperty(value = "可用状态")
    private Integer status;

    /**
     * 营业范围
     */
    @ExcelProperty(value = "营业范围")
    private String businessScope;
    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remarks;
}
