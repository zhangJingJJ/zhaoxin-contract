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

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;

/**
 * 签约主体Service接口
 *
 * @author zhaoxinms
 * @date 2022-07-12
 */
public interface ITSigningSubjectService {

    /**
     * 查询签约主体
     */
    TSigningSubjectVo queryById(String id);

    /**
     * 查询签约主体列表
     */
    TableDataInfo<TSigningSubjectVo> queryPageList(TSigningSubjectBo bo, PageQuery pageQuery);

    /**
     * 查询签约主体列表
     */
    List<TSigningSubjectVo> queryList(TSigningSubjectBo bo);

    /**
     * 修改签约主体
     */
    Boolean insertByBo(TSigningSubjectBo bo);

    /**
     * 修改签约主体
     */
    Boolean updateByBo(TSigningSubjectBo bo);

    /**
     * 校验并批量删除签约主体信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 修改印章状态
     * 
     * @param bo
     * @return
     */
    int updateStatus(TSigningSubjectBo bo);
}
