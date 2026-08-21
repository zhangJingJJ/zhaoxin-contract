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

package com.ruoyi.notify.service;

import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.domain.vo.NotifyTemplateVo;
import com.ruoyi.notify.domain.bo.NotifyTemplateBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 消息通知Service接口
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
public interface INotifyTemplateService {

    /**
     * 查询消息通知
     */
    NotifyTemplateVo queryById(Long id);

    /**
     * 查询消息通知列表
     */
    TableDataInfo<NotifyTemplateVo> queryPageList(NotifyTemplateBo bo, PageQuery pageQuery);

    /**
     * 查询消息通知列表
     */
    List<NotifyTemplateVo> queryList(NotifyTemplateBo bo);

    /**
     * 修改消息通知
     */
    Boolean insertByBo(NotifyTemplateBo bo);

    /**
     * 修改消息通知
     */
    Boolean updateByBo(NotifyTemplateBo bo);

    /**
     * 校验并批量删除消息通知信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

	List<NotifyTemplate> selectByCode(String templateCode);
}
