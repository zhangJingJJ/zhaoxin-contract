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

package com.ruoyi.conf.domain.vo.document;

import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DocumentListVO {
    @Schema(description = "主键id")
    private String id;
    @Schema(description = "文件夹名称")
    private String fullName;
    @Schema(description = "文档分类(0-文件夹，1-文件)")
    private Integer type;
    @Schema(description = "创建日期")
    private Date createTime;
    @Schema(description = "是否分享")
    private Integer isShare;
    @Schema(description = "大小")
    private String fileSize;
    @Schema(description = "父级Id")
    private String parentId;
    @Schema(description = "后缀名")
    private String fileExtension;
    @Schema(description = "文档下载地址")
    private String uploaderUrl;
    @Schema(description = "文件路径")
    private String filePath;
    @Schema(description = "是否支持预览")
    private String isPreview;
}
