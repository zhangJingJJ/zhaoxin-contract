package com.ruoyi.coordinate.service;

import java.util.Collection;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.coordinate.domain.CollabParter;
import com.ruoyi.coordinate.domain.bo.CollabParterBo;
import com.ruoyi.coordinate.domain.vo.CollabParterVo;

public interface ICollabParterService {

    /**
     * 新增
     * @param bo
     * @return
     */
    Boolean inertByBo(CollabParterBo bo);

    /**
     * 更新
     * @param bo
     * @return
     */
    Boolean updateByBo(CollabParterBo bo);

    /**
     * 通过id查询
     * @param id
     * @return
     */
    CollabParterVo getById(String id);

    /**
     * 分页查询parter
     */
    TableDataInfo<CollabParterVo> queryPageList(CollabParterBo bo, PageQuery pageQuery);

    /**
     * 批量删除
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 根据查询发起人获取数据
     * 
     * @param userId
     * @return
     */
    CollabParter selectCollabParter(String userId);
}
