package com.ruoyi.contract.model;

import java.util.List;

import lombok.Data;

@Data
public class ContractDetailSealNotesModel {

    /**
     * 签约主体id
     */
    private String signingSubjectId;
    /**
     * 签约主体名称
     */
    private String signingSubjectName;
    /**
     * 签约主体下的印章明细
     */
    private List<ContractUseSealNotesModel> sealList;

}