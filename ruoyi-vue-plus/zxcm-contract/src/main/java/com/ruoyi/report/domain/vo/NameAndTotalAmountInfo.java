package com.ruoyi.report.domain.vo;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NameAndTotalAmountInfo {

    private List<NameCountInfo> list = new ArrayList<>();

    private Integer total = 0;
}
