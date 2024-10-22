package com.ruoyi.conf.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;

@Data
@TableName("conf_document")
public class ConfDocument extends BaseEntity {

    /**
     * id
     */
    @TableId(value = "id")
    private String id;
    /**
     * 文档父级
     */
    @TableField("PARENT_ID")
    private String parentId;

    /**
     * 文档分类
     */
    @TableField("TYPE")
    private Integer type;

    /**
     * 文件名称
     */
    @TableField("FULL_NAME")
    private String fullName;

    /**
     * 文件路径
     */
    @TableField("FILE_PATH")
    private String filePath;

    /**
     * 文件大小
     */
    @TableField("FILE_SIZE")
    private String fileSize;

    /**
     * 文件后缀
     */
    @TableField("FILE_EXTENSION")
    private String fileExtension;

    /**
     * 阅读数量
     */
    @TableField("READ_COUNT")
    private Integer readCount;

    /**
     * 是否共享
     */
    @TableField("IS_SHARE")
    private Integer isShare;

    /**
     * 共享时间
     */
    @TableField("SHARE_TIME")
    private Date shareTime;

    /**
     * 文档下载地址
     */
    @TableField("UPLOAD_URL")
    private String uploaderUrl;

    @TableField("ENABLED_MARK")
    private String enabledMark;
}
