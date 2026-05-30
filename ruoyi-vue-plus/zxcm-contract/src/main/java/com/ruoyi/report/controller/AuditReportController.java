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
import org.springframework.web.bind.annotation.GetMapping;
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
import com.ruoyi.report.domain.vo.NameCountInfo;
import com.ruoyi.report.mapper.ReportMapper;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * 审签情况报表
 */
@Validated
@Api(value = "审签情况报表报表", tags = {"审签情况报表报表"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/auditReport")
public class AuditReportController extends BaseController {

    @Autowired
    private ReportMapper reportMapper;

    /**
     * 查询审签报表
     * 
     * @return
     * @throws ParseException
     */
    @SuppressWarnings("unchecked")
    @ApiOperation("查询合同审批报表")
    @SaCheckPermission("contract:auditReport:list")
    @PostMapping("/count")
    public R<Map<String, Object>> income(@RequestBody JSONObject query) throws ParseException {

        String date = query.getString("year");
        Date beginDate = DateUtils.parseDate(date + "-01-01 00:00:00", "yyyy-MM-dd HH:mm:ss");
        Date endDate = DateUtils.parseDate(date + "-12-31 23:59:59", "yyyy-MM-dd HH:mm:ss");

        List<ArrayList> contractType = query.getJSONArray("contractType").toJavaList(ArrayList.class);
        List<String> searchArray = new ArrayList<String>();
        for (ArrayList s : contractType) {
            searchArray.add(JsonUtils.toJsonString(s));
        }

        QueryWrapper lqw = Wrappers.query();
        lqw.ge("CONTRACT_APPROVE_PASS_TIME", beginDate);
        lqw.le("CONTRACT_APPROVE_PASS_TIME", endDate);
        lqw.eq("CONTRACT_APPROVE_STATUS", ContractEnums.ApproveStatusEnums.pass.getIndex());
        lqw.in(searchArray.size() > 0, "contract_type", searchArray);

        // 查询审核通过的合同
        long passNum = reportMapper.getAuditContractNum(lqw);

        // 查询审批通过的用时
        long duration = reportMapper.getContractAuditDuration(lqw);

        BigDecimal decimal = new BigDecimal(duration);
        // 保留两位小数
        DecimalFormat formater = new DecimalFormat("0.00");
        // 四舍五入
        formater.setRoundingMode(RoundingMode.HALF_UP);
        // 格式化完成之后得出结果
        String rs = "0";
        if (passNum != 0 && duration != 0) {
            rs = formater.format(
                decimal.divide(new BigDecimal(passNum).multiply(new BigDecimal("60")), 3, RoundingMode.HALF_UP));
        }

        // 查询审核中的合同
        lqw.clear();
        lqw.ge("CONTRACT_APPROVE_APPLY_TIME", beginDate);
        lqw.le("CONTRACT_APPROVE_APPLY_TIME", endDate);
        lqw.eq("CONTRACT_APPROVE_STATUS", ContractEnums.ApproveStatusEnums.progress.getIndex());
        lqw.in(searchArray.size() > 0, "contract_type", searchArray);

        long progressNum = reportMapper.getAuditContractNum(lqw);

        // 查询审核拒绝的合同
        lqw.clear();
        lqw.eq("CONTRACT_APPROVE_STATUS", ContractEnums.ApproveStatusEnums.reject.getIndex());
        lqw.in(searchArray.size() > 0, "contract_type", searchArray);

        long rejectNum = reportMapper.getAuditContractNum(lqw);

        // 查询合同月审批通过数
        lqw.clear();
        lqw.eq("CONTRACT_APPROVE_STATUS", ContractEnums.ApproveStatusEnums.pass.getIndex());
        lqw.ge("CONTRACT_APPROVE_PASS_TIME", beginDate);
        lqw.le("CONTRACT_APPROVE_PASS_TIME", endDate);
        List<Map<String, Object>> monthPassNum = reportMapper.getAuditPassContractNumByMonth(lqw);

        // 查询合同月审批申请数
        lqw.clear();
        lqw.eq("CONTRACT_APPROVE_STATUS", ContractEnums.ApproveStatusEnums.progress.getIndex());
        lqw.ge("CONTRACT_APPROVE_APPLY_TIME", beginDate);
        lqw.le("CONTRACT_APPROVE_APPLY_TIME", endDate);
        List<Map<String, Object>> monthProgressNum = reportMapper.getAuditProgressContractNumByMonth(lqw);

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("passNum", passNum);
        result.put("progressNum", progressNum);
        result.put("duration", rs);
        result.put("rejectNum", rejectNum);
        result.put("monthPassNum", getNumberList(monthPassNum));
        result.put("monthProgressNum", getNumberList(monthProgressNum));
        return R.ok(result);
    }

    @ApiOperation("审批动作统计")
    @SaCheckPermission("contract:auditReport:list")
    @GetMapping("/auditAction")
    public R<List<NameCountInfo>> auditAction(String startDate, String endDate) {

        List<String> status = new ArrayList<String>();
        status.add(ContractEnums.ApproveStatusEnums.pass.getIndex());
        status.add(ContractEnums.ApproveStatusEnums.reject.getIndex());
        QueryWrapper lqw = Wrappers.query();
        lqw.ge("CONTRACT_APPROVE_PASS_TIME", startDate);
        lqw.le("CONTRACT_APPROVE_PASS_TIME", endDate);
        lqw.in("CONTRACT_APPROVE_STATUS", status);
        List<NameCountInfo> list = reportMapper.getContractCountByStatus(lqw);
        return R.ok(list);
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

}
