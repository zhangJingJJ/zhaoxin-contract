package com.ruoyi.conf.domain;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 当前时间处于的提醒状态对象
 *
 * @author xiaolei
 * @date 2022-07-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CurrentOverdueRemind {
    private String overlevel;
    private String overColor;
    private Date taskStartTime;
    private Date overStartTime;
    private Date overEndTime;
}
