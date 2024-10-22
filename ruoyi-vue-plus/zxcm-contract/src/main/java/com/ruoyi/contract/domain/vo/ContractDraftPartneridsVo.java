package com.ruoyi.contract.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同相对方视图对象 contract_draft_partnerids
 *
 * @author xiaolei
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
