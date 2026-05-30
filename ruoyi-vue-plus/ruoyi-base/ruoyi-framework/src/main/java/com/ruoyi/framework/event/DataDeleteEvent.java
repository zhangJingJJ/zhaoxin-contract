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

package com.ruoyi.framework.event;

import org.springframework.context.ApplicationEvent;

import lombok.Data;

/**
 * 有一些数据表的数据如果被使用了 就不能删除了。
 * 这个事件用于广播数据删除事件，用到该数据的地方负责校验是否能删除
 * @author zhaoxinms
 *
 */ 
@Data
public class DataDeleteEvent extends ApplicationEvent{

	private String id;
	private String table;
	public static String TABLE_CONTRACT_TYPE = "contractType";
	public static String TABLE_PROJECT = "project";
	public static String TABLE_CONTRACT_TYPE_FIELD = "contractTypeField";
	public static String TABLE_SUBJECT = "subject";
	public static String TABLE_PARTNER = "partner";
	public static String TABLE_ARCHIVE = "archive";
	public static String TABLE_SEAL = "seal";
	public static String TABLE_CONTRACT = "contract";
	
	public DataDeleteEvent(Object source, String table, String id) {
        super(source);
        this.table = table;
        this.id = id;
    }
}
