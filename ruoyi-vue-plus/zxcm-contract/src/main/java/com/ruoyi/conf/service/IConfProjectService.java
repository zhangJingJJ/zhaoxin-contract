package com.ruoyi.conf.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;

/**
 * 项目管理Service接口
 *
 * @author lyyz
 * @date 2022-07-20
 */
public interface IConfProjectService {

    /**
     * 查询项目管理
     */
    ConfProjectVo queryById(String id);

    /**
     * 查询项目管理列表
     */
    TableDataInfo<ConfProjectVo> queryPageList(ConfProjectBo bo, PageQuery pageQuery);

    /**
     * 查询项目管理列表
     */
    List<ConfProjectVo> queryList(ConfProjectBo bo);

    /**
     * 修改项目管理
     */
    Boolean insertByBo(ConfProjectBo bo);

    /**
     * 修改项目管理
     */
    Boolean updateByBo(ConfProjectBo bo);

    /**
     * 校验并批量删除项目管理信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    Boolean updateStauts(ConfProjectBo bo);
}
