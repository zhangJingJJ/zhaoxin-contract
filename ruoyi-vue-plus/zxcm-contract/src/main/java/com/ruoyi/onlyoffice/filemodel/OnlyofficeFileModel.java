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

/**
 *
 * (c) Copyright Ascensio System SIA 2021
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 *
 */

package com.ruoyi.onlyoffice.filemodel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.ruoyi.onlyoffice.enums.DocumentType;
import com.ruoyi.onlyoffice.enums.Type;

import lombok.Getter;
import lombok.Setter;

@Component
@Scope("prototype")
@Getter
@Setter
public class OnlyofficeFileModel { // the file base parameters which include the platform type used, document
                                   // display size (width and height) and type of the document opened
    @Autowired
    private Document document; // the parameters pertaining to the document (title, url, file type, etc.)
    private DocumentType documentType; // the document type to be opened
    @Autowired
    private EditorConfig editorConfig; // the parameters pertaining to the editor interface: opening mode (viewer or
                                       // editor), interface language, additional buttons, etc.
    private String token; // the encrypted signature added to the Document Server config
    private Type type; // the platform type used to access the document
}
