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

package com.ruoyi.conf.service.impl;

import java.time.Duration;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.excel.util.DateUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.conf.domain.ConfBillRule;
import com.ruoyi.conf.domain.bo.ConfBillRuleBo;
import com.ruoyi.conf.domain.vo.ConfBillRuleVo;
import com.ruoyi.conf.mapper.ConfBillRuleMapper;
import com.ruoyi.conf.service.IConfBillRuleExtService;
import com.ruoyi.conf.service.IConfBillRuleService;
import com.ruoyi.conf.util.PadUtil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;

/**
 * 编号规则Service业务层处理
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
@RequiredArgsConstructor
@Service
public class ConfBillRuleServiceImpl implements IConfBillRuleService {

    private final ConfBillRuleMapper baseMapper;
    private final IConfBillRuleExtService confBillRuleExtService;
    
    public final String TYPE_STRING = "1";//固定字符串
    public final String TYPE_DATE_yyyyMMdd = "2";//年月日时间
    public final String TYPE_NUMBER_yyyy = "3";//按年重置的流水号
    public final String TYPE_NUMBER_yyyyMM = "4";//按月重置的流水号
    public final String TYPE_NUMBER_yyyyMMdd = "5";//按日重置的流水号
    public final String TYPE_CONTRACT_TYPE = "6";//合同类型编号
    public final String TYPE_DEPT = "8";//起草部门编号
    public final String TYPE_FLOW_CODE = "9";//流程编号
    public final String TYPE_SUBJECT = "subject";//第一个主体编号
    public final String TYPE_DATE_yyyyMM = "time-yyMM";//time-yyMM
    public final String TYPE_DATE_yyyy = "time-yyyy"; //time-yyyy
    public final String TYPE_PARENT_CODE = "relateCode"; //关联合同编号
    public final String TYPE_NUMBER = "number"; //流水号不重置

    /**
     * 查询编号规则
     */
    @Override
    public ConfBillRuleVo queryById(Long id) {
        ConfBillRuleVo vo = baseMapper.selectVoById(id);
        vo.setRuleArray(JSONUtil.parseArray(vo.getRule()));
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询编号规则列表
     */
    @Override
    public TableDataInfo<ConfBillRuleVo> queryPageList(ConfBillRuleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ConfBillRule> lqw = buildQueryWrapper(bo);
        Page<ConfBillRuleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        for (ConfBillRuleVo vo : result.getRecords()) {
            vo.setRuleArray(JSONUtil.parseArray(vo.getRule()));
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询编号规则列表
     */
    @Override
    public List<ConfBillRuleVo> queryList(ConfBillRuleBo bo) {
        LambdaQueryWrapper<ConfBillRule> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ConfBillRule> buildQueryWrapper(ConfBillRuleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfBillRule> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), ConfBillRule::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), ConfBillRule::getCode, bo.getCode());
        lqw.eq(StringUtils.isNotBlank(bo.getRule()), ConfBillRule::getRule, bo.getRule());
        lqw.eq(bo.getThisNumber() != null, ConfBillRule::getThisNumber, bo.getThisNumber());
        lqw.eq(bo.getStartNumber() != null, ConfBillRule::getStartNumber, bo.getStartNumber());
        lqw.eq(bo.getNumberLength() != null, ConfBillRule::getNumberLength, bo.getNumberLength());
        lqw.eq(StringUtils.isNotBlank(bo.getNumberType()), ConfBillRule::getNumberType, bo.getNumberType());
        lqw.eq(bo.getThisNumberDate() != null, ConfBillRule::getThisNumberDate, bo.getThisNumberDate());
        lqw.orderByDesc(ConfBillRule::getUpdateTime);
        return lqw;
    }

    /**
     * 新增编号规则
     */
    @Override
    public Boolean insertByBo(ConfBillRuleBo bo) {
        ConfBillRule add = BeanUtil.toBean(bo, ConfBillRule.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改编号规则
     */
    @Override
    public Boolean updateByBo(ConfBillRuleBo bo) {
        ConfBillRule update = BeanUtil.toBean(bo, ConfBillRule.class);
        if (bo.getRuleArray().size() > 0) {
            // 验证rule的格式
            int runningNumberCount = 0;
            for (int i = 0; i < bo.getRuleArray().size(); i++) {
                JSONObject o = bo.getRuleArray().getJSONObject(i);

                // 文字类型的必须输入string字段
                if (o.getStr("type").equals("1") && StringUtils.isEmpty(o.getStr("string"))) {
                    throw new ServiceException("文本的内容不能为空");
                }
                if (o.getStr("type").equals("3") || o.getStr("type").equals("4") || o.getStr("type").equals("5")) {
                    runningNumberCount++;
                }
            }

            if (runningNumberCount > 1) {
                throw new ServiceException("一个编号中只允许使用一次流水号");
            }
        }

        String rule = bo.getRuleArray().toString();

        update.setRule(rule);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfBillRule entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除编号规则
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public synchronized String getNumber(String enCode, Map<String, String> param) {
        String thisDate = DateUtils.format(new Date(), "yyyyMMdd");
        String deptCode = param.get("deptCode");
        String flowCode = param.get("flowCode");
        String subjectCode = param.get("subjectCode");
        String contractTypeCode = param.get("contractTypeCode");
        String relatedCode = param.get("relatedCode");


        StringBuilder strNumber = new StringBuilder();
        QueryWrapper<ConfBillRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ConfBillRule::getCode, enCode);
        ConfBillRule entity = this.baseMapper.selectOne(queryWrapper);
        
        if (entity != null) {
            // 遍历内容生成编号
            String rule = entity.getRule();
            String numberType = entity.getNumberType();
            JSONArray array = JSONUtil.parseArray(rule);
            for (int i = 0; i < array.size(); i++) {
                JSONObject o = array.getJSONObject(i);

                if (o.getStr("type").equals(TYPE_STRING)) {
                    strNumber.append(o.getStr("string"));
                } else if (o.getStr("type").equals(TYPE_DATE_yyyyMMdd)) {
                    strNumber.append(thisDate);
                } else if (o.getStr("type").equals(TYPE_NUMBER_yyyy)) {
                    if(numberType.equals("0") ) {
                        Date d = entity.getThisNumberDate();
                        Date currentDate = new Date();
                        String thisYearDate = DateUtils.format(currentDate, "yyyy");
                        String oldYearDate = DateUtils.format(d, "yyyy");
                        // 处理每年编号重置的功能
                        if (!thisYearDate.equals(oldYearDate)) {
                            entity.setThisNumber(entity.getStartNumber());
                        } else {
                            entity.setThisNumber(entity.getThisNumber() + 1);
                        }
                        entity.setThisNumberDate(currentDate);
                        strNumber.append(PadUtil.padRight(String.valueOf(entity.getThisNumber()),
                            entity.getNumberLength().intValue(), '0'));
                    } else {
                      //扩展的流水编号
                        if(numberType.equals("relatedCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, relatedCode, param, entity, "yyyy");
                            strNumber.append(value);
                        } else if(numberType.equals("subjectCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, subjectCode, param, entity, "yyyy");
                            strNumber.append(value);
                        } else if(numberType.equals("contractTypeCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, contractTypeCode, param, entity, "yyyy");
                            strNumber.append(value);
                        }
                    }
                } else if (o.getStr("type").equals(TYPE_NUMBER_yyyyMM)) {
                    if(numberType.equals("0") ) {
                        Date d = entity.getThisNumberDate();
                        Date currentDate = new Date();
                        String thisMonthDate = DateUtils.format(currentDate, "yyyyMM");
                        String oldMonthDate = DateUtils.format(d, "yyyyMM");
                        // 处理每月编号重置的功能
                        if (!thisMonthDate.equals(oldMonthDate)) {
                            entity.setThisNumber(entity.getStartNumber());
                        } else {
                            entity.setThisNumber(entity.getThisNumber() + 1);
                        }
                        entity.setThisNumberDate(currentDate);
                        strNumber.append(PadUtil.padRight(String.valueOf(entity.getThisNumber()),
                            entity.getNumberLength().intValue(), '0'));
                    } else {
                      //扩展的流水编号
                        if(numberType.equals("relatedCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, relatedCode, param, entity, "yyyyMM");
                            strNumber.append(value);
                        } else if(numberType.equals("subjectCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, subjectCode, param, entity, "yyyyMM");
                            strNumber.append(value);
                        } else if(numberType.equals("contractTypeCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, contractTypeCode, param, entity, "yyyyMM");
                            strNumber.append(value);
                        }
                    }
                } else if (o.getStr("type").equals(TYPE_NUMBER_yyyyMMdd)) {
                    if(numberType.equals("0") ) {
                        Date d = entity.getThisNumberDate();
                        String oldDayDate = DateUtils.format(d, "yyyyMMdd");
                        Date currentDate = new Date();
                        String thisDayDate = DateUtils.format(currentDate, "yyyyMMdd");
                        // 处理每日编号重置的功能
                        if (!thisDayDate.equals(oldDayDate)) {
                            entity.setThisNumber(entity.getStartNumber());
                        } else {
                            entity.setThisNumber(entity.getThisNumber() + 1);
                        }
                        entity.setThisNumberDate(currentDate);
                        strNumber.append(PadUtil.padRight(String.valueOf(entity.getThisNumber()),
                            entity.getNumberLength().intValue(), '0'));
                    } else {
                      //扩展的流水编号
                        if(numberType.equals("relatedCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, relatedCode, param, entity, "yyyyMMdd");
                            strNumber.append(value);
                        } else if(numberType.equals("subjectCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, subjectCode, param, entity, "yyyyMMdd");
                            strNumber.append(value);
                        } else if(numberType.equals("contractTypeCode")) {
                            String value = confBillRuleExtService.getBillNumberWithResetByPattern(numberType, contractTypeCode, param, entity, "yyyyMMdd");
                            strNumber.append(value);
                        }
                    }
                } else if (o.getStr("type").equals(TYPE_DEPT)) {
                    if (StringUtils.isEmpty(deptCode)) {
                        throw new ServiceException("部门编码不能为空");
                    }
                    strNumber.append(deptCode);
                } else if (o.getStr("type").equals(TYPE_FLOW_CODE)) {
                    if (StringUtils.isEmpty(flowCode)) {
                        throw new ServiceException("流程编码不能为空");
                    }
                    strNumber.append(flowCode);
                } else if (o.getStr("type").equals(TYPE_CONTRACT_TYPE)) {
                    if (StringUtils.isEmpty(contractTypeCode)) {
                        throw new ServiceException("合同类型编码不能为空");
                    }
                    strNumber.append(contractTypeCode);
                } else if (o.getStr("type").equals(TYPE_SUBJECT)) {
                    if (StringUtils.isEmpty(subjectCode)) {
                        throw new ServiceException("签约主体编号不能为空");
                    }
                    strNumber.append(subjectCode);
                } else if (o.getStr("type").equals(TYPE_DATE_yyyyMM)) {
                    String yyyyMM = DateUtils.format(new Date(), "yyyyMM");
                    strNumber.append(yyyyMM);
                } else if (o.getStr("type").equals(TYPE_DATE_yyyy)) {
                    String yyyy = DateUtils.format(new Date(), "yyyy");
                    strNumber.append(yyyy);
                } else if (o.getStr("type").equals(TYPE_PARENT_CODE)) {
                    if (StringUtils.isEmpty(relatedCode)) {
                        throw new ServiceException("关联合同编号不能为空");
                    }
                    strNumber.append(relatedCode);
                } else if (o.getStr("type").equals(TYPE_NUMBER)) {
                    if(numberType.equals("0") ) {
                        //默认的编号流水
                        entity.setThisNumber(entity.getThisNumber() + 1);
                        entity.setThisNumberDate(new Date());
                    } else {
                        //扩展的流水编号
                        if(numberType.equals("relatedCode")) {
                            String value = confBillRuleExtService.getBillNumber(numberType, relatedCode, param, entity);
                            strNumber.append(value);
                        } else if(numberType.equals("subjectCode")) {
                            String value = confBillRuleExtService.getBillNumber(numberType, subjectCode, param, entity);
                            strNumber.append(value);
                        } else if(numberType.equals("contractTypeCode")) {
                            String value = confBillRuleExtService.getBillNumber(numberType, contractTypeCode, param, entity);
                            strNumber.append(value);
                        }
                    }
                }
            }

            this.baseMapper.updateById(entity);
        } else {
            strNumber.append("单据规则不存在");
        }
        return strNumber.toString();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public String getBillNumber(String enCode, Map<String, String> params, boolean isCache) {
        if (params == null) {
            params = new HashMap<String, String>();
        }
        String strNumber;
        if (isCache == true) {
            String thisDate = DateUtils.format(new Date(), "yyyyMMdd");
            String cacheKey = "BILLRULE_" + LoginHelper.getUserId() + enCode + thisDate;

            if (!RedisUtils.hasKey(cacheKey)) {
                strNumber = this.getNumber(enCode, params);
                RedisUtils.setCacheObject(cacheKey, strNumber, Duration.ofHours(24));
            } else {
                strNumber = RedisUtils.getCacheObject(cacheKey).toString();
            }
        } else {
            strNumber = this.getNumber(enCode, params);
        }
        return strNumber;
    }

    @Override
    public void useBillNumber(String enCode) {
        String thisDate = DateUtils.format(new Date(), "yyyyMMdd");
        String cacheKeyPrefix = "BILLRULE_" + LoginHelper.getUserId() + enCode + thisDate;
        boolean result = RedisUtils.deleteObject(cacheKeyPrefix);
    }
}
