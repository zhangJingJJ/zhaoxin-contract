package com.ruoyi.conf.domain.vo;

import lombok.Data;

@Data
public class ContractCounterpartContactsVo {
    /**
     * 相对方名
     */
    private String name;
    /**
     * 电话
     */
    private String tel;
    /**
     * 邮件
     */
    private String email;
    /**
     * 备注
     */
    private String remarks;
    
    /**
     * 地址
     */
    private String address;
}
