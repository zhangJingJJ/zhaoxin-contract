package com.ruoyi.conf.service;

import com.ruoyi.conf.domain.ConfBillRule;
import com.ruoyi.conf.domain.ConfBillRuleExt;
import com.ruoyi.conf.domain.vo.ConfBillRuleExtVo;
import com.ruoyi.conf.domain.bo.ConfBillRuleExtBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 编号扩展Service接口
 *
 * @author yueyang
 * @date 2024-06-24
 */
public interface IConfBillRuleExtService {
    /**
     * 流水号不重置
     * @param type 以哪个字段为基础生成子编号
     * @param typeKey 这个字段的值是多少
     * @param param 生成编号的全部参数
     * @param entity
     * @return
     */
    String getBillNumber(String type, String typeKey, Map<String, String> param, ConfBillRule entity);

    /**
     * 按照指定格式重置流水号
     * @param type
     * @param typeKey
     * @param param
     * @param entity
     * @param updatePattern
     * @return
     */
    String getBillNumberWithResetByPattern(String type, String typeKey, Map<String, String> param, ConfBillRule entity,
        String updatePattern);
}
