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

package cn.afterturn.easypoi.entity;

import lombok.Data;

/**
 * 特殊符号
 *
 * @author JueYue
 * @date 2021-03-21-3-16
 * @since 1.0
 */
@Data
public class SpecialSymbolsEntity {

    public static final SpecialSymbolsEntity CHECKMARK = new SpecialSymbolsEntity("对号", "\u0050");
    public static final SpecialSymbolsEntity CHECKMARK_BOX = new SpecialSymbolsEntity("方框对号", "\u0052");
    public static final SpecialSymbolsEntity CROSS = new SpecialSymbolsEntity("叉号", "\u00CD");
    public static final SpecialSymbolsEntity CROSS_BOX = new SpecialSymbolsEntity("方框叉号", "\u0053");
    public static final SpecialSymbolsEntity CROSS_CIRCLE = new SpecialSymbolsEntity("圆圈叉号", "\u0055");
    public static final SpecialSymbolsEntity CROSS_BOLD = new SpecialSymbolsEntity("叉号加粗", "\u00CE");
    public static final SpecialSymbolsEntity SMALL_BOX = new SpecialSymbolsEntity("小方框", "\u002A");
    public static final SpecialSymbolsEntity BIG_BOX = new SpecialSymbolsEntity("大方框", "\u00A3");

    private String font;
    private String unicode;
    private String name;


    public SpecialSymbolsEntity(String name, String unicode) {
        this.name = name;
        this.unicode = unicode;
        this.font = "Wingdings 2";
    }

    public SpecialSymbolsEntity(String name, String unicode, String font) {
        this.name = name;
        this.unicode = unicode;
        this.font = font;
    }
}
