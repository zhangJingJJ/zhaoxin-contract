package com.ruoyi.form.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.bo.FormFieldBo;
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.mapper.FormFieldMapper;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.framework.event.DataDeleteEvent;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 元素管理Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-07-14
 */
@RequiredArgsConstructor
@Service
public class FormFieldServiceImpl implements IFormFieldService {

	private final FormFieldMapper baseMapper;
	@Autowired
	private ApplicationEventPublisher applicationEventPublisher;

	public List<FormFieldVo> getBaseField() {
		List<FormFieldVo> list = new ArrayList<FormFieldVo>();
		list.add(new FormFieldVo(1l,"base_contractName","合同名"));
		list.add(new FormFieldVo(2l,"base_contractCode","合同编号"));
		list.add(new FormFieldVo(3l,"base_inouttype","收支类型"));
		list.add(new FormFieldVo(4l,"base_amount","合同金额"));
		list.add(new FormFieldVo(5l,"base_amountB","合同金额大写"));
		list.add(new FormFieldVo(6l,"base_project","所属项目"));
		list.add(new FormFieldVo(7l,"base_effectiveTime","生效时间"));
		list.add(new FormFieldVo(8l,"base_deadline","截止时间"));
		return list;
	}
	
	/**
	 * 查询元素管理
	 */
	@Override
	public FormFieldVo queryById(Long id) {
		return baseMapper.selectVoById(id);
	}

	/**
	 * 查询元素管理列表
	 */
	@Override
	public TableDataInfo<FormFieldVo> queryPageList(FormFieldBo bo, PageQuery pageQuery) {
		LambdaQueryWrapper<FormField> lqw = buildQueryWrapper(bo);
		Page<FormFieldVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
		return TableDataInfo.build(result);
	}

	/**
	 * 查询元素管理列表
	 */
	@Override
	public List<FormFieldVo> queryList(FormFieldBo bo) {
		LambdaQueryWrapper<FormField> lqw = buildQueryWrapper(bo);
		return baseMapper.selectVoList(lqw);
	}

	/**
	 * 查询元素管理列表
	 */
	@Override
	public List<FormField> getAll() {
		LambdaQueryWrapper<FormField> lqw = Wrappers.lambdaQuery();
		
		return baseMapper.selectList(lqw);
	}

	@Override
	public List<FormFieldVo> getAllInputType() {
		List<FormField> allFormFieldList = getAll();
		List<FormFieldVo> result = BeanUtil.copyToList(allFormFieldList, FormFieldVo.class);
		List<FormFieldVo> baseField = this.getBaseField();
		baseField.addAll(result);
		return baseField;
	}

	private LambdaQueryWrapper<FormField> buildQueryWrapper(FormFieldBo bo) {
		Map<String, Object> params = bo.getParams();
		LambdaQueryWrapper<FormField> lqw = Wrappers.lambdaQuery();
		lqw.eq(bo.getId() != null, FormField::getId, bo.getId());
		lqw.like(StringUtils.isNotBlank(bo.getName()), FormField::getName, bo.getName());
		lqw.eq(StringUtils.isNotBlank(bo.getKeyId()), FormField::getKeyId, bo.getKeyId());
		lqw.orderByDesc(FormField::getCreateTime);
		return lqw;
	}

	/**
	 * 新增元素管理
	 */
	@Override
	public Boolean insertByBo(FormFieldBo bo, String json) {
		JSONObject object = JSONObject.parseObject(json);
		FormField add = BeanUtil.toBean(bo, FormField.class);
		add.setJson(object.getJSONObject("json").toJSONString());
		validEntityBeforeSave(add, object.getJSONObject("json"));
		
		//判断元素类型，暂不支持列表类型
		if(bo.getType().equals(FormField.TABLE)) {
		    throw new ServiceException("对不起，系统暂不支持列表类型的元素");
		}		
		
		boolean flag = baseMapper.insert(add) > 0;
		if (flag) {
			bo.setId(add.getId());
		}
		return flag;
	}

	/**
	 * 修改元素管理
	 */
	@Override
	public Boolean updateByBo(FormFieldBo bo, String json) {
		FormField update = this.baseMapper.selectById(bo.getId());
		JSONObject object = JSONObject.parseObject(json);
		update.setJson(object.getJSONObject("json").toJSONString());
		validEntityBeforeSave(update, object.getJSONObject("json"));
		return baseMapper.updateById(update) > 0;
	}

	/**
	 * 保存前的数据校验
	 */
	private void validEntityBeforeSave(FormField entity, JSONObject object) {

		FormFieldBo bo = new FormFieldBo();
		bo.setName(entity.getName());
		bo.setDelFlag("");
		List<FormFieldVo> sameNameList = this.queryList(bo);
		if (entity.getId() == null && sameNameList.size() > 0) {
			throw new ServiceException("当前元素名称已被占用，请输入其他名称");
		}

		FormFieldBo bo1 = new FormFieldBo();
		bo1.setKeyId(entity.getKeyId());
		List<FormFieldVo> sameKeyList = this.queryList(bo1);
		if (entity.getId() == null && sameKeyList.size() > 0) {
			throw new ServiceException("当前元素ID已被占用，请输入其他ID名称");
		}

		// 如果是选择类型，必须有选项
		if (entity.getType().equals("2") || entity.getType().equals("3") || entity.getType().equals("4")
				|| entity.getType().equals("6")) {
			if (object.getJSONArray("options").size() == 0) {
				throw new ServiceException("可选项不能为空");
			}

			for (int i = 0; i < object.getJSONArray("options").size(); i++) {
				JSONObject option = object.getJSONArray("options").getJSONObject(i);
				if (StringUtils.isEmpty(option.getString("label"))) {
					throw new ServiceException("可选项的内容不能为空");
				}
			}

		}
	}

	/**
	 * 批量删除元素管理
	 */
	@Override
	public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
		if (ids.size() > 1) {
			throw new ServiceException("对不起，该模块不支持批量删除");
		} else {
			DataDeleteEvent event = new DataDeleteEvent(this, DataDeleteEvent.TABLE_CONTRACT_TYPE_FIELD,
					"" + ids.iterator().next());
			applicationEventPublisher.publishEvent(event);
		}

		return baseMapper.deleteBatchIds(ids) > 0;
	}

	@Override
	public List<FormFieldVo> getSubjectField() {
		List<FormFieldVo> list = new ArrayList<FormFieldVo>();
		list.add(new FormFieldVo(101l,"subject_name","主体名称"));
		list.add(new FormFieldVo(110l,"subject_contractLegalPerson","法人姓名"));
		list.add(new FormFieldVo(111l,"subject_contractLegalPersonId","法人身份证"));
		list.add(new FormFieldVo(102l,"subject_uscc","统一信用代码"));
		list.add(new FormFieldVo(103l,"subject_address","主体地址"));
		list.add(new FormFieldVo(104l,"subject_contactName","联系人"));
		list.add(new FormFieldVo(105l,"subject_contactTel","联系电话"));
		list.add(new FormFieldVo(108l,"subject_contractEmail","联系人邮箱"));
		list.add(new FormFieldVo(109l,"subject_contractAddr","联系人地址"));
		list.add(new FormFieldVo(106l,"subject_cardNo","收款帐号"));
		list.add(new FormFieldVo(107l,"subject_bankName","开户行"));
		return list;
	}
	
}
