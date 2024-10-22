package com.ruoyi.conf.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 超期提醒对象 conf_overdue_remind
 *
 * @author xiaolei
 * @date 2022-07-24
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_overdue_remind")
public class ConfOverdueRemind extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 任务类型
     */
    private Long taskType;
    /**
     * 提醒规则
     */
    private String remindRule;
    /**
     * 高级第一个类型
     */
    private String highFirstType;
    /**
     * 高级第一个天数
     */
    private Integer highFirstDay;
    /**
     * 高级第二个类型
     */
    private String highSecondType;
    /**
     * 高级第二个天
     */
    private Integer highSecondDay;
    /**
     * 中间第一个类型
     */
    private String middleFirstType;
    /**
     * 中间第一个天数
     */
    private Integer middleFirstDay;
    /**
     * 中间第二个类型
     */
    private String middleSecondType;
    /**
     * 中间第二个天数
     */
    private Integer middleSecondDay;
    /**
     * 低第一个类型
     */
    private String lowFirstType;
    /**
     * 低第一个天
     */
    private Integer lowFirstDay;
    /**
     * 低第二个类型
     */
    private String lowSecondType;
    /**
     * 低第二个天
     */
    private Integer lowSecodeDay;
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
