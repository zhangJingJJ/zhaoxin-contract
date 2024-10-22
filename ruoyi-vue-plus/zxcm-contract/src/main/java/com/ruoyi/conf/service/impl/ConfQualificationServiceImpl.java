package com.ruoyi.conf.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.conf.domain.ConfQualification;
import com.ruoyi.conf.domain.bo.ConfQualificationBo;
import com.ruoyi.conf.domain.vo.ConfQualificationVo;
import com.ruoyi.conf.mapper.ConfQualificationMapper;
import com.ruoyi.conf.service.IConfQualificationService;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;
import com.ruoyi.contract.service.impl.ContractQualificationApplyNotesServiceImpl;
import com.ruoyi.framework.event.DataDeleteEvent;

import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;

/**
 * 资质信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-13
 */
@RequiredArgsConstructor
@Service
public class ConfQualificationServiceImpl implements IConfQualificationService {

    private final ConfQualificationMapper baseMapper;
    
    @Autowired
    private ContractQualificationApplyNotesServiceImpl contractQualificationApplyNotesServiceImpl;

    /**
     * 查询资质信息
     */
    @Override
    public ConfQualificationVo queryById(String id){
    	if(StringUtils.isEmpty(id)) {
    		throw new ServiceException("id不能为空");
    	}
    	QueryWrapper<ConfQualification> qw = Wrappers.query();
    	qw.eq(StringUtils.isNotEmpty(id),"a.id", id);
    	qw.eq("a.DEL_FLAG", "0");
    	ConfQualificationVo result = baseMapper.getInfoJoinTable(qw);
        return result;
    }

    /**
     * 查询资质信息列表
     */
    @Override
    public TableDataInfo<ConfQualificationVo> queryPageList(ConfQualificationBo bo, PageQuery pageQuery) {

    	QueryWrapper<ConfQualification> qw = Wrappers.query();
    	qw.eq(StringUtils.isNotEmpty(bo.getCompanyId()), "a.company_id", bo.getCompanyId());
    	qw.eq(StringUtils.isNotEmpty(bo.getStatus()), "a.status",bo.getStatus());
    	qw.like(StringUtils.isNotEmpty(bo.getQualificationName()), "a.qualification_name",bo.getQualificationName());
    	qw.eq("a.DEL_FLAG", "0");
    	qw.orderByDesc("a.id");
        Page<ConfQualificationVo> result = baseMapper.getListJoinTable(pageQuery.build(), qw);
        
        return TableDataInfo.build(result);
    }

    /**
     * 查询资质信息列表
     */
    @Override
    public List<ConfQualificationVo> queryList(ConfQualificationBo bo) {
    	
        QueryWrapper<ConfQualification> qw = Wrappers.query();
    	qw.eq(StringUtils.isNotEmpty(bo.getStatus()), "a.status",bo.getStatus());
    	qw.like(StringUtils.isNotEmpty(bo.getQualificationName()), "a.qualification_name",bo.getQualificationName());
    	qw.eq("a.DEL_FLAG", "0");
        List<ConfQualificationVo> result = baseMapper.getList(qw);
        
        return result;
    }
    
    @Override
    public List<ConfQualificationVo> queryListGroupByCompany(ConfQualificationBo bo) {
        QueryWrapper<ConfQualification> qw = Wrappers.query();
        qw.eq(StringUtils.isNotEmpty(bo.getStatus()), "a.status",bo.getStatus());
        qw.like(StringUtils.isNotEmpty(bo.getQualificationName()), "a.qualification_name",bo.getQualificationName());
        qw.eq("a.DEL_FLAG", "0");
        qw.groupBy("a.company_id");
        List<ConfQualificationVo> result = baseMapper.getListGroupByCompany(qw);
        
        return result;
    }

    private LambdaQueryWrapper<ConfQualification> buildQueryWrapper(ConfQualificationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ConfQualification> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getQualificationName()), ConfQualification::getQualificationName, bo.getQualificationName());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ConfQualification::getStatus, bo.getStatus());
        lqw.orderByDesc(ConfQualification::getUpdateTime);
        return lqw;
    }

    /**
     * 新增资质信息
     */
    @Override
    public Boolean insertByBo(ConfQualificationBo bo) {
        ConfQualification add = BeanUtil.toBean(bo, ConfQualification.class);
        if (StringUtils.isEmpty(bo.getQualificationFiles())) {
            throw new ServiceException("资质文件不能为空");
        }
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改资质信息
     */
    @Override
    public Boolean updateByBo(ConfQualificationBo bo) {
        ConfQualification update = BeanUtil.toBean(bo, ConfQualification.class);
        if (StringUtils.isEmpty(bo.getQualificationFiles())) {
            throw new ServiceException("资质文件不能为空");
        }
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ConfQualification entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除资质信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
    	
    	if (ids.size() > 1) {
            throw new ServiceException("对不起，该模块不支持批量删除");
        } else {
        	ContractQualificationApplyNotesBo bo = new ContractQualificationApplyNotesBo();
        	bo.setQualificationId(ids.iterator().next());
        	List<ContractQualificationApplyNotesVo> vos = contractQualificationApplyNotesServiceImpl.queryList(bo);
        	if(vos.size()>0) {
        		throw new ServiceException("该资质已经被使用，不可删除！");
        	}
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
