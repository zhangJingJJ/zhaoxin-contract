package com.ruoyi.template.domain.vo;

import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TemplateClauseContractVo {

    /**
     * 条款类型id
     */
    private String claustTypeId;

    /**
     * 条款类型
     */
    @ApiModelProperty("条款类型")
    private String claustTypeName;

    /**
     * 合同类型code
     */
    private String claustTypeCode;

    /**
     * 分类条款数据
     */
    @ApiModelProperty("条款类型")
    private List<TemplateClauseInfo> clauseInfoList = new ArrayList<>();

}
