package com.ruoyi.form.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import com.ruoyi.form.domain.bo.FormBo;
import com.ruoyi.form.domain.bo.FormFieldBo;
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.domain.vo.FormVo;
import com.ruoyi.form.domain.FieldShow;
import com.ruoyi.form.domain.Form;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.mapper.FormMapper;
import com.ruoyi.form.service.IFormFieldService;
import com.ruoyi.form.service.IFormService;
import com.ruoyi.framework.event.DataDeleteEvent;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Collection;

/**
 * 合同类型配置Service业务层处理
 *
 * @author ruoyi
 * @date 2022-07-17
 */
@RequiredArgsConstructor
@Service
public class FormServiceImpl implements IFormService {

	private final FormMapper baseMapper;
	@Autowired
	private IFormFieldService iformFieldService;
	@Autowired
	private ApplicationEventPublisher applicationEventPublisher;
	/**
	 * 根节点id
	 */
	private static final String ROOT_NODE = "0";
	
	

	/**
	 * 查询合同类型配置
	 */
	@Override
	public FormVo queryById(Long id) {
		FormVo vo = baseMapper.selectVoById(id);
		vo.setJsonArray(JSONUtil.parseArray(vo.getJson()));
		List<FormField> fields = iformFieldService.getAll();
		Map<Long, FormField> dbFields = fields.stream().collect(Collectors.toMap(FormField::getId, FormField -> FormField));
		getFormField(dbFields, vo);
		return vo;
	}

	/**
	 * 查询合同类型配置列表
	 */
	@Override
	public List<FormVo> queryList(FormBo bo) {
		LambdaQueryWrapper<Form> lqw = buildQueryWrapper(bo);
		List<FormVo> vos = baseMapper.selectVoList(lqw);
		List<FormField> fields = iformFieldService.getAll();
		Map<Long, FormField> dbFields = fields.stream().collect(Collectors.toMap(FormField::getId, FormField -> FormField));
		
		for (FormVo vo : vos) {
			getFormField(dbFields, vo);
		}
		return vos;
	}
	
	private JSONObject getFormMakingJson() {
		//构建表单json,基于form-making
		JSONObject result = new JSONObject();
		JSONObject config = new JSONObject();
		config.put("ui", "element");
		result.put("config", config);
		
		return result;
	}
	
	//type  report  td 啥的
	private JSONObject getObjByType(String type) {
		FieldShow result = new FieldShow();
		String uuid = IdUtil.fastSimpleUUID();
		result.setKey(uuid);
		result.setModel(uuid);
		result.setType(type);
		return JSONUtil.parseObj(result);
	}
	
    @Override
    public Boolean updateStauts(FormBo bo) {
    	Form update = new Form();
        update.setId(bo.getId());
        update.setStatus(Integer.parseInt(bo.getStatus()));
        return baseMapper.updateById(update) > 0;
    }

	@Override
	public void getFormField(Map<Long, FormField> dbFields, FormVo vo) {
		vo.setJsonArray(JSONUtil.parseArray(vo.getJson()));
		
		//封装动态表,默认使用表单模式实现
		String json = vo.getJson();
		if(StringUtils.isNotEmpty(json)) {
			List<Long> fieldIds = JsonUtils.parseArray(json, Long.class);
			
			JSONObject result = getFormMakingJson();
			JSONArray list = new JSONArray();
			result.put("list", list);
			
			JSONObject table = getObjByType("report");
			JSONObject tableOption = new JSONObject();
			tableOption.put("hidden", false);
			tableOption.put("borderWidth", 1);
			tableOption.put("borderColor", "#999");
			table.put("options", tableOption);
			list.add(table);
			
			int i = 1;
			JSONArray rows = new JSONArray();
			table.put("rows", rows);
			JSONObject columns = new JSONObject();
			JSONArray columnsArray = new JSONArray();
			for(Long field: fieldIds) {
				if(dbFields.containsKey(field)) {
					//奇数初始化一个新row,并且添加到table中
					if (i%2 != 0) {
						columns = new JSONObject();
						columnsArray = new JSONArray();
						columns.put("columns", columnsArray);
						rows.add(columns);
						
					} 
					
					FormField dbField = dbFields.get(field);
					if(!dbField.getType().equals(FormField.TABLE)) {
						
						//添加标题
						JSONObject td = getObjByType("td");
						JSONArray labelList = new JSONArray();
						JSONObject tdLabelOption = new JSONObject();
						tdLabelOption.put("colspan", 1);
						tdLabelOption.put("rowspan", 1);
						tdLabelOption.put("customClass", "tdLabel");
						tdLabelOption.put("width","15%");
						td.put("list", labelList);
						td.put("options", tdLabelOption);
						labelList.add(dbField.getShowLabel());
						columnsArray.add(td);
						
						//添加字段
						td = getObjByType("td");
						JSONArray childList = new JSONArray();
						JSONObject tdOption = new JSONObject();
						tdOption.put("colspan", 1);
						tdOption.put("rowspan", 1);
						td.put("list", childList);
						td.put("options", tdOption);
						
						childList.add(dbField.getShowJson());
						columnsArray.add(td);
						i++;
					}
				}
			}
			
			//如果字段是奇数，还需要补充2个空td标签
			if(i%2 == 0) {
				JSONObject td = getObjByType("td");
				JSONArray labelList = new JSONArray();
				JSONObject tdLabelOption = new JSONObject();
				tdLabelOption.put("colspan", 1);
				tdLabelOption.put("rowspan", 1);
				tdLabelOption.put("width","15%");
				tdLabelOption.put("customClass", "tdLabel");
				td.put("list", labelList);
				td.put("options", tdLabelOption);
				columnsArray.add(td);
				
				td = getObjByType("td");
				JSONArray childList = new JSONArray();
				JSONObject tdOption = new JSONObject();
				tdOption.put("colspan", 1);
				tdOption.put("rowspan", 1);
				td.put("list", childList);
				td.put("options", tdOption);
				
				columnsArray.add(td);
			}
			
			vo.setFormArray(result);
		}
	}

