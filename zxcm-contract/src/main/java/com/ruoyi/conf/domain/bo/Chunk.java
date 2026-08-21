/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.conf.domain.bo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class Chunk implements Serializable {
    /**
     * 当前文件块，从1开始
     */
    @Schema(description = "当前文件块")
    private Integer chunkNumber;
    /**
     * 分块大小
     */
    @Schema(description = "分块大小")
    private Long chunkSize;
    /**
     * 当前分块大小
     */
    @Schema(description = "当前分块大小")
    private Long currentChunkSize;
    /**
     * 总大小
     */
    @Schema(description = "总大小")
    private Long totalSize;
    /**
     * 文件标识
     */
    @Schema(description = "文件标识")
    private String identifier;
    /**
     * 文件名
     */
    @Schema(description = "文件名")
    private String fileName;
    /**
     * 相对路径
     */
    @Schema(description = "相对路径")
    private String relativePath;
    /**
     * 总块数
     */
    @Schema(description = "总块数")
    private Integer totalChunks;
    /**
     * 文件类型
     */
    @Schema(description = "文件类型")
    private String type;

    private String extension;

    private String fileType;

    private String parentId;
    
    private String uniqueIdentifier;
}
