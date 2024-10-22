package com.ruoyi.contract.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 资质申请记录导出vo
 */
@Data
@NoArgsConstructor
public class ContractCertificateNotesExportVo {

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
     * 资质申请人名称
     */
    @ExcelProperty(value = "申请人")
    private String applicantName;

    /**
     * 申请类型 0 合同资质 1 变更资质
     */
    // @ExcelProperty(value = "申请类型", converter = ExcelDictConvert.class)
    // @ExcelDictFormat(dictType = "apply_type")
    // private String applyType;

    /**
     * 变更类型（用印类型为变更用印时使用）
     */
    @ExcelProperty(value = "变更状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "contract_change_type")
    private String changeType;

    /**
     * 资质签署状态 1 待签署 2 确认签署 3 拒绝签署
     */
    @ExcelProperty(value = "确认状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CERTIFICATE_STATUS")
    private String certificateSignStatus;

    /**
     * 资质申请拒绝签署原因
     */
    @ExcelProperty(value = "拒绝原因")
    private String certificateSignRefuseReason;

    /**
     * 用印时间
     */
    @ExcelProperty(value = "确认时间")
    private Date certificateUseTime;

}
