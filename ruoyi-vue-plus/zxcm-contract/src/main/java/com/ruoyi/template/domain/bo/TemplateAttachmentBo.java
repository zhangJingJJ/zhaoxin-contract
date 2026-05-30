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

package com.ruoyi.template.domain.bo;

import javax.validation.constraints.NotBlank;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板附件业务对象 template_attachment
 *
 * @author zhaoxinms
 * @date 2022-08-18
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("模板附件业务对象")
public class TemplateAttachmentBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 模板id
     */
    @ApiModelProperty(value = "模板id", required = true)
    @NotBlank(message = "模板id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String templateId;

    /**
     * 正文格式 0 格式合同 1 非格式合同
     */
    @ApiModelProperty(value = "附件格式", required = true)
    @NotBlank(message = "附件格式 0 格式合同 1 非格式合同不能为空", groups = {AddGroup.class, EditGroup.class})
    private String attachmentFileFormat;

    /**
     * 附件名称
     */
    @ApiModelProperty(value = "附件名称", required = true)
    @NotBlank(message = "附件名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String attachmentFileName;

    /**
     * 附件名称
     */
    @ApiModelProperty(value = "附件路径", required = true)
    @NotBlank(message = "附件路径不能为空", groups = {AddGroup.class, EditGroup.class})
    private String attachmentFilePath;

    /**
     * 文件id
     */
    @ApiModelProperty(value = "文件id", required = true)
    @NotBlank(message = "文件id不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fileId;
}
