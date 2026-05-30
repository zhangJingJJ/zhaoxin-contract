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

package com.ruoyi.template.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.vo.TemplateContractVo;

/**
 * 合同模板审批
 *
 */
public interface ITemplateAuditService {

    /**
     * 合同开始审批
     */
    boolean beginAudit(TemplateContract template);

    /**
     * 审核通过
     * 
     * @return
     */
    void complete(Long templateId);

    /**
     * 审核拒绝
     * 
     * @return
     */
    void reject(Long templateId);

    /**
     * 审核撤回
     * 
     * @return
     */
    void cancel(Long templateId);

    /**
     * 查询我的审核中的合同
     */
    TableDataInfo<TemplateContractVo> queryPageList(TemplateContractBo bo, PageQuery pageQuery);

    /**
     * 退回到草稿箱
     * 
     * @param valueOf
     */
    void backToDraft(Long valueOf);
}
