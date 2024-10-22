package com.ruoyi.conf.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;



/**
 * 资质信息视图对象 conf_qualification
 *
 * @author ruoyi
 * @date 2024-06-13
 */
@Data
@ApiModel("资质信息视图对象")
@ExcelIgnoreUnannotated
public class ConfQualificationVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 资质名称
     */
    @ExcelProperty(value = "资质名称")
    @ApiModelProperty("资质名称")
    private String qualificationName;

    /**
     * 公司id
     */
    @ExcelProperty(value = "公司id")
    @ApiModelProperty("公司id")
    private String companyId;
    
    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    private String signingSubjectName;

    /**
     * 资质管理员
     */
    @ExcelProperty(value = "资质管理员")
    @ApiModelProperty("资质管理员")
    private String qualificationManagerId;
    
    /**
     * 资质管理员名称
     */
    @ExcelProperty(value = "资质管理员名称")
    private String headName;

    /**
     * 可用状态 0 可用 1 不可用
     */
    @ExcelProperty(value = "可用状态 0 可用 1 不可用")
    @ApiModelProperty("可用状态 0 可用 1 不可用")
    private String status;
    
    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;
    
    /**
     * 资质文件
     */
    @ApiModelProperty(value = "资质文件", required = true)
    private String qualificationFiles;
    
    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Date createTime;


}
