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
import java.util.List;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同模板视图对象 template_contract
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@Data
@ApiModel("合同模板视图对象")
@ExcelIgnoreUnannotated
public class TemplateContractVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 模板名称
     */
    @ExcelProperty(value = "模板名称")
    @ApiModelProperty("模板名称")
    private String templateName;

    /**
     * 模板编号
     */
    @ExcelProperty(value = "模板编号")
    @ApiModelProperty("模板编号")
    private String templateCode;

    /**
     * 适用合同类型
     */
    @ExcelProperty(value = "适用合同类型")
    @ApiModelProperty("适用合同类型")
    private String contractType;

    /**
     * 合同类型
     */
    private List<String> contractTypeArray;

    /**
     * 合同类型名
     */
    private String contractTypeName;
    /**
     * 是否为关联模板
     */
    @ApiModelProperty("是否为关联模板")
    private String linkTemplateType;

    /**
     * 是否为关联模板
     */
    @ExcelProperty(value = "关联模板名称")
    private String linkTemplateTypeName;
    /**
     * 合同状态 0 未发布 1 已发布 2 已停用
     */
    @ExcelProperty(value = "合同状态")
    @ApiModelProperty("合同状态 0 未发布 1 已发布 2 已停用")
    private String status;

    /**
     * 是否已发布 0 未发布 1 已发布
     */
    @ExcelProperty(value = "是否已发布")
    @ApiModelProperty("是否已发布 0 未发布 1 已发布")
    private String published;

    /**
     * 正文格式 0 格式合同 1 非格式合同
     */
    @ExcelProperty(value = "正文格式")
    @ApiModelProperty("正文格式 0 格式合同 1 非格式合同")
    private String mainFileFormat;

    /**
     * 模板正文id
     */
    @ExcelProperty(value = "模板正文id")
    @ApiModelProperty("模板正文id")
    private Long mainFileId;

    /**
     * 模板正文名称
     */
    @ExcelProperty(value = "模板正文名称")
    @ApiModelProperty("模板正文名称")
    private String mainFileName;

    /**
     * 模板正文路径
     */
    @ExcelProperty(value = "模板正文路径")
    @ApiModelProperty("模板正文路径")
    private String mainFilePath;

    /**
     * 创建人
     */
    @ExcelProperty(value = "创建人")
    @ApiModelProperty("创建人")
    private String createBy;
    
    /**
     * 创建人名
     */
    private String createNickName;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @ApiModelProperty("备注")
    private String remarks;

    /**
     *模板附件文件数组 
     */
    @ApiModelProperty(value = "模板附件文件数组")
    private List<TemplateAttachmentVo> attachmentsArray;

    /**
     * 人员使用范围
     */
    @ApiModelProperty(value = "人员使用范围")
    private List<TemplateScopeVo> scopeUserArray;
    /**
     * 部门使用范围
     */
    @ApiModelProperty(value = "部门使用范围")
    private List<TemplateScopeVo> scopeDeptArray;
    /**
     * 关联模板数组
     */
    @ApiModelProperty(value = "关联模板数组")
    private List<TemplateContractVo> linkTemplateArray;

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

    /**
     * 自定义表单JSON
     */
    @ExcelProperty(value = "自定义表单JSON")
    @ApiModelProperty("自定义表单JSON")
    private String json;

    /**
     * 附件列表
     */
    @ApiModelProperty("附件列表")
    private String fileGroup;

    /**
     * 版本号
     */
    private String version;

    /**
     * 草稿状态
     */
    private String draftStatus;
    /**
     * 发布时间
     */
    private Date publishTime;

    /**
     * 当使用审批流程的时候使用，流程Id
     */
    private String instanceId;
    /**
     * 流程定义Key
     */
    private String instanceDefKey;
}
