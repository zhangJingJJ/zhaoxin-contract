package com.ruoyi.conf.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.conf.domain.CounterpartEvaluate;
import com.ruoyi.conf.domain.bo.CounterpartEvaluateBo;
import com.ruoyi.conf.domain.vo.CounterpartEvaluateVo;

public interface CounterpartEvaluateMapper
    extends BaseMapperPlus<CounterpartEvaluateMapper, CounterpartEvaluate, CounterpartEvaluateVo> {

    @DataPermission(value = {@DataColumn(key = "userId", value = "c.contract_charge_id")},
        resource = DataPermissionResource.ledgerPermission)
    Page<CounterpartEvaluateVo> selectAllPage(Page page, @Param("ew") CounterpartEvaluateBo bo);

    /**
     * 获取相对方的平均分
     * 
     * @param partnerId
     */
    @Select("SELECT ROUND(AVG(total),1) from  conf_counterpart_evaluate where status = '1' and contract_counterpart_id = ${partnerId}")
    public String getAvg(@Param("partnerId") String partnerId);

    /*
     * *
     *
     * @Author LL
     * 
     * @Description 统计采购次数
     * 
     * @Date 8:56 2023/6/30
     * 
     * @Param []
     * 
     * @return java.lang.Integer
     **/
    Integer countNum(@Param("partnerId") String partnerId);
}
