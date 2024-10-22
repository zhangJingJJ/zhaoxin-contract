package com.ruoyi.wps.domain;

import lombok.Data;

@Data
public class FileModel {

    private String id;
    private String name;
    private long version = 1;
    private long size;
    private String creator;
    private String modifier;
    private String download_url;
}
