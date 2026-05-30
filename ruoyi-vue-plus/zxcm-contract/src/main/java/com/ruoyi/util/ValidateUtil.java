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

package com.ruoyi.util;

import java.util.regex.Pattern;

public class ValidateUtil {

    /**
     * 验证是否是金额格式
     * 
     * @param amount 金额字符串
     * @return
     */
    public static boolean isJinE(String amount) {
        // 定义金额格式的正则表达式
        String amountPattern = "^((\\d{3})*(\\.\\d{1,2})?|\\d+)$";
        // 编译正则表达式
        Pattern pattern = Pattern.compile(amountPattern);

        // 验证金额格式是否正确
        boolean isValidAmount = pattern.matcher(amount).matches();

        // // 输出验证结果
        // System.out.println(isValidAmount);
        if (isValidAmount) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String args[]) {
        ValidateUtil.isJinE("0");
        ValidateUtil.isJinE("12");
        ValidateUtil.isJinE("021.1");
        ValidateUtil.isJinE("123123.23");
        ValidateUtil.isJinE("12321321.213");
        ValidateUtil.isJinE("12321321.");
    }
}
