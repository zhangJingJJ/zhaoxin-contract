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

package com.ruoyi.template.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 模板附件视图对象 template_attachment
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */
@Data
@ApiModel("模板附件视图对象")
@ExcelIgnoreUnannotated
public class TemplateAttachmentVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 模板id
     */
    @ExcelProperty(value = "模板id")
    @ApiModelProperty("模板id")
    private String templateId;

    /**
     * 文件id
     */
    @ApiModelProperty("文件id")
    private Long fileId;
    /**
     * 正文格式 0 格式合同 1 非格式合同
     */
    @ExcelProperty(value = "附件格式")
    @ApiModelProperty("附件格式 0 格式合同 1 非格式合同")
    private String attachmentFileFormat;

    /**
     * 附件名称
     */
    @ExcelProperty(value = "附件名称")
    @ApiModelProperty("附件名称")
    private String attachmentFileName;

    /**
     * 附件名称
     */
    @ExcelProperty(value = "附件路径")
    @ApiModelProperty(value = "附件路径")
    private String attachmentFilePath;

    /**
     * 创建者
     */
    @ExcelProperty(value = "创建者")
    @ApiModelProperty(value = "创建者")
    private String createBy;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    @ApiModelProperty(value = "更新者")
    private String updateBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;
}
