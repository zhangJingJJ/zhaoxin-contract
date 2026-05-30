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

package cn.afterturn.easypoi.excel.entity.params;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.CellStyle;

import java.io.Serializable;
import java.util.Stack;

/**
 * 模板for each是的参数
 *
 * @author JueYue
 * 2015年4月29日 下午9:22:48
 */
@Data
public class ExcelForEachParams implements Serializable {

    /**
     *
     */
    private static final long          serialVersionUID = 1L;
    /**
     * key
     */
    private              String        name;
    /**
     * key
     */
    private              Stack<String> tempName;
    /**
     * 模板的cellStyle
     */
    private              CellStyle     cellStyle;
    /**
     * 行高
     */
    private              short         height;
    /**
     * 列宽(仅横向遍历支持)
     */
    private              int           width;
    /**
     * 常量值
     */
    private              String        constValue;
    /**
     * 列合并
     */
    private              int           colspan          = 1;
    /**
     * 行合并
     */
    private              int           rowspan          = 1;
    /**
     * 行合并
     */
    private              boolean       collectCell;
    /**
     * 需要统计
     */
    private              boolean       needSum;

    public ExcelForEachParams() {

    }

    public ExcelForEachParams(String name, CellStyle cellStyle, short height) {
        this.name = name;
        this.cellStyle = cellStyle;
        this.height = height;
    }

    public ExcelForEachParams(String name, CellStyle cellStyle, short height, boolean needSum) {
        this.name = name;
        this.cellStyle = cellStyle;
        this.height = height;
        this.needSum = needSum;
    }


    public void addConstValue(int num) {
        if (StringUtils.isNotEmpty(constValue)) {
            this.constValue = Integer.parseInt(constValue) + 1 + "";
        }
    }
}
