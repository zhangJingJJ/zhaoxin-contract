package com.ruoyi.conf.service;

import com.ruoyi.conf.domain.ConfQualification;
import com.ruoyi.conf.domain.vo.ConfQualificationVo;
import com.ruoyi.conf.domain.bo.ConfQualificationBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 资质信息Service接口
 *
 * @author ruoyi
 * @date 2024-06-13
 */
public interface IConfQualificationService {

    /**
     * 查询资质信息
     */
    ConfQualificationVo queryById(String id);

    /**
     * 查询资质信息列表
     */
    TableDataInfo<ConfQualificationVo> queryPageList(ConfQualificationBo bo, PageQuery pageQuery);

    /**
     * 查询资质信息列表
     */
    List<ConfQualificationVo> queryList(ConfQualificationBo bo);

    /**
     * 修改资质信息
     */
    Boolean insertByBo(ConfQualificationBo bo);

    /**
     * 修改资质信息
     */
    Boolean updateByBo(ConfQualificationBo bo);

    /**
     * 校验并批量删除资质信息信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    List<ConfQualificationVo> queryListGroupByCompany(ConfQualificationBo bo);
}
