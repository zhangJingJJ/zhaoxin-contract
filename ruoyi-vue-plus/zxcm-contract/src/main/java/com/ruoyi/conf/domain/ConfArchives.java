package com.ruoyi.conf.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 档案管理对象 conf_archives
 *
 * @author 风轻云淡
 * @date 2022-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_archives")
public class ConfArchives extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 档案名称
     */
    private String archivesName;
    /**
     * 档案年份
     */
    private Date archivesYear;
    /**
     * 档案编号
     */
    private String archivesCode;
    /**
     * 档案密级
     */
    private String archivesClassified;
    /**
     * 档案存放地点
     */
    private String archivesStorageLocation;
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

}
