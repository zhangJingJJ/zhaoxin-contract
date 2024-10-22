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
 * 用户数据管辖功能视图对象 sys_user_manage
 *
 * @author yueyang
 * @date 2024-06-22
 */
@Data
@ApiModel("用户数据管辖功能视图对象")
@ExcelIgnoreUnannotated
public class SysUserManageVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 管理用户
     */
    @ExcelProperty(value = "管理用户")
    @ApiModelProperty("管理用户")
    private String managerUser;

    /**
     * 被管理用户
     */
    @ExcelProperty(value = "被管理用户")
    @ApiModelProperty("被管理用户")
    private String managedUsers;

    /**
     * 说明
     */
    @ExcelProperty(value = "说明")
    @ApiModelProperty("说明")
    private String title;

    /**
     * 0 未删除 2 已删除
     */
    @ExcelProperty(value = "0 未删除 2 已删除")
    @ApiModelProperty("0 未删除 2 已删除")
    private String delFlag;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String REMARK;

    /**
     * 管理员人名
     */
    private String managerUserName;
    
    /**
     * 被管理员人名
     */
    private String managedUserName;
}
