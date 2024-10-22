package com.ruoyi.contract.model;

import java.util.List;

import lombok.Data;

@Data
public class FulfilModel {
    private String contractId;
    private List<Node> node;
}