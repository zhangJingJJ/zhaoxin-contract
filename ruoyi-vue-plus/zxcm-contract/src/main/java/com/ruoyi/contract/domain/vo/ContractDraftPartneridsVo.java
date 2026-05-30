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

package com.ruoyi.contract.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同相对方视图对象 contract_draft_partnerids
 *
 * @author zhaoxinms
 * @date 2023-06-29
 */
@Data
@ApiModel("合同相对方视图对象")
@ExcelIgnoreUnannotated
public class ContractDraftPartneridsVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 合同主表id
     */
    @ExcelProperty(value = "合同主表id")
    @ApiModelProperty("合同主表id")
    private String contractDraftId;

    /**
     * 相对方id
     */
    @ExcelProperty(value = "相对方id")
    @ApiModelProperty("相对方id")
    private String partnerId;

}
