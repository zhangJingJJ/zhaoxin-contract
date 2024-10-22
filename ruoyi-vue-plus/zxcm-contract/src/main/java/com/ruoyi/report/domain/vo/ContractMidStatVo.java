package com.ruoyi.report.domain.vo;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class ContractMidStatVo {

    private List<NameCountInfo> inCountList = new ArrayList<>();

    private List<NameAmountInfo> inAmountList = new ArrayList<>();

    private List<NameAmountInfo> inRealAmountList = new ArrayList<>();

    private List<NameCountInfo> outCountList = new ArrayList<>();

    private List<NameAmountInfo> outAmountList = new ArrayList<>();

    private List<NameAmountInfo> outRealAmountList = new ArrayList<>();
}
