package com.ruoyi.sync.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;



/**
 * 第三方账号视图对象 sync_account
 *
 * @author xiaolei
 * @date 2024-06-11
 */
@Data
@ApiModel("第三方账号视图对象")
@ExcelIgnoreUnannotated
public class SyncAccountVo {

    private static final long serialVersionUID = 1L;

    /**
     * 自然主键
     */
    @ExcelProperty(value = "自然主键")
    @ApiModelProperty("自然主键")
    private String id;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @ApiModelProperty("用户id")
    private String userId;

    /**
     * 第三方类型
     */
    @ExcelProperty(value = "第三方类型")
    @ApiModelProperty("第三方类型")
    private String thirdType;

    /**
     * 第三方账号id
     */
    @ExcelProperty(value = "第三方账号id")
    @ApiModelProperty("第三方账号id")
    private String thirdId;

    /**
     * 第三方账号名
     */
    @ExcelProperty(value = "第三方账号名")
    @ApiModelProperty("第三方账号名")
    private String thirdName;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    @ApiModelProperty("排序")
    private Long sortCode;
}
