package com.ruoyi.conf.service;

import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.CounterpartEvaluateBo;
import com.ruoyi.conf.domain.vo.CounterpartEvaluateVo;

public interface ICounterpartEvaluateService {
    /**
     * 检索评估数据
     * @param bo
     * @return
     */
    List<CounterpartEvaluateVo> queryList(CounterpartEvaluateBo bo);
    
    /**
     * 分页查询评估数据
     * @param bo
     * @param pageQuery
     * @return
     */
    TableDataInfo<CounterpartEvaluateVo> queryPageList(CounterpartEvaluateBo bo, PageQuery pageQuery);

    /**
     * 更新评估数据
     * @param bo
     * @return
     */
    Boolean updateByBo(CounterpartEvaluateBo bo);

}
