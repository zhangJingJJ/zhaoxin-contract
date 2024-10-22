package com.ruoyi.wps.service;

import java.util.List;

import com.ruoyi.wps.model.DigestType;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.FileUploadMultiPhase;

// your need to implement all these methods
public interface MultiPhaseFileStorageService {
    List<DigestType> uploadPrepare(String fileId);

    FileUploadMultiPhase.FileUploadAddress.Response uploadAddress(FileUploadMultiPhase.FileUploadAddress.Request request);

    FileInfo uploadComplete(FileUploadMultiPhase.FileUploadComplete.Request request);
}


