package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.conf.domain.ConfQualification;
import com.ruoyi.contract.domain.ContractQualificationApplyNotes;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyNotesVo;

/**
 * 资质申请记录Mapper接口
 *
 * @author ruoyi
 * @date 2024-06-18
 */
public interface ContractQualificationApplyNotesMapper extends BaseMapperPlus<ContractQualificationApplyNotesMapper, ContractQualificationApplyNotes, ContractQualificationApplyNotesVo> {

	@Select("select a.* from contract_qualification_apply_notes as a ${ew.customSqlSegment}")
	List<ContractQualificationApplyNotesVo> selectListByApplyId(@Param(Constants.WRAPPER) Wrapper<ConfQualification> lqw);

}
