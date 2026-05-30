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

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同节点日志对象 contract_point_log
 *
 * @author zhaoxinms
 * @date 2023-10-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("contract_point_log")
public class ContractPointLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;
    /**
     * 合同id
     */
    private String contractId;
    /**
     * 节点
     */
    private String point;
    /**
     * 节点描述
     */
    private String pointDescribe;
    /**
     * 业务基本数据
     */
    private String businessJson;
    /**
     * 0 未删除 2 已删除
     */
    @TableLogic
    private String delFlag;
    /**
     * 备注
     */
    private String remark;

    /**
     * 合同名称
     */
    private String contractName;
    /**
     * 创建人名称
     */
    private String createByName;
    /**
     * 创建人id
     */
    private String createById;
    /**
     * 合同编号
     */
    private String contractCode;

}
