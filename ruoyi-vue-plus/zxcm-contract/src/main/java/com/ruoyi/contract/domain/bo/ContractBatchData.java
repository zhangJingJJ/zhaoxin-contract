package com.ruoyi.contract.domain.bo;

import java.util.List;

import com.ruoyi.contract.model.ContractDraftFilesModel;

import lombok.Data;

@Data
public class ContractBatchData {
    private String contractName; //合同名
    private String relatedType; //关联类型
    private String relatedContractId;//关联合同id
    private String relatedContractCode; //关联合同编号
    private String relatedContractName; //关联合同名
    private List<ContractDraftFilesModel> selectedFiles; //合同文件
    private String amount;//合同金额
}
