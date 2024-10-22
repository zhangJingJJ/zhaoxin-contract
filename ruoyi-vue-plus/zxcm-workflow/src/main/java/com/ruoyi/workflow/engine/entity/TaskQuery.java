package com.ruoyi.workflow.engine.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.config.RuoYiConfig;

import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class TaskQuery extends TaskVo{
	private List<String> flowCategory;
	private List<String> businessInstanceId;
	private List<String> contractCodeInstanceId;
	private List<String> excludeInstanceId;
	private String customSql;
}