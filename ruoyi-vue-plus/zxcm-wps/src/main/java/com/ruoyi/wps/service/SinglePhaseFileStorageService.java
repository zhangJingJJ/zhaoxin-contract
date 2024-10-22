package com.ruoyi.wps.service;

import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.FileUploadSinglePhase;

public interface SinglePhaseFileStorageService {
    FileInfo uploadFile(FileUploadSinglePhase.Request request);
}

