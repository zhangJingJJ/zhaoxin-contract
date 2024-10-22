package com.ruoyi.wps.service;

import com.ruoyi.wps.model.DownloadInfo;
import com.ruoyi.wps.model.FileInfo;
import com.ruoyi.wps.model.UserPermission;

public interface PreviewService {
    FileInfo fetchFileInfo(String fileId);
    DownloadInfo fetchDownloadInfo(String fileId);

    UserPermission fetchUserPermission(String fileId);
}
