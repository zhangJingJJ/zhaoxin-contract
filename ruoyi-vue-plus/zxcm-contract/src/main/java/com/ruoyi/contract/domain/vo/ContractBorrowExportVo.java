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

import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 合同借阅记录导出对象
 */
@Data
@NoArgsConstructor
public class ContractBorrowExportVo {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "合同名称")
    private String contractName;
    
    @ExcelProperty(value = "合同编号")
    private String contractCode;
    
    @ExcelProperty(value = "所属档案")
    private String contractArchivesName;
    
    @ExcelProperty(value = "借阅人")
    private String borrowUserName;
    
    @ExcelProperty(value = "借阅类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "BORROW_TYPE")
    private String borrowType;
    
    @ExcelProperty(value = "借阅时间")
    private Date borrowTime;
    
    @ExcelProperty(value = "应归还时间")
    private Date backPreTime;

    @ExcelProperty(value = "归还时间")
    private Date backTime;
    
    @ExcelProperty(value = "合同密级", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "SECRET_LEVEL")
    private String archivesSecretLevel;
    
    @ExcelProperty(value = "申请状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "BORROW_APPLY_STATUS")
    private String status;

    @ExcelProperty(value = "拒绝理由")
    private String refuseReason;


}
