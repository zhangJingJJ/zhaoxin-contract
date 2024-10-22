package com.ruoyi.event;

import org.springframework.context.ApplicationEvent;

import com.ruoyi.contract.domain.ContractAuditForm;
import com.ruoyi.contract.domain.ContractDraft;

import lombok.Data;

@Data
public class AuditFlowEvent extends ApplicationEvent {

    private static final long serialVersionUID = -7343153614939095945L;
    public static final String TYPE_START = "start";
    public static final String TYPE_SUCCESS = "success";
    public static final String TYPE_FAIL = "fail";
    private ContractAuditForm form;
    private ContractDraft contractDraft;
    private String type;

    public AuditFlowEvent(Object source, ContractDraft contractDraft, ContractAuditForm form, String type) {
        super(source);
        this.contractDraft = contractDraft;
        this.form = form;
        this.type = type;
    }
}
