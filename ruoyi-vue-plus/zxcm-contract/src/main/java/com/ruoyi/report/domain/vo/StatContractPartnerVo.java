package com.ruoyi.report.domain.vo;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class StatContractPartnerVo {

    private List<NameAmountInfo> outAmountList = new ArrayList<>();

    private List<NameAmountInfo> outRealAmountList = new ArrayList<>();

    private List<NameAmountInfo> outRetainAmountList = new ArrayList<>();
}
