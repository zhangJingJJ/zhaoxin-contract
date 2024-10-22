package com.ruoyi.form.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.ruoyi.form.domain.bo.FormFieldBo;
import com.ruoyi.form.domain.bo.FormTableFieldBo;
import com.ruoyi.form.domain.vo.FormFieldVo;
import com.ruoyi.form.domain.vo.FormTableFieldVo;
import com.ruoyi.form.domain.FormField;
import com.ruoyi.form.domain.FormTableField;
import com.ruoyi.form.mapper.FormTableFieldMapper;
import com.ruoyi.form.service.IFormTableFieldService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 子表管理Service业务层处理
 *
 * @author fanhuibin
 * @date 2022-07-16
 */
@RequiredArgsConstructor
@Service
public class FormTableFieldServiceImpl implements IFormTableFieldService {

    private final FormTableFieldMapper baseMapper;

    /**
     * 查询子表管理
     */
    @Override
    public FormTableFieldVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询子表管理列表
     */
    @Override
    public TableDataInfo<FormTableFieldVo> queryPageList(FormTableFieldBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FormTableField> lqw = buildQueryWrapper(bo);
        Page<FormTableFieldVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询子表管理列表
     */
    @Override
    public List<FormTableFieldVo> queryList(FormTableFieldBo bo) {
        LambdaQueryWrapper<FormTableField> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<FormTableField> buildQueryWrapper(FormTableFieldBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FormTableField> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getName()), FormTableField::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getKeyId()), FormTableField::getKeyId, bo.getKeyId());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), FormTableField::getType, bo.getType());
        lqw.eq(bo.getFieldId() != null, FormTableField::getFieldId, bo.getFieldId());
        lqw.orderByDesc(FormTableField::getUpdateTime);
        return lqw;
    }

    /**
     * 新增子表管理
     */
    @Override
    public Boolean insertByBo(FormTableFieldBo bo, String json) {
        FormTableField add = BeanUtil.toBean(bo, FormTableField.class);
        JSONObject object = JSONObject.parseObject(json);
        add.setJson(object.getJSONObject("json").toJSONString());
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改子表管理
     */
    @Override
    public Boolean updateByBo(FormTableFieldBo bo, String json) {
        FormTableField update = BeanUtil.toBean(bo, FormTableField.class);
        JSONObject object = JSONObject.parseObject(json);
        update.setJson(object.getJSONObject("json").toJSONString());
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(FormTableField entity){
    	FormTableFieldBo bo = new FormTableFieldBo();
    	bo.setName(entity.getName());
    	List<FormTableFieldVo> sameNameList = this.queryList(bo);
    	if(entity.getId() == null && sameNameList.size()>0) {
    		throw new ServiceException("当前表头名称已被占用，请输入其他名称");
    	}
    	
    	FormTableFieldBo bo1 = new FormTableFieldBo();
    	bo1.setKeyId(entity.getKeyId());
    	List<FormTableFieldVo> sameKeyList = this.queryList(bo1);
    	if(entity.getId() == null && sameKeyList.size()>0) {
    		throw new ServiceException("当前表头ID已被占用，请输入其他ID名称");
    	}
    }

    /**
     * 批量删除子表管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
