package com.ruoyi.form.service;

import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.domain.bo.FormFieldBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 元素管理Service接口
 *
 * @author fanhuibin
 * @date 2022-07-14
 */
public interface IFormFieldService{

    /**
     * 查询元素管理
     */
    FormFieldVo queryById(Long id);

    /**
     * 查询元素管理列表
     */
    TableDataInfo<FormFieldVo> queryPageList(FormFieldBo bo, PageQuery pageQuery);

    /**
     * 查询元素管理列表
     */
    List<FormFieldVo> queryList(FormFieldBo bo);

    /**
     * 修改元素管理
     */
    Boolean insertByBo(FormFieldBo bo, String json);

    /**
     * 修改元素管理
     */
    Boolean updateByBo(FormFieldBo bo, String json);

    /**
     * 校验并批量删除元素管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

	/**
	 * 查询元素管理列表
	 */
	List<FormField> getAll();

    List<FormFieldVo>getAllInputType();

	List<FormFieldVo> getSubjectField();
}
