package com.ruoyi.report.domain.bo;

import java.util.List;

import lombok.Data;

/**
 * 签约人信息
 */
@Data
public class ContractDraftDetailSign {
    /**
     * 主体
     */
    private List<TSigningSubjectExBo> sfs;
    /**
     * 相对方列表
     */
    private List<TContractCounterpartExBo> cfs;
}
