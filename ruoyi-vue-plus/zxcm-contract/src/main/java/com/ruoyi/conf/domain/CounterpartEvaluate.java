package com.ruoyi.conf.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("conf_counterpart_evaluate")
public class CounterpartEvaluate extends BaseEntity {

    /**
     * id
     */
    @ApiModelProperty(value = "主键")
    @TableId(value = "id")
    private String id;
    
    /**
     * 合同id
     */
    private String contractId;

    /**
     * 供应商ID
     */
    private String contractCounterpartId;

    /**
     * 供应商名
     */
    private String contractCounterpartName;
    /**
     * 经营状态
     */
    private String businessStatus;
    /**
     *  年份
     */
    private Integer year;

    /**
     * 合同时间
     */
    private Integer contractTime;

    /**
     * 响应速度
     */
    private BigDecimal speed;

    /**
     * 服务质量
     */
    private BigDecimal service;

    /**
     * 交付质量
     */
    private BigDecimal quality;
    /**
     * 总评分
     */
    private BigDecimal total;
    /**
     * 评价人ID
     */
    private String evalUserId;
    /**
     * 评价人姓名
     */
    private String evalUserName;
    /**
     * 评价时间
     */
    private Date evalTime;
    /**
     * 状态0 待评价 1已经评价
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;
    /**
     * num
     */
    private Integer num;

}
