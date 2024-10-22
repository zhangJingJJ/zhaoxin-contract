package com.ruoyi.conf.domain.vo.document;

import com.ruoyi.common.utils.treeutil.SumTree;

import lombok.Data;

@Data
public class DocumentFolderTreeModel extends SumTree {
    private String icon;
    private String fullName;
}
