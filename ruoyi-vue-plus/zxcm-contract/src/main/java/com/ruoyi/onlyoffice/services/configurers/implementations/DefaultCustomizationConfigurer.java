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

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ruoyi.onlyoffice.configurations.Customization;
import com.ruoyi.onlyoffice.configurations.Review;
import com.ruoyi.onlyoffice.enums.Action;
import com.ruoyi.onlyoffice.filemodel.User;
import com.ruoyi.onlyoffice.services.configurers.CustomizationConfigurer;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultCustomizationWrapper;

@Service
@Primary
public class DefaultCustomizationConfigurer implements CustomizationConfigurer<DefaultCustomizationWrapper> {
    @Override
    public void configure(Customization customization, DefaultCustomizationWrapper wrapper) { // define the
                                                                                              // customization
                                                                                              // configurer
        Action action = wrapper.getAction(); // get the action parameter from the customization wrapper
        User user = wrapper.getUser();
        Review review = wrapper.getReview();
        customization.setReview(review);
        customization.setSubmitForm(action.equals(Action.fillForms) && user.getId().equals("1") && false); // set the
                                                                                                           // submitForm
                                                                                                           // parameter
                                                                                                           // to the
                                                                                                           // customization
                                                                                                           // config
    }
}
