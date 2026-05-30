/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.template.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板合同要素对象 template_element
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_element")
public class TemplateElement extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同要素名称-word书签名称
     */
    private String elementName;
    /**
     * 合同要素类型 0 字段库 1 条款库 2签约方
     */
    private String elementType;
    /**
     * 字段库和条款库对应的对象的ID<br>
     * 签约方对应的字典中的value
     */
    private String objectCode;

    /**
     * 字段名和条款名 签约方库字段
     */
    private String objectName;
    /**
     * 签约方才有 甲1、乙2 丙3 丁 4； 默认是0
     */
    private String objectType;
    /**
     * 模板id
     */
    private String templateId;
    /**
     * 文档中contentControlId
     */
    private String docId;
    /**
     * word中选择的内容
     */
    private String content;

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
