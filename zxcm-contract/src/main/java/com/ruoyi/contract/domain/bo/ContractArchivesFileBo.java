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

package com.ruoyi.contract.domain.bo;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 合同归档文档业务对象 contract_archives_file
 *
 * @author zhaoxinms
 * @date 2022-08-26
 */

@Data
@ApiModel("合同归档文档业务对象")
public class ContractArchivesFileBo {

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键", required = true)
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 对应合同ID
     */
    @ApiModelProperty(value = "对应合同ID", required = true)
    @NotBlank(message = "对应合同ID不能为空", groups = {AddGroup.class, EditGroup.class})
    private String contractDraftId;

    /**
     * 归档类型：1合同文件或者 2履约凭证
     */
    @ApiModelProperty(value = "归档类型：1合同文件或者 2履约凭证", required = true)
    @NotBlank(message = "归档类型：1合同文件或者 2履约凭证不能为空", groups = {AddGroup.class})
    private String contractFileType;

    /**
     * 合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票
     */
    @ApiModelProperty(value = "合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票", required = true)
    @NotBlank(message = "合同文件小类型： 1合同附件/2合同正文/3付款凭证/4发票/6其他附件/8其他；履约凭证：3付款凭证/4发票/6收款凭证/8发票不能为空",
        groups = {AddGroup.class})
    private String contractArchiveType;

    /**
     * 文件ID
     */
    @ApiModelProperty(value = "文件ID", required = true)
    @NotNull(message = "文件ID不能为空", groups = {AddGroup.class})
    private Long fileId;

    /**
     * 归档状态:1待归档/2已归档
     */
    @ApiModelProperty(value = "归档状态:1待归档/2已归档", required = true)
    @NotBlank(message = "归档状态:1待归档/2已归档不能为空", groups = {})
    private String status;

    /**
     * 租户
     */
    @ApiModelProperty(value = "租户", required = true)
    @NotBlank(message = "租户不能为空", groups = {EditGroup.class})
    private String tenantId;

    /**
     * 文件名
     */
    @ApiModelProperty(value = "文件名", required = true)
    @NotBlank(message = "文件名不能为空", groups = {AddGroup.class})
    private String fileName;

    /**
     * 上传用户id
     */
    @ApiModelProperty(value = "上传用户id", required = true)
    @NotNull(message = "上传用户id不能为空", groups = {})
    private Long uploadUserId;

    /**
     * 上传用户名
     */
    @ApiModelProperty(value = "上传用户名", required = true)
    @NotBlank(message = "上传用户名不能为空", groups = {})
    private String uploadUserName;

    /**
     * 归档时间
     */
    @ApiModelProperty(value = "归档时间", required = true)
    @NotNull(message = "归档时间不能为空", groups = {})
    private Date archiveTime;

    /**
     * 归档人
     */
    @ApiModelProperty(value = "归档人", required = true)
    @NotNull(message = "归档人不能为空", groups = {})
    private Long archiveUserId;

    /**
     * 其他的ID，包括DraftFile 和Message
     */
    private String otherId;

}
