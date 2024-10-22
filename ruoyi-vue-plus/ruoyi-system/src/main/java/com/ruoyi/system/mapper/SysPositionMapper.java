package com.ruoyi.system.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.system.domain.SysPosition;
import com.ruoyi.system.domain.vo.SysPositionVo;

/**
 * 岗位信息
 *
 */
public interface SysPositionMapper extends BaseMapperPlus<SysPositionMapper, SysPosition, SysPositionVo> {

    List<SysPositionVo> getListByUserId(@Param("userId") String userId);
}
