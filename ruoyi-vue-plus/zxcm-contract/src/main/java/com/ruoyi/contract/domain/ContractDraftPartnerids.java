package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

/**
 * 合同相对方对象 contract_draft_partnerids
 *
 * @author xiaolei
 * @date 2023-06-29
 */
@Data
@TableName("contract_draft_partnerids")
public class ContractDraftPartnerids {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 合同主表id
     */
    private String contractDraftId;
    /**
     * 相对方id
     */
    private String partnerId;

}
