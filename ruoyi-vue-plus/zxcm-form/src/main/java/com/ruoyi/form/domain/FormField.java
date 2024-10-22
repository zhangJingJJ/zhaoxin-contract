package com.ruoyi.form.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.exception.ServiceException;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 元素管理对象 form_field
 *
 * @author fanhuibin
 * @date 2022-07-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("form_field")
public class FormField extends BaseEntity {

	private static final long serialVersionUID = 1L;
	private static final String INPUT = "1";
	private static final String SELECT = "2";
	private static final String RADIO = "3";
	private static final String CHECKBOX = "4";
	private static final String DATE = "5";
	private static final String SELECT_MULTI = "6";
	private static final String TEXT = "7";
	public static final String TABLE = "8";
	private static final String INT = "9";
	private static final String FLOAT = "a";

	/**
	 * id
	 */
	@TableId(value = "id")
	private Long id;
	/**
	 * 元素名称
	 */
	private String name;
	/**
	 * 元素ID
	 */
	private String keyId;
	/**
	 * 类型
	 */
	private String type;
	/**
	 * 字段的设置
	 */
	private String json;
	/**
	 * 删除标志（0代表存在 2代表删除）
	 */
	@TableLogic
	private String delFlag;
	/**
	 * 租户id
	 */
	private String tenantId;

	@TableField(exist = false)
	private JSONObject showLabel;

	@TableField(exist = false)
	private JSONObject showJson;

	public JSONObject getShowLabel() {
		JSONObject label = JSONUtil.parseObj(json);
		String showName = name;
		if (label.containsKey("required") && label.getByPath("required", Boolean.class)) {
			String requiredText = "<span style='color: #ff6060'>*</span>&nbsp;";
			showName = requiredText + name;
		}

		FieldShow result = new FieldShow();
		result.setType("html");
		result.setKey(keyId + "-label");
		result.setModel(keyId + "-label");

		JSONObject options = JSONUtil.createObj();
		options.putByPath("defaultValue",
				"<div style=\"text-align:center;\">\r\n" + " " + showName + "\r\n" + "</div>");
		options.putByPath("dataBind", false);
		result.setOptions(options);
		return JSONUtil.parseObj(result);
	}

	public JSONObject getShowJson() {
		JSONObject o = JSONUtil.parseObj(json);
		Long min = o.getByPath("min", Long.class);
		Long max = o.getByPath("max", Long.class);
		Long minLength = o.getByPath("minLength", Long.class);
		Long maxLength = o.getByPath("maxLength", Long.class);
		Double maxFloat = o.getByPath("maxFloat", Double.class);
		Double minFloat = o.getByPath("minFloat", Double.class);

		FieldShow result = new FieldShow();
		JSONObject option = JSONUtil.createObj();
		JSONArray array = o.getJSONArray("options");
		JSONArray rules = JSONUtil.createArray();
		JSONObject required = JSONUtil.createObj();
		JSONObject func = new JSONObject();

		for (int i = 0; i < array.size(); i++) {

			array.getJSONObject(i).put("value", array.getJSONObject(i).getStr("label").toString());
		}

		result.setKey(keyId);
		result.setModel(keyId);
		result.setOptions(option);
		result.setRules(rules);
		option.put("width", "100%");
		option.putByPath("dataBind", true);
		
		
		//判断是否设置了必填。
		if (o.containsKey("required") && o.getByPath("required", Boolean.class)) {
			option.putByPath("required", true);
			option.putByPath("requiredMessage", name+"是必填字段");
			
			required.putByPath("required", true);
			required.putByPath("message", name+"是必填字段");
			rules.add(required);
		}
		if (type.equals(INPUT)) {
			result.setType("input");
			option.putByPath("showWordLimit", true);
			option.putByPath("maxlength", maxLength);
			option.put("minlength", minLength);
			option.putByPath("placeholder", "请输入");
			option.putByPath("defaultValue", "");

			// 长度验证
			option.put("validatorCheck", true);
			func.put("func", "if (value.length < " + minLength + ") {    callback('最少输入" + minLength
					+ "个字符')  } else {    callback()  }");
			rules.add(func);
		} else if (type.equals(SELECT)) {
			result.setType("select");
			option.putByPath("placeholder", "请选择");
			option.putByPath("defaultValue", "");
			option.putByPath("options", o.getJSONArray("options"));
		} else if (type.equals(RADIO)) {
			result.setType("radio");
			option.putByPath("defaultValue", "");
			option.putByPath("options", o.getJSONArray("options"));
		} else if (type.equals(CHECKBOX)) {
			result.setType("checkbox");
			option.putByPath("defaultValue", new JSONArray());
			option.putByPath("options", o.getJSONArray("options"));
		} else if (type.equals(DATE)) {
			result.setType("date");
			option.putByPath("placeholder", "请选择");
			// 日期的格式设置
			option.putByPath("format", "yyyy-MM-dd");
		} else if (type.equals(SELECT_MULTI)) {
			result.setType("select");
			option.put("multiple", true);
			option.putByPath("defaultValue", new JSONArray());
			option.putByPath("placeholder", "请选择");
			option.putByPath("options", o.getJSONArray("options"));
		} else if (type.equals(TEXT)) {
			option.putByPath("defaultValue", "");
			result.setType("textarea");
			option.putByPath("type", "textarea");
			option.putByPath("rows", "3");
			option.putByPath("showWordLimit", true);
			option.putByPath("maxlength", maxLength);
			option.putByPath("minlength", minLength);
			option.putByPath("placeholder", "请输入");

			option.put("validatorCheck", true);
			func.put("func", "if (value.length < " + minLength + ") {  callback('最少输入" + minLength
					+ "个字符')  } else {    callback()  }");
			rules.add(func);
		} else if (type.equals(TABLE)) {
			throw new ServiceException("前端组件不支持表格，表格控件需要单独实现");
		} else if (type.equals(INT)) {
			result.setType("number");
			option.put("min", min);
			option.put("max", max);
			option.putByPath("placeholder", "请输入");
			option.putByPath("precision", 0);
			option.putByPath("defaultValue", 0);

		} else if (type.equals(FLOAT)) {
			result.setType("number");
			option.put("min", minFloat);
			option.put("max", maxFloat);
			option.putByPath("placeholder", "请输入");
			option.putByPath("precision", 2);
			option.putByPath("defaultValue", 0);
		}
		return JSONUtil.parseObj(result);
	}
}
