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

package com.ruoyi.contract.domain.bo;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同归档文档业务对象 contract_archives_file
 *
 * @author zhaoxinms
 * @date 2022-08-26
 */

@Data
@ApiModel("合同批量归档对象")
public class ContractBatchArchiveBo {

    /**
     * 档案id
     */
    @ApiModelProperty(value = "档案id")
    private String archiveId;
    
    @ApiModelProperty(value = "生效时间范围")
    private List<Long> effectiveTimeRange;
    
    /**
     * 合同所属部门
     */
    @ApiModelProperty(value = "合同所属部门")
    private String drafterDepartId;
    
    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    private List<String> contractTypeArray;

    /**
     * 合同类型
     */
    @ApiModelProperty(value = "合同类型", required = true)
    private String contractType;
    
    /**
     * 合同批量归档使用的合同id
     */
    @ApiModelProperty(value = "合同批量归档使用的合同id", required = true)
    private List<String> archiveContractIds;

}
