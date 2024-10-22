package com.ruoyi.conf.domain.vo;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 超期提醒视图对象 conf_overdue_remind
 *
 * @author xiaolei
 * @date 2022-07-24
 */
@Data
@ApiModel("超期提醒视图对象")
@ExcelIgnoreUnannotated
public class ConfOverdueRemindVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @ApiModelProperty("主键")
    private String id;

    /**
     * 任务类型
     */
    @ExcelProperty(value = "任务类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_TASK_TYPE")
    @ApiModelProperty("任务类型")
    private Long taskType;

    /**
     * 提醒规则
     */
    @ExcelProperty(value = "提醒规则")
    @ApiModelProperty("提醒规则")
    private String remindRule;

    /**
     * 高级第一个类型
     */
    @ExcelProperty(value = "高级第一个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("高级第一个类型")
    private String highFirstType;

    /**
     * 高级第一个天数
     */
    @ExcelProperty(value = "高级第一个天数")
    @ApiModelProperty("高级第一个天数")
    private Integer highFirstDay;

    /**
     * 高级第二个类型
     */
    @ExcelProperty(value = "高级第二个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("高级第二个类型")
    private String highSecondType;

    /**
     * 高级第二个天
     */
    @ExcelProperty(value = "高级第二个天")
    @ApiModelProperty("高级第二个天")
    private Integer highSecondDay;

    /**
     * 中间第一个类型
     */
    @ExcelProperty(value = "中间第一个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("中间第一个类型")
    private String middleFirstType;

    /**
     * 中间第一个天数
     */
    @ExcelProperty(value = "中间第一个天数")
    @ApiModelProperty("中间第一个天数")
    private Integer middleFirstDay;

    /**
     * 中间第二个类型
     */
    @ExcelProperty(value = "中间第二个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("中间第二个类型")
    private String middleSecondType;

    /**
     * 中间第二个天数
     */
    @ExcelProperty(value = "中间第二个天数")
    @ApiModelProperty("中间第二个天数")
    private Integer middleSecondDay;

    /**
     * 低第一个类型
     */
    @ExcelProperty(value = "低第一个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("低第一个类型")
    private String lowFirstType;

    /**
     * 低第一个天
     */
    @ExcelProperty(value = "低第一个天")
    @ApiModelProperty("低第一个天")
    private Integer lowFirstDay;

    /**
     * 低第二个类型
     */
    @ExcelProperty(value = "低第二个类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "CONF_OVERDUE_REMIND_TYPE")
    @ApiModelProperty("低第二个类型")
    private String lowSecondType;

    /**
     * 低第二个天
     */
    @ExcelProperty(value = "低第二个天")
    @ApiModelProperty("低第二个天")
    private Integer lowSecodeDay;

    private JSONArray remindRuleArray;

    public JSONArray getRemindRuleArray() {
        JSONArray array = new JSONArray();
        if (StringUtils.isEmpty(this.getRemindRule())) {
            JSONObject object = new JSONObject();
            object.put("label", "到期前5天");
            object.put("value", 5);
            array.add(object);

            JSONObject object1 = new JSONObject();
            object1.put("label", "到期前10天");
            object1.put("value", 10);
            array.add(object1);
        } else {
            String[] values = this.getRemindRule().split(";");
            for (int i = 0; i < values.length; i++) {
                String value = values[i];
                String label = "到期前" + value + "天";

                JSONObject object = new JSONObject();
                object.put("label", label);
                object.put("value", value);
                array.add(object);
            }
        }
        return array;
    }
}
