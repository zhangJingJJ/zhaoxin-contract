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

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

/**
 * 合同归档文档对象 contract_archives_file
 *
 * @author zhaoxinms
 * @date 2022-08-26
 */
@Data
@TableName("contract_archives_file")
public class ContractArchivesFile implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 对应合同ID
     */
    private String contractDraftId;
    /**
     * 归档类型：1合同文件或者 2履约凭证
     */
    private String contractFileType;
    /**
     * 合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票
     */
    private String contractArchiveType;
    /**
     * 文件ID
     */
    private Long fileId;
    /**
     * 归档状态:1待归档/2已归档
     */
    private String status;
    /**
     * 租户
     */
    private String tenantId;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 上传人
     */
    private Long uploadUserId;
    /**
     * 上传人名
     */
    private String uploadUserName;
    /**
     * 归档时间
     */
    private Date archiveTime;
    /**
     * 归档用户
     */
    private Long archiveUserId;
    /**
     * 其他的ID，包括DraftFile 和Message
     */
    private String otherId;

}
