package com.ruoyi.common.enums.permissionType;

public enum DataPermissionResource {
	 
	/**
	 * 使用说明，这里的index需要和role表的字段名一一对应。 
	 * 系统会使用泛型的方式去读取当前角色配置的权限范围.
	 */
	base("base", "默认"),
	draftPermission("draftPermission", "草拟中的合同权限"), 
	contractPermission("contractPermission", "审批完成的合同权限"), 
	dashboardPermission("dashboardPermission", "仪表盘权限"), 
	collabPermission("collabPermission", "协同权限"), 
	ledgerPermission("ledgerPermission", "台账权限"), 
	stampPermission("stampPermission", "用印权限"), 
	planPermission("planPermission", "计划权限"), 
	comparePermission("comparePermission", "合同比对数据权限"),
	partnerPermission("partnerPermission", "相对方数据权限"),
	workPermission("workPermission", "工作交接数据权限");
	
	private String index;
	private String name;

	DataPermissionResource(String index, String name) {
		this.index = index;
		this.name = name;
	}

	public String getIndex() {
		return index;
	}

	public void setIndex(String index) {
		this.index = index;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
