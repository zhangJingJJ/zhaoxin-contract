package com.ruoyi.contract.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Map;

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
import com.ruoyi.contract.domain.ContractQualificationApplyNotes;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyNotesBo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;
import com.ruoyi.contract.mapper.ContractQualificationApplyNotesMapper;
import com.ruoyi.contract.service.IContractQualificationApplyNotesService;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import lombok.RequiredArgsConstructor;

/**
 * 资质申请记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-18
 */
@RequiredArgsConstructor
@Service
public class ContractQualificationApplyNotesServiceImpl implements IContractQualificationApplyNotesService {

    private final ContractQualificationApplyNotesMapper baseMapper;

    /**
     * 查询资质申请记录
     */
    @Override
    public ContractQualificationApplyNotesVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询资质申请记录列表
     */
    @Override
    public TableDataInfo<ContractQualificationApplyNotesVo> queryPageList(ContractQualificationApplyNotesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ContractQualificationApplyNotes> lqw = buildQueryWrapper(bo);
        Page<ContractQualificationApplyNotesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询资质申请记录列表
     */
    @Override
    public List<ContractQualificationApplyNotesVo> queryList(ContractQualificationApplyNotesBo bo) {
        LambdaQueryWrapper<ContractQualificationApplyNotes> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ContractQualificationApplyNotes> buildQueryWrapper(ContractQualificationApplyNotesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ContractQualificationApplyNotes> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getContractId()), ContractQualificationApplyNotes::getContractId, bo.getContractId());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationId()), ContractQualificationApplyNotes::getQualificationId, bo.getQualificationId());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyId()), ContractQualificationApplyNotes::getQualificationApplyId, bo.getQualificationApplyId());
        lqw.like(StringUtils.isNotBlank(bo.getQualificationName()), ContractQualificationApplyNotes::getQualificationName, bo.getQualificationName());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyStatus()), ContractQualificationApplyNotes::getQualificationApplyStatus, bo.getQualificationApplyStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyType()), ContractQualificationApplyNotes::getQualificationApplyType, bo.getQualificationApplyType());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyUser()), ContractQualificationApplyNotes::getQualificationApplyUser, bo.getQualificationApplyUser());
        lqw.like(StringUtils.isNotBlank(bo.getApplyUserName()), ContractQualificationApplyNotes::getApplyUserName, bo.getApplyUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationApplyDays()), ContractQualificationApplyNotes::getQualificationApplyDays, bo.getQualificationApplyDays());
        lqw.eq(StringUtils.isNotBlank(bo.getQualificationRefuseReason()), ContractQualificationApplyNotes::getQualificationRefuseReason, bo.getQualificationRefuseReason());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), ContractQualificationApplyNotes::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getTenantId()), ContractQualificationApplyNotes::getTenantId, bo.getTenantId());
        lqw.orderByDesc(ContractQualificationApplyNotes::getUpdateTime);
        return lqw;
    }

    /**
     * 新增资质申请记录
     */
    @Override
    public Boolean insertByBo(ContractQualificationApplyNotesBo bo) {
        ContractQualificationApplyNotes add = BeanUtil.toBean(bo, ContractQualificationApplyNotes.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改资质申请记录
     */
    @Override
    public Boolean updateByBo(ContractQualificationApplyNotesBo bo) {
        ContractQualificationApplyNotes update = BeanUtil.toBean(bo, ContractQualificationApplyNotes.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ContractQualificationApplyNotes entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除资质申请记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 根据申请id查询资质申请详情
     * @param id
     * @return
     */
	public List<ContractQualificationApplyNotesVo> selectListByApplyId(String applyId) {
		
		if(StringUtils.isEmpty(applyId)) {
			throw new ServiceException("申请id不能为空");
		}
		QueryWrapper<ConfQualification> qw = Wrappers.query();
    	qw.eq(StringUtils.isNotEmpty(applyId),"a.qualification_apply_id", applyId);
    	qw.eq("a.DEL_FLAG", "0");
		List<ContractQualificationApplyNotesVo> notesList = baseMapper.selectListByApplyId(qw);
        if (CollectionUtil.isNotEmpty(notesList)) {
            for (ContractQualificationApplyNotesVo vo : notesList) {
                vo.setJointName(vo.getQualificationName());
            }
        }
		return notesList;
	}
}
