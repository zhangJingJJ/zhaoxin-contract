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

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.template.domain.vo.TemplateContractVo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 草稿箱业务对象 template_contract
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("草稿箱业务对象")
public class TemplateContractBo extends BaseEntity {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotBlank(message = "主键不能为空", groups = {EditGroup.class})
    private String id;

    /**
     * 模板名称
     */
    @ApiModelProperty(value = "模板名称", required = true)
    @NotBlank(message = "模板名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String templateName;

    /**
     * 模板编号
     */
    @ApiModelProperty(value = "模板编号", required = true)
    private String templateCode;

    /**
     * 关联模板名
     */
    private String linkTemplateName;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间范围检索
     */
    private String beginCreateTime;
    /**
     * 创建时间范围检索
     */
    private String endCreateTime;
    /**
     * 适用合同类型
     */
    @ApiModelProperty(value = "适用合同类型", required = true)
    @NotBlank(message = "适用合同类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractType;

    /**
     * 适用合同类型数组
     */
    @ApiModelProperty(value = "适用合同类型数组", required = true)
    private List<String> contractTypeArray;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", required = true)
    private String remarks;
    /**
     * 是否为关联模板
     */
    @ApiModelProperty(value = "是否为关联模板", required = true)
    @NotBlank(message = "是否为关联模板不能为空", groups = {AddGroup.class, EditGroup.class})
    private String linkTemplateType;
    /**
     * 主文件id，对应conf_file表
     */
    @ApiModelProperty(value = "模板正文id", required = true)
    private String mainFileId;
    /**
     * 模板正文名称
     */
    @ApiModelProperty(value = "模板正文名称", required = true)
    private String mainFileName;
    /**
     * 模板正文路径
     */
    @ApiModelProperty(value = "模板正文路径", required = true)
    @NotNull(message = "模板正文不能为空", groups = {AddGroup.class, EditGroup.class})
    private String mainFilePath;
    /**
     * 正文格式 0 格式合同 1 非格式合同
     */
    @ApiModelProperty(value = "正文格式 0 格式合同 1 非格式合同", required = true)
    @NotBlank(message = "正文格式不能为空", groups = {AddGroup.class, EditGroup.class})
    private String mainFileFormat;
    /**
     * 模板附件文件数组
     */
    @ApiModelProperty(value = "模板附件文件数组", required = true)
    private List<TemplateAttachmentBo> attachmentsArray;
    /**
     * 部门使用范围
     */
    @ApiModelProperty(value = "部门使用范围", required = true)
    private List<TemplateScopeBo> scopeDeptArray;
    /**
     * 人员使用范围
     */
    @ApiModelProperty(value = "人员使用范围", required = true)
    private List<TemplateScopeBo> scopeUserArray;
    /**
     * 关联模板数组
     */
    @ApiModelProperty(value = "关联模板数组", required = true)
    private List<TemplateContractVo> linkTemplateArray;

    /**
     * 合同状态 0 未发布 1 已发布 2 已停用
     */
    private String status;
    /**
     * 是否已发布 0 未发布 1 已发布
     */
    private String published;
    /**
     * 草稿状态
     */
    private String draftStatus;
    /**
     * 当前模板的版本号
     */
    private String version;
    /**
     * 当前版本是否显示
     */
    private String versionShow;
}
