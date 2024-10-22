package com.ruoyi.wps.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotImplementException extends ProviderException {
    // a special error code only works with provider sdk
    private final int code = 44004;

    public NotImplementException() {
        super("NoImpl");
    }

    public NotImplementException(String message) {
        super(message);
    }
}
