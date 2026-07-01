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

package com.ruoyi.onlyoffice.services.configurers.implementations;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ruoyi.onlyoffice.enums.Action;
import com.ruoyi.onlyoffice.enums.DocumentType;
import com.ruoyi.onlyoffice.filemodel.OnlyofficeFileModel;
import com.ruoyi.onlyoffice.filemodel.Permission;
import com.ruoyi.onlyoffice.services.configurers.FileConfigurer;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultDocumentWrapper;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultFileWrapper;
import com.ruoyi.onlyoffice.util.file.FileUtility;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.wps.service.JwtManager;

@Service
@Primary
public class DefaultFileConfigurer implements FileConfigurer<DefaultFileWrapper> {
    @Autowired
    private ObjectFactory<OnlyofficeFileModel> fileModelObjectFactory;

    @Autowired
    private FileUtility fileUtility;

    @Autowired
    private JwtManager jwtManager;

    @Autowired
    private DefaultDocumentConfigurer defaultDocumentConfigurer;

    @Autowired
    private DefaultEditorConfigConfigurer defaultEditorConfigConfigurer;

    @Autowired
    private ISysConfigService sysConfigService;

    public void configure(OnlyofficeFileModel fileModel, DefaultFileWrapper wrapper) { // define the file configurer
        if (fileModel != null) { // check if the file model is specified
            String fileName = wrapper.getFileName(); // get the fileName parameter from the file wrapper
            Action action = wrapper.getAction(); // get the action parameter from the file wrapper

            DocumentType documentType = fileUtility.getDocumentType(fileName); // get the document type of the specified
                                                                               // file
            fileModel.setDocumentType(documentType); // set the document type to the file model
            fileModel.setType(wrapper.getType()); // set the platform type to the file model

            Permission userPermissions = new Permission();
            String viewPrint = sysConfigService.selectConfigByKey("office.view.print");

            // 判断是否是编辑状态
            if (wrapper.getCanEdit()) {
                userPermissions.setChat(true);
                userPermissions.setComment(true);
                userPermissions.setDownload(true);
                userPermissions.setModifyContentControl(true);
                userPermissions.setModifyFilter(true);
                userPermissions.setPrint(true);
                userPermissions.setEdit(true);
                userPermissions.setFillForms(true);
                userPermissions.setReview(true);

            } else {
                userPermissions.setChat(false);
                userPermissions.setComment(false);
                userPermissions.setDownload(true);
                userPermissions.setModifyContentControl(false);
                userPermissions.setModifyFilter(false);
                if ("true".equals(viewPrint)) {
                    userPermissions.setPrint(true);
                } else {
                    userPermissions.setPrint(false);
                }
                userPermissions.setEdit(false);
                userPermissions.setFillForms(true);
                userPermissions.setReview(false);
            }

            String fileExt = fileUtility.getFileExtension(wrapper.getFileName());

            DefaultDocumentWrapper documentWrapper = DefaultDocumentWrapper // define the document wrapper
                .builder().fileId(wrapper.getFileId()).key(wrapper.getKey()).fileName(fileName).url(wrapper.getUrl())
                .permission(updatePermissions(userPermissions, action, wrapper.getCanEdit())).build();

            defaultDocumentConfigurer.configure(fileModel.getDocument(), documentWrapper); // define the document
                                                                                           // configurer
            defaultEditorConfigConfigurer.configure(fileModel.getEditorConfig(), wrapper); // define the editorConfig
                                                                                           // configurer

            Map<String, Object> map = new HashMap<>();
            map.put("type", fileModel.getType());
            map.put("documentType", documentType);
            map.put("document", fileModel.getDocument());
            map.put("editorConfig", fileModel.getEditorConfig());

            fileModel.setToken(jwtManager.createToken(map)); // create a token and set it to the file model
        }
    }

    @Override
    public OnlyofficeFileModel getFileModel(DefaultFileWrapper wrapper) { // get file model
        OnlyofficeFileModel fileModel = fileModelObjectFactory.getObject();
        configure(fileModel, wrapper); // and configure it
        return fileModel;
    }

    private Permission updatePermissions(Permission userPermissions, Action action, Boolean canEdit) {
        userPermissions.setComment(!action.equals(Action.view) && !action.equals(Action.fillForms)
            && !action.equals(Action.embedded) && !action.equals(Action.blockcontent));

        userPermissions.setFillForms(!action.equals(Action.view) && !action.equals(Action.comment)
            && !action.equals(Action.embedded) && !action.equals(Action.blockcontent));

        userPermissions.setReview(canEdit && (action.equals(Action.review) || action.equals(Action.edit)));

        userPermissions.setEdit(canEdit && (action.equals(Action.view) || action.equals(Action.edit)
            || action.equals(Action.filter) || action.equals(Action.blockcontent)));

        return userPermissions;
    }

}
