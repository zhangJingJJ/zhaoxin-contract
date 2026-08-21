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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.reflect.TypeToken;
import com.ruoyi.onlyoffice.configurations.Review;
import com.ruoyi.onlyoffice.enums.Action;
import com.ruoyi.onlyoffice.enums.Mode;
import com.ruoyi.onlyoffice.filemodel.EditorConfig;
import com.ruoyi.onlyoffice.filemodel.Plugins;
import com.ruoyi.onlyoffice.services.configurers.EditorConfigConfigurer;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultCustomizationWrapper;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultFileWrapper;
import com.ruoyi.onlyoffice.util.file.FileUtility;

import lombok.SneakyThrows;

@Service
@Primary
public class DefaultEditorConfigConfigurer implements EditorConfigConfigurer<DefaultFileWrapper> {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DefaultCustomizationConfigurer defaultCustomizationConfigurer;

    // @Autowired
    // private DefaultEmbeddedConfigurer defaultEmbeddedConfigurer;

    @Autowired
    private FileUtility fileUtility;
    @Value("${onlyoffice.callbackUrl}")
    private String onlyofficeCallbackUrl;

    @SneakyThrows
    public void configure(EditorConfig config, DefaultFileWrapper wrapper) { // define the editorConfig configurer
        if (wrapper.getActionData() != null) { // check if the actionData is not empty in the editorConfig wrapper
            config.setActionLink(objectMapper.readValue(wrapper.getActionData(),
                (JavaType)new TypeToken<HashMap<String, Object>>() {}.getType())); // set actionLink to the editorConfig
        }
        String fileName = wrapper.getFileName(); // set the fileName parameter from the editorConfig wrapper
        String fileExt = fileUtility.getFileExtension(fileName);
        boolean userIsAnon = wrapper.getUser().getName().equals("Anonymous"); // check if the user from the editorConfig
                                                                              // wrapper is anonymous or not

        config.setCallbackUrl(wrapper.getCallbackUrl()); // set the callback URL to the editorConfig
        // config.setCreateUrl(userIsAnon ? null :
        // documentManager.getCreateUrl(fileName, false)); // set the document URL where
        // it will be created to the editorConfig if the user is not anonymous
        config.setLang(wrapper.getLang()); // set the language to the editorConfig
        Boolean canEdit = wrapper.getCanEdit(); // check if the file of the specified type can be edited or not
        Action action = wrapper.getAction(); // get the action parameter from the editorConfig wrapper
        Boolean canReview = wrapper.getCanReview();
        config.setCoEditing(action.equals(Action.view) && userIsAnon ? new HashMap<String, Object>() {
            {
                put("mode", "strict");
                put("change", false);
            }
        } : null);
        Review review = new Review();
        if (canReview) {
            review.setTrackChanges(true);
        }

        defaultCustomizationConfigurer.configure(config.getCustomization(), DefaultCustomizationWrapper.builder() // define
                                                                                                                  // the
                                                                                                                  // customization
                                                                                                                  // configurer
            .action(action).user(userIsAnon ? null : wrapper.getUser()).review(review).build());
        config.setMode(canEdit && !action.equals(Action.view) ? Mode.edit : Mode.view);

        config.setUser(wrapper.getUser());

        Plugins p = new Plugins();
        if (wrapper.getPluginsData().size() > 0) {
            p.setPluginsData(wrapper.getPluginsData());
        }
        config.setPlugins(p);
        // 不使用embed模式
        // defaultEmbeddedConfigurer.configure(config.getEmbedded(), DefaultEmbeddedWrapper.builder()
        // .type(wrapper.getType())
        // .fileName(fileName)
        // .build());
    }
}
