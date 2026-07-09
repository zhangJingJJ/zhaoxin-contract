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
 * 微信、钉钉用户同步视图对象 sync_user
 *
 * @author fanhuibin
 * @date 2024-04-17
 */
@Data
@ApiModel("微信、钉钉用户同步视图对象")
@ExcelIgnoreUnannotated
public class SyncUserVo {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @ApiModelProperty("id")
    private Long id;

    private String thirdType;

    /**
     * 数据类型(1:组织(公司与部门)，2:用户)
     */
    @ExcelProperty(value = "数据类型(1:组织(公司与部门)，2:用户)")
    @ApiModelProperty("数据类型(1:组织(公司与部门)，2:用户)")
    private Long dataType;

    /**
     * 系统对象ID
     */
    @ExcelProperty(value = "系统对象ID")
    @ApiModelProperty("系统对象ID")
    private String sysObjId;

    /**
     * 第三对象ID
     */
    @ExcelProperty(value = "第三对象ID")
    @ApiModelProperty("第三对象ID")
    private String thirdObjId;

    /**
     * 描述或说明
     */
    @ExcelProperty(value = "描述或说明")
    @ApiModelProperty("描述或说明")
    private String description;

    /**
     * 有效标志(0:未同步，1:同步成功，2:同步失败)
     */
    @ExcelProperty(value = "有效标志(0:未同步，1:同步成功，2:同步失败)")
    @ApiModelProperty("有效标志(0:未同步，1:同步成功，2:同步失败)")
    private Long enabledMark;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    @ApiModelProperty("排序")
    private Long sortCode;

    /**
     * 租户id
     */
    @ExcelProperty(value = "租户id")
    @ApiModelProperty("租户id")
    private String tenantId;


}
