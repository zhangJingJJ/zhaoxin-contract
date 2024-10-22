package com.ruoyi.coordinate.domain.bo;

import lombok.Data;

@Data
public class ContractCollabBo {

    /**
     * 对应的合同ID
     */
    private String contractId;
    /**
     * 发起协同描述
     */
    private String initRemark;
    /**
     * 退出协同描述
     */
    private String quitRemark;
    /**
     * 协同人 [{"id":"1629646797666590721","name":"赵六","parentId":"dept1629646060672851969"}]
     */
    private String contractCollaborators;

    private String exitRemark;
}
