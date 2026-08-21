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

package com.ruoyi.template.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同模板对象 template_contract
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("template_contract")
public class TemplateContract extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 模板名称
     */
    private String templateName;
    /**
     * 模板编号
     */
    private String templateCode;
    /**
     * 适用合同类型
     */
    private String contractType;
    /**
     * 是否为关联模板
     */
    private String linkTemplateType;
    /**
     * 合同状态 0 未发布 1 已发布 2 已停用
     */
    private String status;
    /**
     * 是否已发布 0 未发布 1 已发布
     */
    private String published;
    /**
     * 主文件id
     */
    private Long mainFileId;
    /**
     * 正文格式 0 格式合同 1 非格式合同
     */
    private String mainFileFormat;
    /**
     * 模板正文名称
     */
    private String mainFileName;
    /**
     * 模板正文路径
     */
    private String mainFilePath;
    /**
     * 创建人部门id
     */
    private String createDeptId;
    /**
     * 删除标识
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 模板自定义表单json存储
     */
    private String json;

    /**
     * 文件组
     */
    private String fileGroup;

    /**
     * 当前模板的版本号
     */
    private String version;
    /**
     * 显示的版本号
     */
    private String versionShow;
    /**
     * 草稿状态
     */
    private String draftStatus; 
    /**
     * 发布时间
     */
    private Date publishTime; 
    /**
     * 流程id
     */
    private String instanceId; 
    /**
     * 流程定义
     */
    private String instanceDefKey;
}
