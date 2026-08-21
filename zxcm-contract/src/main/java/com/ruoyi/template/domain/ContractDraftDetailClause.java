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

import java.util.List;
import java.util.Map;

import com.ruoyi.template.domain.bo.TemplateClauseBo;
import com.ruoyi.template.domain.vo.TemplateClauseInfo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 条款信息
 */
@Data
public class ContractDraftDetailClause {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键")
    private String id;

    /**
     * 条款类型名称
     */
    @ApiModelProperty(value = "条款类型名称")
    private String clauseTypeName;

    /**
     * 条款类型编号
     */
    @ApiModelProperty(value = "条款类型编号")
    private String clauseTypeCode;

    /**
     * 选中的条款
     */
    @ApiModelProperty(value = "选中的条款")
    private TemplateClauseBo select;

    /**
     * 条款选项
     */
    @ApiModelProperty(value = "条款选项")
    private List<TemplateClauseInfo> selectOptions;

    /**
     * 存储 input输入框里面的值，标识为 key:xx, value:xxx
     */
    @ApiModelProperty(value = "存储 input输入框里面的值，标识为 key:xx, value:xxx")
    private Map<String, String> values;
}
