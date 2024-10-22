package com.ruoyi.wps.service;

import java.util.List;

import com.ruoyi.wps.exception.NotImplementException;
import com.ruoyi.wps.model.DownloadInfo;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.Watermark;

public interface ExtendCapacityService {
    default void renameFile(String fileId, String name) {
        throw new NotImplementException();
    }

    default List<FileInfo> fileVersions(String fileId, int offset, int limit) {
        throw new NotImplementException();
    }

    default FileInfo fileVersion(String fileId, int version) {
        throw new NotImplementException();
    }

    default DownloadInfo fileVersionDownload(String fileId, int version) {
        throw new NotImplementException();
    }

    default Watermark fileWatermark(String fileId) {
        throw new NotImplementException();
    }
}
