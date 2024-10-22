package com.ruoyi.system.domain.vo;

import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;

/**
 * 岗位信息
 *
 */
@Data
public class SysPositionVo extends BaseEntity {
    /**
     * 岗位主键
     */
    private String id;

    /**
     * 岗位名称
     */
    private String fullName;
    
    /**
     * 流程编码
     */
    private String flowCode;

    /**
     * 岗位编码
     */
    private String enCode;

    /**
     * 岗位类型
     */
    private String type;

    /**
     * 扩展属性
     */
    private String propertyJson;

    /**
     * 描述
     */
    private String description;

    /**
     * 排序码
     */
    private Long sortCode;

    /**
     * 有效标志
     */
    private Integer enabledMark;

    /**
     * 机构主键
     */
    private String organizeId;
    
    private String organizeName;
    
    /**
     * 备注
     */
    private String remark;
}
