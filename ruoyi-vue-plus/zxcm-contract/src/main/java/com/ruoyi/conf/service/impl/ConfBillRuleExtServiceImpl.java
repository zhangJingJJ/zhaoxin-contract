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

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.excel.util.DateUtils;
import com.alibaba.excel.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.conf.domain.ConfBillRule;
import com.ruoyi.conf.domain.ConfBillRuleExt;
import com.ruoyi.conf.mapper.ConfBillRuleExtMapper;
import com.ruoyi.conf.service.IConfBillRuleExtService;
import com.ruoyi.conf.util.PadUtil;

@Service
public class ConfBillRuleExtServiceImpl implements IConfBillRuleExtService {
    @Autowired
    private ConfBillRuleExtMapper baseMapper;

    @Override
    public String getBillNumber(String type, String typeKey, Map<String, String> param, ConfBillRule entity) {
        
        if(StringUtils.isEmpty(typeKey)) {
            throw new ServiceException("生成扩展编号的参数不全，请检查编号规则的设置");
        }
        
        //查询是否有当前的编号
        LambdaQueryWrapper<ConfBillRuleExt> wrapper = new LambdaQueryWrapper<ConfBillRuleExt>();
        wrapper.eq(ConfBillRuleExt::getType, type);
        wrapper.eq(ConfBillRuleExt::getTypeKey, typeKey);
        wrapper.eq(ConfBillRuleExt::getCode, entity.getCode());
        List<ConfBillRuleExt> exts = this.baseMapper.selectList(wrapper);
        
        if (exts.size() == 0) {
            ConfBillRuleExt ext = new ConfBillRuleExt();
            ext.setType(type);
            ext.setTypeKey(typeKey);
            ext.setThisNumber(1l);
            ext.setStartNumber(1l);
            ext.setThisNumberDate(new Date());
            ext.setNumberLength(entity.getNumberLength());
            ext.setCode(entity.getCode());
            this.baseMapper.insert(ext);
            return PadUtil.padRight("1",
                entity.getNumberLength().intValue(), '0');
        } else if(exts.size() == 1) {
            ConfBillRuleExt ext = exts.get(0);
            
            ext.setThisNumber(ext.getThisNumber() + 1);
            ext.setThisNumberDate(new Date());
            this.baseMapper.updateById(ext);
            return PadUtil.padRight(ext.getThisNumber().toString(),
                entity.getNumberLength().intValue(), '0');
        } else {
            throw new ServiceException("查询到多个匹配规则，生成编号失败");
        }
    }
    
    /**
     * 按照指定格式重置流水号
     * @param type
     * @param typeKey
     * @param param
     * @param entity
     * @param updatePattern
     * @return
     */
    @Override
    public String getBillNumberWithResetByPattern(String type, String typeKey, Map<String, String> param, ConfBillRule entity,String updatePattern) {
        
        if(StringUtils.isEmpty(typeKey)) {
            throw new ServiceException("生成扩展编号的参数不全，请检查编号规则的设置");
        }
        
        //查询是否有当前的编号
        LambdaQueryWrapper<ConfBillRuleExt> wrapper = new LambdaQueryWrapper<ConfBillRuleExt>();
        wrapper.eq(ConfBillRuleExt::getType, type);
        wrapper.eq(ConfBillRuleExt::getTypeKey, typeKey);
        wrapper.eq(ConfBillRuleExt::getCode, entity.getCode());
        List<ConfBillRuleExt> exts = this.baseMapper.selectList(wrapper);
        
        if (exts.size() == 0) {
            ConfBillRuleExt ext = new ConfBillRuleExt();
            ext.setType(type);
            ext.setTypeKey(typeKey);
            ext.setThisNumber(1l);
            ext.setStartNumber(1l);
            ext.setThisNumberDate(new Date());
            ext.setNumberLength(entity.getNumberLength());
            ext.setCode(entity.getCode());
            this.baseMapper.insert(ext);
            return PadUtil.padRight("1",
                entity.getNumberLength().intValue(), '0');
        } else if(exts.size() == 1) {
            ConfBillRuleExt ext = exts.get(0);
            
            Date d = ext.getThisNumberDate();
            String oldDayDate = DateUtils.format(d, updatePattern);
            Date currentDate = new Date();
            String thisDayDate = DateUtils.format(currentDate, updatePattern);
            // 处理每日编号重置的功能
            if (!thisDayDate.equals(oldDayDate)) {
                ext.setThisNumber(ext.getStartNumber());
            } else {
                ext.setThisNumber(ext.getThisNumber() + 1);
            }
            ext.setThisNumberDate(currentDate);
            this.baseMapper.updateById(ext);
            return PadUtil.padRight(ext.getThisNumber().toString(),
                entity.getNumberLength().intValue(), '0');
        } else {
            throw new ServiceException("查询到多个匹配规则，生成编号失败");
        }
    }
}
