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

package com.ruoyi.event;

import org.springframework.context.ApplicationEvent;

import lombok.Data;

@Data
public class ContractEvent extends ApplicationEvent {
    /**
     * 事件类型
     */
    private ContractEventEnum contractEventType;
    /**
     * 事件关联的合同
     */
    private String contractId;
    /**
     * 事件json
     */
    private String businessJson;

    private static final long serialVersionUID = 1L;
    
    /**
     * 通用构造方法
     * @param source
     * @param contractId
     * @param eventType
     */
    public ContractEvent(Object source, String contractId, ContractEventEnum eventType) {
        super(source);
        this.contractEventType = eventType;
        this.contractId = contractId;
    }

    /**
     * 带扩展json的构造方法，用于传递额外参数
     * @param source
     * @param contractId
     * @param eventType
     * @param businessJson
     */
    public ContractEvent(Object source, String contractId, ContractEventEnum eventType, String businessJson) {
        super(source);
        this.contractEventType = eventType;
        this.contractId = contractId;
    }
}
