package com.ruoyi.conf.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 履约范例配置对象 conf_fulfil_template
 *
 * @author fanhuibin
 * @date 2022-07-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_fulfil_template")
public class ConfFulfilTemplate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 履约范例名
     */
    private String name;
    /**
     * 合同类型
     */
    private String contractType;
    private Long contractTypeId;
    /**
     * 0 未删除 1 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 模板配置
     */
    private String json;

}
