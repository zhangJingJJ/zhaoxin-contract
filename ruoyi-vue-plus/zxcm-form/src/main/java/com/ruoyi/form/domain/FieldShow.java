package com.ruoyi.form.domain;

import java.util.Map;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import lombok.Data;

@Data
public class FieldShow {
	private String name;
	private String key;
	private String model;
	private String type;
	private JSONObject options;
	private JSONArray rules;
}
