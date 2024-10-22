package com.ruoyi.coordinate.domain.bo;

import lombok.Data;

@Data
public class ContractCollabInfoBo {

    private Long id;
    /**
     * 所属合同编号
     */
    private String contractId;
    /**
     * 所属文件编号
     */
    private String fileId;
    /**
     * 类型 1提醒 2求助
     */
    private Integer type;
    /**
     * 原文位置
     */
    private String position;
    /**
     * 原文内容
     */
    private String content;
    /**
     * 书写的内容
     */
    private String remarks;
    /**
     * 0未审查（默认） 1 已审查
     */
    private Integer status = 0;
    /**
     * 已经选择的审查人JSON，冗余 [{"id":"1629646797666590721","name":"赵六","parentId":"dept1629646060672851969"}]
     */
    private String checkers;

}
