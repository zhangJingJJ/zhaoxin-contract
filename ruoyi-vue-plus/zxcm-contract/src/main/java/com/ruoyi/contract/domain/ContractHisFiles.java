package com.ruoyi.contract.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同历史文件对象 contract_his_files
 *
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_his_files")
public class ContractHisFiles extends BaseEntity {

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
    private String mainFileName;
    private String fileGroupsVersion;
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
