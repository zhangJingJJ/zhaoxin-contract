package com.ruoyi.template.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板条款类型对象 template_clause_type
 *
 * @author xiaolei
 * @date 2022-08-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_clause_type")
public class TemplateClauseType extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 条款类型名称
     */
    private String clauseTypeName;
    /**
     * 条款类型编号
     */
    private String clauseTypeCode;
    /**
     * 删除标识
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
     * 排序
     */
    private Integer sorting = 99;

}
