package com.ruoyi.event;

import org.springframework.context.ApplicationEvent;

import com.ruoyi.contract.domain.ContractChangeForm;
import com.ruoyi.contract.domain.ContractDraft;

import lombok.Data;

@Data
public class ChangeFlowEvent extends ApplicationEvent {
    private static final long serialVersionUID = 1L;
    public static final String TYPE_START = "start";
    public static final String TYPE_SUCCESS = "success";
    public static final String TYPE_FAIL = "fail";
    private ContractChangeForm form;
    private ContractDraft draft;
    private String type;

    public ChangeFlowEvent(Object source, ContractDraft draft, ContractChangeForm form, String type) {
        super(source);
        this.form = form;
        this.type = type;
        this.draft = draft;
    }
}
