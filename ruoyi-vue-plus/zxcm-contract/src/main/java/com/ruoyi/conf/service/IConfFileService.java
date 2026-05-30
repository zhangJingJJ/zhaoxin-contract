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

package com.ruoyi.conf.service;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.bo.ConfFileBo;
import com.ruoyi.conf.domain.vo.ConfFileVo;

/**
 * 文件上传 服务层
 *
 */
public interface IConfFileService {
    
    /**
     * 分页查询
     * @param sysOss
     * @param pageQuery
     * @return
     */
    TableDataInfo<ConfFileVo> queryPageList(ConfFileBo sysOss, PageQuery pageQuery);

    /**
     * 通过ids查询文件
     * @param fileIds
     * @return
     */
    List<ConfFileVo> listByIds(Collection<Long> fileIds);

    /**
     * 查询明细
     * @param fileId
     * @return
     */
    ConfFile getById(Long fileId);

    /**
     * 文件上传
     * @param file
     * @param module
     * @return
     * @throws IOException
     */
    ConfFile upload(MultipartFile file, String module) throws IOException;

    /**
     * 拷贝本地文件到上传目录
     * 
     * @throws IOException
     */
    ConfFile copyFile(File file, String fileName, String module) throws IOException;

    /**
     * 拷贝合同文件，用于存量合同批量使用
     * @param file
     * @param fileName
     * @param module
     * @return
     * @throws IOException
     */
    ConfFile copyFileInStock(File file, String fileName, String module) throws IOException;
    
    /**
     * 删除文件
     * @param ids
     * @param isValid
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    /**
     * 变更onlyoffice编辑key
     * @param fileId
     * @return
     */
    ConfFile changeKey(Long fileId);
    /**
     * 获取文件路径
     * @param fileId
     * @return
     */
    String getFilePath(Long fileId);
    /**
     * 在全部租户中查找文件
     * @param fileId
     * @return
     */
    String getFilePathInAllTenant(Long fileId);
}
