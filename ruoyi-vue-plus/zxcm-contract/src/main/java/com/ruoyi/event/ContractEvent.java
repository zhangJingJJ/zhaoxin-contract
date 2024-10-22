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
