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
import java.util.Map;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.ConfBillRuleBo;
import com.ruoyi.conf.domain.vo.ConfBillRuleVo;

/**
 * 编号规则Service接口
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
public interface IConfBillRuleService {

    /**
     * 查询编号规则
     */
    ConfBillRuleVo queryById(Long id);

    /**
     * 查询编号规则列表
     */
    TableDataInfo<ConfBillRuleVo> queryPageList(ConfBillRuleBo bo, PageQuery pageQuery);

    /**
     * 查询编号规则列表
     */
    List<ConfBillRuleVo> queryList(ConfBillRuleBo bo);

    /**
     * 修改编号规则
     */
    Boolean insertByBo(ConfBillRuleBo bo);

    /**
     * 修改编号规则
     */
    Boolean updateByBo(ConfBillRuleBo bo);

    /**
     * 校验并批量删除编号规则信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 获取编号
     * 
     * @param enCode
     * @return
     */
    String getNumber(String enCode, Map<String, String> params);

    /**
     * 生成编号的方法
     * 
     * @param enCode
     * @param params
     * @param isCache
     * @return
     * @throws DataException
     */
    String getBillNumber(String enCode, Map<String, String> params, boolean isCache);

    /**
     * 清除某个userId+编码code下的全部缓存。
     * 
     * @param enCode
     */
    void useBillNumber(String enCode);
}
