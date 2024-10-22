package com.ruoyi.wps.domain;

import com.ruoyi.onlyoffice.filemodel.OnlyofficeFileModel;

import lombok.Data;

/**
 * Created by kingsoft on 2019/10/28.
 */
@Data
public class UrlModel {

    private String wpsUrl;
    private String token;
    private String fileName;
    private String fileType;
    private String editorType; // 使用的编辑器
    private OnlyofficeFileModel onlyofficeModel;
    private String onlyofficeDomain;
}
