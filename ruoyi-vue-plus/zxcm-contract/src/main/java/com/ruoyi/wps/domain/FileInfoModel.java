package com.ruoyi.wps.domain;

import lombok.Data;

/**
 * Created by kingsoft on 2018/10/10.
 */
@Data
public class FileInfoModel {

    private FileModel file = new FileModel();

    private UserModel user = new UserModel();

}
