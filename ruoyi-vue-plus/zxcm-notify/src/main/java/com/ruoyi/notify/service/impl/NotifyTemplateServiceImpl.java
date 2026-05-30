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

package com.ruoyi.notify.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.notify.domain.bo.NotifyTemplateBo;
import com.ruoyi.notify.domain.vo.NotifyTemplateVo;
import com.ruoyi.notify.domain.NotifyTemplate;
import com.ruoyi.notify.mapper.NotifyTemplateMapper;
import com.ruoyi.notify.service.INotifyTemplateService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 消息通知Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-22
 */
@RequiredArgsConstructor
@Service
public class NotifyTemplateServiceImpl implements INotifyTemplateService {

	private final NotifyTemplateMapper baseMapper;

	/**
	 * 查询消息通知
	 */
	@Override
	public NotifyTemplateVo queryById(Long id) {
		return baseMapper.selectVoById(id);
	}

	/**
	 * 查询消息通知列表
	 */
	@Override
	public TableDataInfo<NotifyTemplateVo> queryPageList(NotifyTemplateBo bo, PageQuery pageQuery) {
		LambdaQueryWrapper<NotifyTemplate> lqw = buildQueryWrapper(bo);
		Page<NotifyTemplateVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
		return TableDataInfo.build(result);
	}

	/**
	 * 查询消息通知列表
	 */
	@Override
	public List<NotifyTemplateVo> queryList(NotifyTemplateBo bo) {
		LambdaQueryWrapper<NotifyTemplate> lqw = buildQueryWrapper(bo);
		return baseMapper.selectVoList(lqw);
	}

	private LambdaQueryWrapper<NotifyTemplate> buildQueryWrapper(NotifyTemplateBo bo) {
		Map<String, Object> params = bo.getParams();
		LambdaQueryWrapper<NotifyTemplate> lqw = Wrappers.lambdaQuery();
		lqw.like(StringUtils.isNotBlank(bo.getTemplateName()), NotifyTemplate::getTemplateName, bo.getTemplateName());
		lqw.eq(StringUtils.isNotBlank(bo.getTemplateCode()), NotifyTemplate::getTemplateCode, bo.getTemplateCode());
		lqw.eq(StringUtils.isNotBlank(bo.getTemplateType()), NotifyTemplate::getTemplateType, bo.getTemplateType());
		lqw.eq(StringUtils.isNotBlank(bo.getTemplateContent()), NotifyTemplate::getTemplateContent,
				bo.getTemplateContent());
		lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), NotifyTemplate::getRemarks, bo.getRemarks());
		return lqw;
	}

	/**
	 * 新增消息通知
	 */
	@Override
	public Boolean insertByBo(NotifyTemplateBo bo) {
		NotifyTemplate add = BeanUtil.toBean(bo, NotifyTemplate.class);
		validEntityBeforeSave(add);
		boolean flag = baseMapper.insert(add) > 0;
		if (flag) {
			bo.setId(add.getId());
		}
		return flag;
	}

	/**
	 * 修改消息通知
	 */
	@Override
	public Boolean updateByBo(NotifyTemplateBo bo) {
		NotifyTemplate update = BeanUtil.toBean(bo, NotifyTemplate.class);
		validEntityBeforeSave(update);
		return baseMapper.updateById(update) > 0;
	}

	/**
	 * 保存前的数据校验
	 */
	private void validEntityBeforeSave(NotifyTemplate entity) {
		// TODO 做一些数据校验,如唯一约束
	}

	/**
	 * 批量删除消息通知
	 */
	@Override
	public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
		if (isValid) {
			// TODO 做一些业务上的校验,判断是否需要校验
		}
		return baseMapper.deleteBatchIds(ids) > 0;
	}

	@Override
	public List<NotifyTemplate> selectByCode(String templateCode) {
		LambdaQueryWrapper<NotifyTemplate> lqw = Wrappers.lambdaQuery();
		lqw.eq(NotifyTemplate::getTemplateCode, templateCode);
		return this.baseMapper.selectList(lqw);
	}
}
