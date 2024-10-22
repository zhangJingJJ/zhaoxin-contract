package com.ruoyi.wps.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@Getter
@ResponseStatus(HttpStatus.FORBIDDEN)
public class FileNameConflict extends ProviderException {
    private final int code = 40008;

    public FileNameConflict() {
        this("FileNameConflict");
    }

    public FileNameConflict(String message) {
        super(message);
    }
}
