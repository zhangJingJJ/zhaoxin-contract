package com.ruoyi.conf.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同印章对象 conf_seal
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_seal")
public class ConfSeal extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 印章形态
     */
    private String sealForm;
    /**
     * 签约主体id
     */
    private String signingSubjectId;
    /**
     * 签约主体名称
     */
    private String signingSubjectName;
    /**
     * 印章类型
     */
    private String sealType;
    /**
     * 印章名称
     */
    private String sealName;
    /**
     * 盖章人id
     */
    private String stampedById;
    /**
     * 盖章人名称
     */
    private String stampedByName;
    /**
     * 保管部门id
     */
    private String custodyDepartmentId;
    /**
     * 保管部门名称
     */
    private String custodyDepartmentName;
    /**
     * 印章状态
     */
    private String sealStatus;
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

    private String stampedByIdPath;

}
