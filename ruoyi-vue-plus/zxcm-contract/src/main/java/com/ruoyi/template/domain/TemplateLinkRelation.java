package com.ruoyi.template.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板关联对象 template_link_relation
 *
 * @author xiaolei
 * @date 2022-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_link_relation")
public class TemplateLinkRelation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 主模板id
     */
    private String parentId;
    /**
     * 子模板id
     */
    private String childId;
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

}
