package com.ruoyi.system.service;

import com.ruoyi.system.domain.SysBusinessModule;
import com.ruoyi.system.domain.vo.SysBusinessModuleVo;
import com.ruoyi.system.domain.bo.SysBusinessModuleBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 租户模块Service接口
 *
 * @author pengju.liao
 * @date 2022-03-21
 */
public interface ISysBusinessModuleService {

    /**
     * 查询租户模块
     *
     * @param id 租户模块主键
     * @return 租户模块
     */
    SysBusinessModuleVo queryById(Long id);

    /**
     * 查询租户模块的菜单
     *
     * @param moduleId 租户模块主键
     * @return 租户模块
     */
    List<Long> selectMenuListByModuleId(Long moduleId);

    /**
     * 查询租户模块列表
     *
     * @param sysBusinessModule 租户模块
     * @return 租户模块集合
     */
    TableDataInfo<SysBusinessModuleVo> queryPageList(SysBusinessModuleBo bo, PageQuery pageQuery);

    /**
     * 查询租户模块列表
     *
     * @param sysBusinessModule 租户模块
     * @return 租户模块集合
     */
    List<SysBusinessModuleVo> queryList(SysBusinessModuleBo bo);

    /**
     * 新增租户模块
     *
     * @param sysBusinessModule 租户模块
     * @return 结果
     */
    Boolean insertByBo(SysBusinessModuleBo bo);

    /**
     * 修改租户模块
     *
     * @param sysBusinessModule 租户模块
     * @return 结果
     */
    Boolean updateByBo(SysBusinessModuleBo bo);

    /**
     * 校验并批量删除租户模块信息
     *
     * @param ids     需要删除的租户模块主键集合
     * @param isValid 是否校验,true-删除前校验,false-不校验
     * @return 结果
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
