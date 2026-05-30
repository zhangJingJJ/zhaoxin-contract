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

package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同文件对象 contract_draft_files
 *
 * @author zhaoxinms
 * @date 2022-08-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_draft_files")
public class ContractDraftFiles extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 草拟合同id
     */
    private String contractDraftId;
    /**
     * 文件id
     */
    private String mainFileId;
    /**
     * 主文件名
     */
    private String mainFileName;
    /**
     * 文件组版本
     */
    private String fileGroupsVersion;
    /**
     * 文件组版本名
     */
    private String fileGroupsVersionName;
    /**
     * 协同人
     */
    private String contractCollaborators;
    /**
     * 协同状态
     */
    private String coordinationStatus;
    /**
     * 0 未删除 1 已删除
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
     * 文件组json
     */
    private String fileGroupsJson;
    /**
     * 合同文件类型
     */
    private String fileType;

}
