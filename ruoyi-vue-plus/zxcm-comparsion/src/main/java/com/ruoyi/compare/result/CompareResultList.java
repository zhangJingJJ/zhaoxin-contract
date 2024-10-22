package com.ruoyi.compare.result;
import java.util.ArrayList;
import java.util.List;

import org.apache.pdfbox.text.TextPosition;

import com.ruoyi.compare.DiffUtil;

import lombok.Data;

@Data
public class CompareResultList {
    List<CompareResultGroup> groups = new ArrayList<CompareResultGroup>();
}
