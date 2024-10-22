package com.ruoyi.conf.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;

/**
 * 相对方Service接口
 *
 * @author xiaolei
 * @date 2022-07-18
 */
public interface ITContractCounterpartService {

    /**
     * 查询相对方
     */
    TContractCounterpartVo queryById(String id);

    /**
     * 查询相对方列表
     */
    TableDataInfo<TContractCounterpartVo> queryPageList(TContractCounterpartBo bo, PageQuery pageQuery);

    /**
     * 查询相对方列表
     */
    List<TContractCounterpartVo> queryList(TContractCounterpartBo bo);

    /**
     * 修改相对方
     */
    Boolean insertByBo(TContractCounterpartBo bo);

    /**
     * 修改相对方
     */
    Boolean updateByBo(TContractCounterpartBo bo);

    /**
     * 校验并批量删除相对方信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 更新相对方状态
     * @param bo
     * @return
     */
    Boolean updateStauts(TContractCounterpartBo bo);
    
    /**
     * 隐藏
     */
    void hide();

    /**
     * 显示
     */
    void show();

    /**
     * 查询相对方列表
     */
    TableDataInfo<TContractCounterpartVo> queryPermissionPageList(TContractCounterpartBo bo, PageQuery pageQuery);

    /**
     * 查询相对方列表
     */
    List<TContractCounterpartVo> queryListWithPermission(TContractCounterpartBo bo);

    /**
     * 拉黑相对方
     * 
     * @param id
     * @param banReason
     */
    void ban(String id, String banReason);

    /**
     * 反拉黑相对方
     * 
     * @param id
     * @param banReason
     */
    void unBan(String id);
}
