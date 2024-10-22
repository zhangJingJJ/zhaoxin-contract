package com.ruoyi.conf.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.ConfArchivesBo;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;

/**
 * 档案管理Service接口
 *
 * @author 风轻云淡
 * @date 2022-07-19
 */
public interface IConfArchivesService {

    /**
     * 查询档案管理
     */
    ConfArchivesVo queryById(String id);

    /**
     * 查询档案管理列表
     */
    TableDataInfo<ConfArchivesVo> queryPageList(ConfArchivesBo bo, PageQuery pageQuery);

    /**
     * 查询档案管理列表
     */
    List<ConfArchivesVo> queryList(ConfArchivesBo bo);

    /**
     * 修改档案管理
     */
    Boolean insertByBo(ConfArchivesBo bo);

    /**
     * 修改档案管理
     */
    Boolean updateByBo(ConfArchivesBo bo);

    /**
     * 校验并批量删除档案管理信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
