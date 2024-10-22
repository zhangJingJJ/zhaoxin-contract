package com.ruoyi.conf.domain.bo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;

@Data
public class ConfDocumentBo extends BaseEntity {

    /**
     * id
     */
    @TableId(value = "id")
    private String id;

    private String keyword;
    /**
     * 文档父级
     */
    private String parentId;

    /**
     * 文档分类
     */
    private Integer type;

    /**
     * 文件名称
     */
    private String fullName;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 文件大小
     */
    private String fileSize;

    /**
     * 文件后缀
     */
    private String fileExtension;
    
    /**
     * 启用状态
     */
    private String enabledMark;
}
