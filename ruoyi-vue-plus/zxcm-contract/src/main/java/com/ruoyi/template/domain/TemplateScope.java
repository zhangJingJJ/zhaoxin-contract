package com.ruoyi.template.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同模板使用范围对象 template_scope
 *
 * @author xiaolei
 * @date 2022-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_scope")
public class TemplateScope extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 模板id
     */
    private String templateId;
    /**
     * 适用部门
     */
    private String deptId;

    /**
     * 适用用户
     */
    private String userId;

    /**
     * name
     */
    private String name;
    /**
     * 用户名
     */
    private String nickName;
    /**
     * 部门名
     */
    private String deptName;
    /**
     * 适用类型 0 部门 1人员
     */
    private String scopeType;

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
