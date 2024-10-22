package com.ruoyi.report.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.excel.util.DateUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.helper.DataBaseHelper;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.report.mapper.ReportMapper;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 履约进度报表
 */
@Validated
@Api(value = "履约进度报表", tags = {"履约进度报表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/fulfilReport")
public class FulfilReportController extends BaseController {

    @Autowired
    private ReportMapper reportMapper;

    /**
     * 查询合同台账
     * 
     * @return
     * @throws ParseException
     */
    @ApiOperation("查询合同台账")
    @SaCheckPermission("contract:report:list")
    @PostMapping("/income")
    public R<Map<String, Object>> income(@RequestBody JSONObject query) throws ParseException {
        String currency = query.getString("currency");
        String date = query.getString("year");
        Date beginDate = DateUtils.parseDate(date + "-01-01 00:00:00", "yyyy-MM-dd HH:mm:ss");
        Date endDate = DateUtils.parseDate(date + "-12-31 23:59:59", "yyyy-MM-dd HH:mm:ss");
        List<ArrayList> contractType = query.getJSONArray("contractType").toJavaList(ArrayList.class);
        List<String> searchArray = new ArrayList<String>();
        for (ArrayList s : contractType) {
            searchArray.add(JsonUtils.toJsonString(s));
        }

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());

        QueryWrapper lqw = Wrappers.query();
        lqw.ge("a.effective_time", beginDate);
        lqw.le("a.effective_time", endDate);
        lqw.eq("a.currency", currency);
        lqw.in("a.contract_status", status);
        lqw.eq("a.inouttype", ContractEnums.inoutType.income.getIndex());
        lqw.in(searchArray.size() > 0, "a.contract_type", searchArray);

        // 查询收入合同数量
        long num = reportMapper.getContractNum(lqw);

        // 查询收入合同金额
        long total = reportMapper.getContractTotalMoney(lqw);

        // 查询月度金额
        List<Map<String, Object>> monthMoney = reportMapper.getMoneyByMonth(lqw);
        // 查询月合同数
        List<Map<String, Object>> monthNum = reportMapper.getNumByMonth(lqw);

        // 查询月度履约金额
        QueryWrapper wrapper = Wrappers.query();
        wrapper.ge("d.effective_time", beginDate);
        wrapper.le("d.effective_time", endDate);
        wrapper.eq("d.currency", currency);
        wrapper.in("d.contract_status", status);
        wrapper.eq("d.inouttype", ContractEnums.inoutType.income.getIndex());
        wrapper.eq("t.task_status", "2"); // 已完成
        wrapper.eq("t.type", "task");// 只计算履约任务，不计算节点
        wrapper.eq("t.TASK_TYPE", ContractEnums.inoutType.income.getIndex());
        wrapper.in(searchArray.size() > 0, "d.contract_type", searchArray);
        List<Map<String, Object>> monthPayMoney = reportMapper.getFulfilMoneyByMonth(wrapper);

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("incomeNum", num);
        result.put("incomeTotal", getNumberWanTwo(new BigDecimal(total)));
        result.put("incomeMonthNum", getNumberList(monthNum));
        result.put("incomeMonthMoney", getMoneyList(monthMoney));
        result.put("incomeMonthFulfilMoney", getMoneyList(monthPayMoney));
        return R.ok(result);
    }

    /**
     * 查询合同台账
     * 
     * @return
     * @throws ParseException
     */
    @ApiOperation("查询合同台账")
    @SaCheckPermission("contract:report:list")
    @PostMapping("/expense")
    public R<Map<String, Object>> expense(@RequestBody JSONObject query) throws ParseException {
        String currency = query.getString("currency");
        String date = query.getString("year");
        Date beginDate = DateUtils.parseDate(date + "-01-01 00:00:00", "yyyy-MM-dd HH:mm:ss");
        Date endDate = DateUtils.parseDate(date + "-12-31 23:59:59", "yyyy-MM-dd HH:mm:ss");
        List<ArrayList> contractType = query.getJSONArray("contractType").toJavaList(ArrayList.class);
        List<String> searchArray = new ArrayList<String>();
        for (ArrayList s : contractType) {
            searchArray.add(JsonUtils.toJsonString(s));
        }

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
        status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
        status.add(ContractEnums.ContractStatusEnums.done.getIndex());

        QueryWrapper lqw = Wrappers.query();
        lqw.ge("a.effective_time", beginDate);
        lqw.le("a.effective_time", endDate);
        lqw.eq("a.currency", currency);
        lqw.in("a.contract_status", status);
        lqw.eq("a.inouttype", ContractEnums.inoutType.expense.getIndex());
        lqw.in(searchArray.size() > 0, "a.contract_type", searchArray);

        // 查询收入合同数量
        long num = reportMapper.getContractNum(lqw);

        // 查询收入合同金额
        long total = reportMapper.getContractTotalMoney(lqw);

        // 查询月合同数
        List<Map<String, Object>> monthNum = reportMapper.getNumByMonth(lqw);

        // 查询月度金额
        List<Map<String, Object>> monthMoney = reportMapper.getMoneyByMonth(lqw);

        // 查询月度履约金额
        QueryWrapper wrapper = Wrappers.query();
        wrapper.ge("d.effective_time", beginDate);
        wrapper.le("d.effective_time", endDate);
        wrapper.eq("d.currency", currency);
        wrapper.in("d.contract_status", status);
        wrapper.eq("d.inouttype", ContractEnums.inoutType.expense.getIndex());
        wrapper.eq("t.task_status", "2"); // 已完成
        wrapper.eq("t.type", "task");// 只计算履约任务，不计算节点
        wrapper.eq("t.TASK_TYPE", ContractEnums.inoutType.expense.getIndex());
        wrapper.in(searchArray.size() > 0, "d.contract_type", searchArray);
        List<Map<String, Object>> monthPayMoney = reportMapper.getFulfilMoneyByMonth(wrapper);

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("expenseNum", num);
        result.put("expenseTotal", getNumberWanTwo(new BigDecimal(total)));
        result.put("expenseMonthNum", getNumberList(monthNum));
        result.put("expenseMonthMoney", getMoneyList(monthMoney));
        result.put("expenseMonthFulfilMoney", getMoneyList(monthPayMoney));
        return R.ok(result);
    }

    private List<String> getMoneyList(List<Map<String, Object>> monthMoney) {
        List<String> result = new ArrayList<String>();
        List<String> resultKeys = new ArrayList<String>();
        resultKeys.add("01");
        resultKeys.add("02");
        resultKeys.add("03");
        resultKeys.add("04");
        resultKeys.add("05");
        resultKeys.add("06");
        resultKeys.add("07");
        resultKeys.add("08");
        resultKeys.add("09");
        resultKeys.add("10");
        resultKeys.add("11");
        resultKeys.add("12");

        for (String resultKey : resultKeys) {
            boolean added = false;
            for (Map<String, Object> data : monthMoney) {
                String key = "";
                if (DataBaseHelper.isMySql()) {
                    key = data.get("MONTH").toString();
                    if (key.length() == 1) {
                        key = "0" + key;
                    }
                    String money = getNumberWanTwo((BigDecimal)data.get("MONEY"));
                    if (key.equals(resultKey)) {
                        added = true;
                        result.add(money);
                    }
                } else {
                    key = data.get("MONTH").toString().substring(4);
                    String money = getNumberWanTwo((BigDecimal)data.get("MONEY"));
                    if (key.equals(resultKey)) {
                        added = true;
                        result.add(money);
                    }
                }
            }
            if (!added) {
                result.add("0");
            }
        }

        return result;
    }

    private Object getNumberList(List<Map<String, Object>> monthNum) {
        List<String> result = new ArrayList<String>();
        List<String> resultKeys = new ArrayList<String>();
        resultKeys.add("01");
        resultKeys.add("02");
        resultKeys.add("03");
        resultKeys.add("04");
        resultKeys.add("05");
        resultKeys.add("06");
        resultKeys.add("07");
        resultKeys.add("08");
        resultKeys.add("09");
        resultKeys.add("10");
        resultKeys.add("11");
        resultKeys.add("12");

        for (String resultKey : resultKeys) {
            boolean added = false;
            for (Map<String, Object> data : monthNum) {
                String key = "";
                if (DataBaseHelper.isMySql()) {
                    key = data.get("MONTH").toString();
                    if (key.length() == 1) {
                        key = "0" + key;
                    }
                    String num = data.get("NUM").toString();
                    if (key.equals(resultKey)) {
                        added = true;
                        result.add(num);
                    }
                } else {
                    key = data.get("MONTH").toString().substring(4);
                    String num = ((BigDecimal)data.get("NUM")).toString();
                    if (key.equals(resultKey)) {
                        added = true;
                        result.add(num);
                    }
                }

            }
            if (!added) {
                result.add("0");
            }
        }

        return result;
    }

    public static String getNumberWanTwo(BigDecimal bigDecimal) {
        // 转换为万元(除以10000)
        BigDecimal decimal = bigDecimal.divide(new BigDecimal("10000"));
        // 保留两位小数
        DecimalFormat formater = new DecimalFormat("0.00");
        // 四舍五入
        formater.setRoundingMode(RoundingMode.HALF_UP);
        // 格式化完成之后得出结果
        String rs = formater.format(decimal);
        return rs;
    }
}
