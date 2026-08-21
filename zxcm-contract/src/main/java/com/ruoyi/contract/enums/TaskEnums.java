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

package com.ruoyi.contract.enums;

public class TaskEnums {
	// 付款周期
	public enum PaymentCycleEnums {
		month("month", "按月"), quarter("quarter", "按季"), halfYear("half_year", "按半年"), year("year", "按年");

		private String index;
		private String name;

		PaymentCycleEnums(String index, String name) {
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
	
	/**
	 * 付款状态
	 * @author zhaoxinms
	 *
	 */
	public enum PaymentStatus {
		none("none", "无需付款"),
        toApply("toApply", "待申请"),
        audit("audit", "审批中"),
        fail("fail", "审批不通过"),
        todo("todo", "待付款"),
        done("done","已付款");

		private String index;
		private String name;

		PaymentStatus(String index, String name) {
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
	
	/**
	 *收款状态
	 * @author zhaoxinms
	 *
	 */
	public enum IncomeStatus {
		none("none", "无需收款"), todo("todo", "待收款"), incomeConfirm("incomeConfirm", "已收款"),done("done", "已完成");

		private String index;
		private String name;

		IncomeStatus(String index, String name) {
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

	/**
	 *发票状态
	 * @author zhaoxinms
	 *
	 */
	public enum InvoiceStatus {
		none("none", "无需开票"), todo("todo", "待开票"), done("done", "已开票");

		private String index;
		private String name;

		InvoiceStatus(String index, String name) {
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
}
