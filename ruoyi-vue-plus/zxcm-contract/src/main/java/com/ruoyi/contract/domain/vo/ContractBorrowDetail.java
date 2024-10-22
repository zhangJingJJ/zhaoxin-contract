package com.ruoyi.contract.domain.vo;

import lombok.Data;

@Data
public class ContractBorrowDetail extends ContractBorrowVo {

    private String borrowerDepartName;

    private String borrowerPhone;

    private String borrowerSecretLevel;

    private String partnersNames;

    private String subjectNames;

}
