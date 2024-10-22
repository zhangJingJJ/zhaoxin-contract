package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import lombok.Data;
import lombok.NoArgsConstructor;



/**
 * 资质申请记录视图对象 contract_qualification_apply_notes
 *
 * @author ruoyi
 * @date 2024-06-18
 */
@Data
@NoArgsConstructor
public class ContractQualificationApplyNotesExportVo {

    private static final long serialVersionUID = 1L;

//    /**
//     * 合同名称
//     */
//    @ExcelProperty(value = "合同名称")
//    private String contractName;
//    
//    /**
//     * 合同编号
//     */
//    @ExcelProperty(value = "合同编号")
//    private String contractCode;


    /**
     * 资质名称
     */
    @ExcelProperty(value = "资质名称")
    private String qualificationName;

    /**
     * 资质申请状态
     */
    @ExcelProperty(value = "资质申请状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "qua_apply_status")
    private String qualificationApplyStatus;

    /**
     * 资质申请类型 0 合同 1非合同
     */
    @ExcelProperty(value = "资质申请类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "qua_apply_type")
    private String qualificationApplyType;


    /**
     * 资质申请人名称
     */
    @ExcelProperty(value = "资质申请人名称")
    private String applyUserName;


    /**
     * 备注
     */
    @ExcelProperty(value = "申请原因")
    private String remarks;
    
    /**
     * 创建时间
     */
    @ExcelProperty(value = "申请时间")
    private Date createTime;
    /**
     * 审批通过时间
     */
    @ExcelProperty(value = "审批时间")
    private Date approvePassTime;
    /**
     * 预计归还时间
     */
    @ExcelProperty(value = "预计归还时间")
    private Date backPreTime;
    /**
     * 实际归还时间
     */
    @ExcelProperty(value = "实际归还时间")
    private Date backTime;
    /**
     * 资质拒绝申请原因
     */
    @ExcelProperty(value = "拒绝原因")
    private String qualificationRefuseReason;



}
