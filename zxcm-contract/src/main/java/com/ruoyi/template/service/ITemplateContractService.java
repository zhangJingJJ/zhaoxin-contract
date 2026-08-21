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

import java.util.Collection;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.template.domain.TemplateContract;
import com.ruoyi.template.domain.bo.TemplateContractBo;
import com.ruoyi.template.domain.bo.TemplateJsonBo;
import com.ruoyi.template.domain.vo.TemplateContractVo;

/**
 * 合同模板Service接口
 *
 * @author zhaoxinms
 * @date 2022-08-14
 */
public interface ITemplateContractService {

    /**
     * 查询合同模板
     */
    TemplateContractVo queryById(String id);

    /**
     * 模板发布
     * 
     * @param id 模板id
     * @return 发布结果
     */
    Boolean publish(String id);

    /**
     * 模板停用
     * 
     * @param id 模板id
     * @return 发布结果
     */
    Boolean stop(String id);

    /**
     * 停用的模板再次发布
     * 
     * @param id 模板id
     * @return 发布结果
     */
    Boolean rePublish(String id);

    /**
     * 查询合同模板列表
     */
    TableDataInfo<TemplateContractVo> queryPageList(TemplateContractBo bo, PageQuery pageQuery);

    /**
     * 查询合同模板列表
     */
    List<TemplateContractVo> queryList(TemplateContractBo bo);

    /**
     * 查询当前非关联模板引用的关联模板集合
     */
    List<TemplateContractVo> getUsedLikeTemplateList(String id);

    /**
     * 查询当前关联模板被那些非关联模板引用
     */
    List<TemplateContractVo> getBeUsedNoLikeTemplateList(String id);

    /**
     * 登录用户可用的末班
     * 
     * @param bo
     * @return
     */
    List<TemplateContractVo> getLoginerCanUseTemplate(TemplateContractBo bo);

    /**
     * 修改合同模板
     */
    Boolean insertByBo(TemplateContractBo bo);

    /**
     * 修改合同模板
     */
    Boolean updateByBo(TemplateContractBo bo);

    /**
     * 校验并批量删除合同模板信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 查询模板下的全部文件（模板文件+关联模板文件）
     * 
     * @param id
     * @return
     */
    TemplateContractVo queryFilesById(@NotNull(message = "主键不能为空") String id);

    /**
     * 更新模板的自定义表单
     * 
     * @param bo
     * @return
     */
    Boolean updateTemplateJson(TemplateJsonBo bo);

    /**
     * 创建新版本
     * 
     * @param templateId
     * @param newVersion
     */
    void addNewVersion(String templateId, String newVersion);

    /**
     * 通过模板编号查询模板
     * 
     * @param templateCode 模板编号
     * @return 该编号下的所有模板
     */
    List<TemplateContract> getTemplateByCode(String templateCode);

    /**
     * 变更当前生效的模板,同一个模板编号下同时仅有一个生效
     * 
     * @param templateId 模板id
     */
    void changeVersion(String templateId);

    /**
     * 通过模板编号查询所有的已发布的模板
     * 
     * @param templateCode 模板编号
     * @return 已发布的模板列表
     */
    List<TemplateContract> getPublishedByCode(String templateCode);
}
