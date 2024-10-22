package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用印记录导出vo
 */
@Data
@NoArgsConstructor
public class ContractSaelNotesExportVo {

    private static final long serialVersionUID = 1L;

    /**
     * 合同名称
     */
    @ExcelProperty(value = "合同名称")
    private String contractName;

    /**
     * 合同编号
     */
    @ExcelProperty(value = "合同编号")
    private String contractCode;

    /**
     * 签约主体名称
     */
    @ExcelProperty(value = "签约主体名称")
    private String signingSubjectName;

    /**
     * 相对方
     */
    @ExcelProperty(value = "相对方名称")
    private String partnerNames;

    /**
     * 用印申请人名称
     */
    @ExcelProperty(value = "申请人")
    private String applicantName;

    /**
     * 申请类型 0 合同用印 1 变更用印
     */
    @ExcelProperty(value = "申请类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "apply_type")
    private String applyType;

    /**
     * 印章类型名称
     */
    @ExcelProperty(value = "用印类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SEAL_TYPE")
    private String sealTypeName;

    /**
     * 变更类型（用印类型为变更用印时使用）
     */
    @ExcelProperty(value = "变更状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "contract_change_type")
    private String changeType;

    /**
     * 盖章人
     */
    @ExcelProperty(value = "盖章人")
    private String sealStampedName;

    /**
     * 印章签署状态 1 待签署 2 确认签署 3 拒绝签署
     */
    @ExcelProperty(value = "是否签署", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONTRACT_SEAL_STATUS")
    private String sealSignStatus;

    /**
     * 印章拒绝签署原因
     */
    @ExcelProperty(value = "拒绝原因")
    private String sealSignRefuseReason;

    /**
     * 用印时间
     */
    @ExcelProperty(value = "用印时间")
    private Date sealUseTime;

}
