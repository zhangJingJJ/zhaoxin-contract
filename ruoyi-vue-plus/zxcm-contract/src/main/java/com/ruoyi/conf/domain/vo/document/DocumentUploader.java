package com.ruoyi.conf.domain.vo.document;

import java.io.Serializable;

import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DocumentUploader implements Serializable {
    @Schema(description = "父级id")
    private String parentId;
    @Schema(description = "文件")
    private MultipartFile file;
}
