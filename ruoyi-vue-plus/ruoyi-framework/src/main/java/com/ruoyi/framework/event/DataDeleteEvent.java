package com.ruoyi.framework.event;

import org.springframework.context.ApplicationEvent;

import lombok.Data;

/**
 * 有一些数据表的数据如果被使用了 就不能删除了。
 * 这个事件用于广播数据删除事件，用到该数据的地方负责校验是否能删除
 * @author huibi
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