	private LambdaQueryWrapper<Form> buildQueryWrapper(FormBo bo) {
		Map<String, Object> params = bo.getParams();
		LambdaQueryWrapper<Form> lqw = Wrappers.lambdaQuery();
		lqw.eq(bo.getParentId() != null, Form::getParentId, bo.getParentId());
		lqw.like(StringUtils.isNotBlank(bo.getName()), Form::getName, bo.getName());
		lqw.eq(StringUtils.isNotBlank(bo.getCode()), Form::getCode, bo.getCode());
		lqw.eq(bo.getSort() != null, Form::getSort, bo.getSort());
		lqw.eq(StringUtils.isNotEmpty(bo.getStatus()), Form::getStatus, bo.getStatus() );
		lqw.orderByAsc(Form::getSort);
		return lqw;
	}

	/**
	 * 新增合同类型配置
	 */
	@Override
	public Boolean insertByBo(FormBo bo) {
		Form add = BeanUtil.toBean(bo, Form.class);
		if(bo.getJsonArray() != null) {
			add.setJson(bo.getJsonArray().toString());
		}
		//判断当前合同的上级层数，合同类型不能超过三层
		if(bo.getParentId() != null && !ROOT_NODE.equals(bo.getParentId())){
			Form parentForm = this.baseMapper.selectById(bo.getParentId());
			if(parentForm != null && parentForm.getParentId() != null && !ROOT_NODE.equals(bo.getParentId())) {
				Form superParent = this.baseMapper.selectById(parentForm.getParentId());
				if(parentForm != null && superParent !=null &&superParent.getParentId() != null && !(superParent.getParentId() == 0)) {
					throw new ServiceException("合同分类最多支持三级分类");
				}
			}
		}
		
		validEntityBeforeSave(add);
		boolean flag = baseMapper.insert(add) > 0;
		if (flag) {
			bo.setId(add.getId());
		}
		return flag;
	}

	/**
	 * 修改合同类型配置
	 */
	@Override
	public Boolean updateByBo(FormBo bo) {
		// 只允许修改排序和parentId
		Form update = this.baseMapper.selectById(bo.getId());
		update.setParentId(bo.getParentId());
		update.setSort(bo.getSort());
		update.setJson(bo.getJsonArray().toString());
		//合同类型配置修改，增加可修改合同类型对应的审批流
		update.setInstanceDefKey(bo.getInstanceDefKey());
		update.setChangeInstanceDefKey(bo.getChangeInstanceDefKey());
		validEntityBeforeSave(update);
		return baseMapper.updateById(update) > 0;
	}

	/**
	 * 保存前的数据校验
	 */
	private void validEntityBeforeSave(Form entity) {
		// 查询数据库是否有同名的字段
		FormBo bo = new FormBo();
		bo.setName(entity.getName());
		List<FormVo> sameNameList = this.queryList(bo);
		if (entity.getId() == null && sameNameList.size() > 0) {
			throw new ServiceException("当前名称已被占用，请输入其他名称");
		}

		// 查询数据库是否有同code的字段
		FormBo bo1 = new FormBo();
		bo1.setCode(entity.getCode());
		List<FormVo> sameKeyList = this.queryList(bo1);
		if (entity.getId() == null && sameKeyList.size() > 0) {
			throw new ServiceException("当前编码已被占用，请输入其他编码");
		}
	}

	/**
	 * 批量删除合同类型配置
	 */
	@Override
	public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
		if (isValid) {
			// 有子分类不允许删除父分类
			LambdaQueryWrapper<Form> lqw = Wrappers.lambdaQuery();
			lqw.in(Form::getParentId, ids);
			Long childCount = this.baseMapper.selectCount(lqw);
			if(childCount > 0) {
				throw new ServiceException("当前合同类型包含子类型，不能进行删除");
			}
		}
		if(ids.size() > 1) {
    		throw new ServiceException("对不起，该模块不支持批量删除");
    	}else {
    		DataDeleteEvent event = new DataDeleteEvent(this, DataDeleteEvent.TABLE_CONTRACT_TYPE, ""+ids.iterator().next());
    		applicationEventPublisher.publishEvent(event);
    	}
		
		return baseMapper.deleteBatchIds(ids) > 0;
	}
	
	@EventListener
	public void deleteFieldListener(DataDeleteEvent event) {
		if(event.getTable().equals(DataDeleteEvent.TABLE_CONTRACT_TYPE_FIELD)) {
			//理论上合同类型不会太多，所以这里直接查询了所有合同类型做了匹配
			List<Form> forms = this.baseMapper.selectList();
			for(Form form : forms) {
				String json = form.getJson();
				if(StringUtils.isNotEmpty(json)) {
					List<String> fields = JsonUtils.parseArray(json, String.class);
					
					for(String s:fields) {
						if(s.equals(event.getId())) {
							throw new ServiceException("删除失败，该元素已经被使用");
						}
					}
				}
			}
		}
	}
}
