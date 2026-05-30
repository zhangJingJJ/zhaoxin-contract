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

package com.ruoyi.base.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.List;

@Data 
public class Pagination extends Page{
    private long pageSize=20;
    private long maxPageSize = 50;
    private String sort="desc";
    private String sidx="";
    private long currentPage=1;

    @JsonIgnore
    private long total;
    @JsonIgnore
    private long records;
    @JsonIgnore
    private long offset;

    public <T> List<T> setData(List<T> data, long records) {
        this.total = records;
        return data;
    }
    
    public void setPageSize(long size) {
    	if(size>maxPageSize) {
    		this.pageSize = maxPageSize;
    	}else {
    		this.pageSize = size;
    	}
    }
    
    public long getOffset() {
    	if(pageSize*(currentPage-1)>0) {
    		return pageSize*(currentPage-1);
    	}else {
    		return 0;
    	}
    }
}
