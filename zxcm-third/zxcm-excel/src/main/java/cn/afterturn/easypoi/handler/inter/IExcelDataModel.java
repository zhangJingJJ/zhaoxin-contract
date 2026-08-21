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

package cn.afterturn.easypoi.handler.inter;

/**
 * Excel 本身数据文件
 * @author by jueyue on 18-4-8.
 */
public interface IExcelDataModel {

    /**
     * 获取行号
     * @return
     */
    public Integer getRowNum();

    /**
     *  设置行号
     * @param rowNum
     */
    public void setRowNum(Integer rowNum);

}
