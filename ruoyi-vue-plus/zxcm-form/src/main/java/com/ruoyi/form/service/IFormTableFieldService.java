package com.ruoyi.form.service;

import com.ruoyi.form.domain.FormTableField;
import com.ruoyi.form.domain.vo.FormTableFieldVo;
import com.ruoyi.form.domain.bo.FormTableFieldBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 子表管理Service接口
 *
 * @author fanhuibin
 * @date 2022-07-16
 */
public interface IFormTableFieldService {

    /**
     * 查询子表管理
     */
    FormTableFieldVo queryById(Long id);

    /**
     * 查询子表管理列表
     */
    TableDataInfo<FormTableFieldVo> queryPageList(FormTableFieldBo bo, PageQuery pageQuery);

    /**
     * 查询子表管理列表
     */
    List<FormTableFieldVo> queryList(FormTableFieldBo bo);

    /**
     * 修改子表管理
     */
    Boolean insertByBo(FormTableFieldBo bo, String json);

    /**
     * 修改子表管理
     */
    Boolean updateByBo(FormTableFieldBo bo, String json);

    /**
     * 校验并批量删除子表管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
