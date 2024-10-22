package com.ruoyi.conf.domain;

import java.sql.Timestamp;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

/**
 * 工作交接对象 work_handover
 *
 * @author xiaolei
 * @date 2022-09-14
 */
@Data
@TableName("work_handover")
public class WorkHandover implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 关联的合同
     */
    private String contractId;
    /**
     * 交接发起人
     */
    private Long fromUserId;
    /**
     * 接收人
     */
    private Long toUserId;
    /**
     * 发起人姓名
     */
    private String fromUserName;
    /**
     * 发起人部门-冗余字段
     */
    private String fromUserDepart;
    /**
     * 接收人姓名
     */
    private String toUserName;
    /**
     * 接收人部门
     */
    private String toUserDepart;
    /**
     * 关联的任务ID
     */
    private Long taskId;
    /**
     * 关联的名称-冗余
     */
    private String taskName;
    /**
     * 原因
     */
    private String reason;
    /**
     * 移交身份：合同拟稿人，合同负责人
     */
    private String handoverRole;
    /**
     * 创建时间
     */
    private Timestamp createTime = new Timestamp(System.currentTimeMillis());

    /**
     * 租户id
     */
    private String tenantId;
}
