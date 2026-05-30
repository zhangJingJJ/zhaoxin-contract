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

package com.ruoyi.conf.domain.bo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.core.domain.BaseEntity;

import lombok.Data;

@Data
public class ConfDocumentBo extends BaseEntity {

    /**
     * id
     */
    @TableId(value = "id")
    private String id;

    private String keyword;
    /**
     * 文档父级
     */
    private String parentId;

    /**
     * 文档分类
     */
    private Integer type;

    /**
     * 文件名称
     */
    private String fullName;

    /**
     * 文件路径
     */
    private String filePath;

    /**
     * 文件大小
     */
    private String fileSize;

    /**
     * 文件后缀
     */
    private String fileExtension;
    
    /**
     * 启用状态
     */
    private String enabledMark;
}
