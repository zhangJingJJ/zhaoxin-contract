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

package com.ruoyi.form.service;

import com.ruoyi.form.domain.Form;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.domain.bo.FormBo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 合同类型配置Service接口
 *
 * @author ruoyi
 * @date 2022-07-17
 */
public interface IFormService {

    /**
     * 查询合同类型配置
     */
    FormVo queryById(Long id);


    /**
     * 查询合同类型配置列表
     */
    List<FormVo> queryList(FormBo bo);

    /**
     * 修改合同类型配置
     */
    Boolean insertByBo(FormBo bo);

    /**
     * 修改合同类型配置
     */
    Boolean updateByBo(FormBo bo);

    /**
     * 校验并批量删除合同类型配置信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

	Boolean updateStauts(FormBo bo);
}
