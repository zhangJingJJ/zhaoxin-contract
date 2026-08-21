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

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import cn.hutool.core.date.DateUtil;

public class StatDateUtil {
    /**
     * 起止日期改成时间戳
     * 
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 时间戳的结果集
     */
    public static List<Long> getStartAndEndDate(String startDate, String endDate) {
        Date start = DateUtil.parse(startDate, "yyyy-MM-dd");
        Date end = DateUtil.parse(endDate, "yyyy-MM-dd");
        end.setHours(23);
        end.setMinutes(59);
        end.setSeconds(59);
        return Arrays.asList(start.getTime(), end.getTime());
    }

    public static List<Long> getNowYear() {
        Date now = new Date();
        Date start = DateUtil.beginOfYear(now);
        return Arrays.asList(start.getTime(), now.getTime());
    }

    public static List<Long> getLastYear() {
        Date now = new Date();
        Date end = DateUtil.offsetMonth(now, -12);
        Date start = DateUtil.beginOfYear(end);
        return Arrays.asList(start.getTime(), end.getTime());
    }

    /**
     * 获取俩个时间段中间所有的月份
     * 
     * @param startDate
     * @param endDate
     * @return 月份的合集
     */
    public static List<String> getMonths(String startDate, String endDate) {
        List<String> months = new ArrayList<>();
        Date start = DateUtil.parse(startDate, "yyyy-MM-dd");
        Date end = DateUtil.parse(endDate, "yyyy-MM-dd");
        Date date = start;
        while (date.before(end)) {
            String month = DateUtil.format(date, "yyyyMM");
            months.add(month);
            date = DateUtil.offsetMonth(date, 1);
        }
        return months;
    }

    /**
     * 除法，并计算率
     * 
     * @param count
     * @param lastCount
     * @return
     */
    public static BigDecimal getDiv(BigDecimal count, BigDecimal lastCount) {
        BigDecimal betCount = count.subtract(lastCount);
        if (lastCount.doubleValue() == 0 || betCount.doubleValue() == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal c = betCount.multiply(BigDecimal.valueOf(100)).divide(lastCount, RoundingMode.HALF_UP);
        c.setScale(1);
        return c;
    }
}
