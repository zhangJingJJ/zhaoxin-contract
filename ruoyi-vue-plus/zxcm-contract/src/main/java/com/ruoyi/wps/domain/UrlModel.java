/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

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
