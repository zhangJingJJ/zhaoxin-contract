package com.ruoyi.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


/**
 * 租户管理视图对象 sys_tenant
 *
 * @author ruoyi
 * @date 2022-03-20
 */
@Data
@ApiModel("租户管理视图对象")
@ExcelIgnoreUnannotated
public class SysTenantVo {

    private static final long serialVersionUID = 1L;

    /**
     * 租户名称
     */
    @ApiModelProperty("租户主键")
    private Long id;

    /**
     * 租户编号
     */
    @ApiModelProperty("租户编号")
    @ExcelProperty(value = "租户编号")
    private String tenantId;

    /**
     * 租户名称
     */
    @ExcelProperty(value = "租户名称")
    @ApiModelProperty("租户名称")
    private String name;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @ApiModelProperty("联系人")
    private String contact;

    /**
     * 租户管理员账号
     */
    @ExcelProperty(value = "租户管理员账号")
    @ApiModelProperty("租户管理员账号")
    private String managerName;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remark;

    /**
     * 租户管理员ID
     */
    private Long userId;
}
