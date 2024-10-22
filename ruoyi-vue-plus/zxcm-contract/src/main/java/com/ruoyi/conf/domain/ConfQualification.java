package com.ruoyi.conf.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModelProperty;

/**
 * 资质信息对象 conf_qualification
 *
 * @author ruoyi
 * @date 2024-06-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_qualification")
public class ConfQualification extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 资质名称
     */
    private String qualificationName;
    /**
     * 公司id
     */
    private String companyId;
    /**
     * 资质管理员
     */
    private String qualificationManagerId;
    /**
     * 资质文件
     */
    private String qualificationFiles;
    /**
     * 可用状态 0 可用 1 不可用
     */
    private String status;
    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 公司名称
     */
    private String signingSubjectName;
    /**
     * 资质管理员名称
     */
    private String headName;


}
