package com.ruoyi.conf.service;

import java.util.Collection;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.bo.ConfSealBo;
import com.ruoyi.conf.domain.vo.ConfSealVo;

/**
 * 合同印章Service接口
 *
 * @author 风轻云淡
 * @date 2022-07-20
 */
public interface IConfSealService {

    /**
     * 查询合同印章
     */
    ConfSealVo queryById(String id);

    /**
     * 查询合同印章列表
     */
    TableDataInfo<ConfSealVo> queryPageList(ConfSealBo bo, PageQuery pageQuery);

    /**
     * 查询合同印章列表
     */
    List<ConfSealVo> queryList(ConfSealBo bo);

    /**
     * 修改合同印章
     */
    Boolean insertByBo(ConfSealBo bo);

    /**
     * 修改合同印章
     */
    Boolean updateByBo(ConfSealBo bo);

    /**
     * 校验并批量删除合同印章信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 
     * @param bo
     * @return
     */
    int updateStatus(ConfSealBo bo);
}
