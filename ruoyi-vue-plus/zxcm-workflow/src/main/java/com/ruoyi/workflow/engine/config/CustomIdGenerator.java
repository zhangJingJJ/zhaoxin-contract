package com.ruoyi.workflow.engine.config;

import org.activiti.engine.impl.cfg.IdGenerator;

import cn.hutool.core.util.IdUtil;

public class CustomIdGenerator implements IdGenerator{

	@Override
	public String getNextId() {
		return IdUtil.getSnowflake().nextIdStr();
	}

}
