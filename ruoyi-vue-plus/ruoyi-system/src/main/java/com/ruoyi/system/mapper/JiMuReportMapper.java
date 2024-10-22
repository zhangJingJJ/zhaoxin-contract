package com.ruoyi.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultType;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;
import java.util.List;

/**
 * 积木报表公用接口
 *
 * @author pengju.liao
 * @date 2022/3/27
 */
public interface JiMuReportMapper {
    @Select({"${sql}"})
    @ResultType(ArrayList.class)
    List executeQuery(@Param("sql") String sql);
}
