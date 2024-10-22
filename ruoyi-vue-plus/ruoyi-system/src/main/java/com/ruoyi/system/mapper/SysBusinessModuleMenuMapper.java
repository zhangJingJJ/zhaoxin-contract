package com.ruoyi.system.mapper;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.system.domain.SysBusinessModule;
import com.ruoyi.system.domain.SysBusinessModuleMenu;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 租户模块Mapper接口
 *
 * @author pengju.liao
 * @date 2022-03-21
 */
public interface SysBusinessModuleMenuMapper extends BaseMapperPlus<SysBusinessModuleMenuMapper, SysBusinessModuleMenu, SysBusinessModuleMenu> {

    List<Long> selectMenuListByModuleId(@Param("moduleId") Long moduleId);
}
