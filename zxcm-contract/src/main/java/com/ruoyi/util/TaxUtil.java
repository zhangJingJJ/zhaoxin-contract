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

import com.ruoyi.common.exception.ServiceException;

/**
 * 税率计算工具类
 * 
 * @author zhaoxinms
 *
 */
public class TaxUtil {

    /**
     * 税率正反计算可能金额完全不一样，这里是以税内价为基础计算
     * 
     * @param tax 税率
     * @param amount 金额
     * @param taxAmount 纳税金额
     * @param taxExcludedAmount 纳税后的金额
     * @return 验证是否通过，通过true，否则false
     * @throws IllegalAccessException
     */
    public static boolean validate(String tax, String amount, String taxAmount, String taxExcludedAmount)
        throws IllegalAccessException {
        // 税率不能大于100，付款比例不能大于100
        float taxF = Float.valueOf(tax);
        if (taxF > 200 || taxF < 0) {
            throw new ServiceException("税率错误，目前最大只支持200%税率");
        }

        String addAmount = CalculationUtil.add(taxAmount, taxExcludedAmount);
        if (CalculationUtil.compareTo(addAmount, amount, 0, 0) == 0) {
            return true;
        } else {
            return false;
        }

        // String realTax = CalculationUtil.divide(tax, "100", 4);
        // String calcTaxExcludedAmount = CalculationUtil.divide(amount,
        // CalculationUtil.add("1", realTax), 2);
        // String calcTaxAmount = CalculationUtil.subtract(amount, calcTaxExcludedAmount, 2);
        //
        // if (CalculationUtil.compareTo(calcTaxAmount, taxAmount, 0, 0) == 0
        // && CalculationUtil.compareTo(calcTaxExcludedAmount, taxExcludedAmount, 0, 0) == 0) {
        // // 通过
        // return true;
        // } else {
        // // 不通过
        // return false;
        // }
    }

    // /**
    // *
    // * @param tax 税率
    // * @param amount 金额
    // * @param taxAmount 纳税金额
    // * @return
    // * @throws IllegalAccessException
    // */
    // public static boolean validate(String tax, String amount, String taxAmount) throws IllegalAccessException {
    // // 税率不能大于100，付款比例不能大于100
    // float taxF = Float.valueOf(tax);
    // if (taxF > 200 || taxF < 0) {
    // throw new ServiceException("税率错误，目前最大只支持200%税率");
    // }
    //
    // String realTax = CalculationUtil.divide(tax, "100", 4);
    // String calcTaxExcludedAmount = CalculationUtil.divide(amount,
    // CalculationUtil.add("1", realTax), 2);
    // String calcTaxAmount = CalculationUtil.subtract(amount, calcTaxExcludedAmount, 2);
    //
    // if (CalculationUtil.compareTo(calcTaxAmount, taxAmount, 0, 0) == 0) {
    // // 通过
    // return true;
    // } else {
    // // 不通过
    // return false;
    // }
    // }

    public static String getExcludeTaxAmount(String tax, String amount) throws IllegalAccessException {
        // 税率不能大于100，付款比例不能大于100
 //       float taxF = Float.valueOf(tax);
//        if (taxF > 200 || taxF < 0) {
//            throw new ServiceException("税率错误，目前最大只支持200%税率");
//        }

        String realTax = CalculationUtil.divide(tax, "100", 4);
        String calcTaxExcludedAmount = CalculationUtil.divide(amount, CalculationUtil.add("1", realTax), 2);

        return calcTaxExcludedAmount;
    }
    
    public static String getTaxAmount(String tax, String amount) throws IllegalAccessException {
        // 税率不能大于100，付款比例不能大于100
//        float taxF = Float.valueOf(tax);
//        if (taxF > 200 || taxF < 0) {
//            throw new ServiceException("税率错误，目前最大只支持200%税率");
//        }

        String realTax = CalculationUtil.divide(tax, "100", 4);
        return realTax;
    }

}
