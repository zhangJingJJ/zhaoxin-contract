package com.ruoyi.form.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 子表管理对象 form_table_field
 *
 * @author fanhuibin
 * @date 2022-07-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("form_table_field")
public class FormTableField extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 表头名称
     */
    private String name;
    /**
     * 表头ID
     */
    private String keyId;
    /**
     * 类型
     */
    private String type;
    /**
     * 字段的设置
     */
    private String json;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 父id
     */
    private Long fieldId;

}
