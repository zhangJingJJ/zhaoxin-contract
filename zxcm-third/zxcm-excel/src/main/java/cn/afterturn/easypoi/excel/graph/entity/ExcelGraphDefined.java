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

/**
 * 
 */
package cn.afterturn.easypoi.excel.graph.entity;

import java.util.ArrayList;
import java.util.List;

import cn.afterturn.easypoi.excel.graph.constant.ExcelGraphType;

/**
 * @author xfworld
 * @since 2015-12-30
 * @version 1.0
 * 
 */
public class ExcelGraphDefined implements ExcelGraph
{
	private ExcelGraphElement category;
	public List<ExcelGraphElement> valueList= new ArrayList<>();
	public List<ExcelTitleCell> titleCell= new ArrayList<>();
	private Integer graphType=ExcelGraphType.LINE_CHART;
	public List<String> title= new ArrayList<>();
	
	@Override
    public ExcelGraphElement getCategory()
	{
		return category;
	}
	public void setCategory(ExcelGraphElement category)
	{
		this.category = category;
	}
	@Override
    public List<ExcelGraphElement> getValueList()
	{
		return valueList;
	}
	public void setValueList(List<ExcelGraphElement> valueList)
	{
		this.valueList = valueList;
	}

	@Override
    public Integer getGraphType()
	{
		return graphType;
	}
	public void setGraphType(Integer graphType)
	{
		this.graphType = graphType;
	}
	@Override
    public List<ExcelTitleCell> getTitleCell()
	{
		return titleCell;
	}
	public void setTitleCell(List<ExcelTitleCell> titleCell)
	{
		this.titleCell = titleCell;
	}
	@Override
    public List<String> getTitle()
	{
		return title;
	}
	public void setTitle(List<String> title)
	{
		this.title = title;
	}
	
	
	
}
