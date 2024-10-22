package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户模块对象 sys_business_module
 *
 * @author pengju.liao
 * @date 2022-03-21
 */
@Data
@TableName("sys_business_module")
public class SysBusinessModule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 模块ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 模块名称
     */
    private String moduleName;
    /**
     * 备注
     */
    private String remark;
    /**
     * 删除标识（2:删除 0：正常）
     */
    @TableLogic
    private String delFlag;

}
