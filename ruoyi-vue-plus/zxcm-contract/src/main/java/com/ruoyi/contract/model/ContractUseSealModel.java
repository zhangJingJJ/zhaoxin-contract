package com.ruoyi.contract.model;

import java.util.List;

import com.ruoyi.conf.domain.vo.ConfSealVo;

import lombok.Data;

@Data
public class ContractUseSealModel {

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
    private List<ConfSealVo> sealList;

    /**
     * 签约主体下的资质申请明细
     */
    private List<ContractCertificateModel> certificateList;
}