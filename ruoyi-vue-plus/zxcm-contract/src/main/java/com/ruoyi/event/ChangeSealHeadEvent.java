package com.ruoyi.event;

import org.springframework.context.ApplicationEvent;

import com.ruoyi.conf.domain.ConfSeal;

import lombok.Data;

@Data
public class ChangeSealHeadEvent extends ApplicationEvent {

    public static final String HEAD_CHANGE = "HEAD_CHANGE";
    private ConfSeal form;
    private String type;
    private String oldSealHead;

    public ChangeSealHeadEvent(Object source, ConfSeal form, String type, String oldSealHead) {
        super(source);
        this.form = form;
        this.type = type;
        this.oldSealHead = oldSealHead;
    }

}
