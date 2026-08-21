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

package com.ruoyi.onlyoffice.callbacks.implementations;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.onlyoffice.callbacks.Callback;
import com.ruoyi.onlyoffice.callbacks.Status;
import com.ruoyi.onlyoffice.dto.Track;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ForcesaveCallback implements Callback {
    @Autowired
    private ContractDraftMapper contractDraftMapper;
    @Autowired
    private IConfFileService confFileService;

    @Override
    public int handle(Track body, String fileId, String contractId) { // handle the callback when the force saving
                                                                      // request is performed
        int result = 0;
        try {
            String downloadUri = body.getUrl();
            String changesUri = body.getChangesurl();
            String key = body.getKey();

            // 草拟和审核状态的文档可以修改
            ContractDraft draft = contractDraftMapper.selectById(contractId);
            if (draft != null && !draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.draft.getIndex())
                && !draft.getContractStatus().equals(ContractEnums.ContractStatusEnums.audit.getIndex())) {
                throw new ServiceException("该文档不允许修改");
            }

            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            if (ObjectUtil.isNull(confFile)) {
                throw new ServiceException("文件数据不存在!");
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(confFile.getUrl(), Constants.RESOURCE_PREFIX);
            URL uri = new URL(downloadUri);
            java.net.HttpURLConnection connection = (java.net.HttpURLConnection)uri.openConnection();
            InputStream stream = connection.getInputStream(); // get input stream of the file information from the URL
            try {
                try (FileOutputStream outputStream = new FileOutputStream(downloadPath)) {

                    int read;
                    byte[] bytes = new byte[1024];

                    while ((read = stream.read(bytes)) != -1) {
                        outputStream.write(bytes, 0, read);
                    }
                }
            } catch (FileNotFoundException e) {
                log.error("强制保存文档时未找到目标文件", e);
            } catch (IOException e) {
                log.error("强制保存文档时写入文件失败", e);
            } finally {
                stream.close();
            }
        } catch (Exception ex) {
            log.error("处理 OnlyOffice 强制保存回调失败", ex);
            result = 1;
        }

        return result;
    }

    @Override
    public int getStatus() { // get document status
        return Status.MUST_FORCE_SAVE.getCode(); // return status 6 - document is being edited, but the current document
                                                 // state is saved
    }
}
