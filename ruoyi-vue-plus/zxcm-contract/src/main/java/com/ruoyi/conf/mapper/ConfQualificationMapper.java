package com.ruoyi.conf.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.conf.domain.ConfQualification;
import com.ruoyi.conf.domain.vo.ConfQualificationVo;

/**
 * 资质信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-06-13
 */
public interface ConfQualificationMapper extends BaseMapperPlus<ConfQualificationMapper, ConfQualification, ConfQualificationVo> {

	
	@Select("select a.*,b.NICK_NAME as headName ,c.SIGNING_SUBJECT_NAME as signingSubjectName "
	        + "from  conf_qualification a left join SYS_USER b on a.QUALIFICATION_MANAGER_ID = b.USER_ID "
	        + "LEFT JOIN conf_signing_subject c on a.COMPANY_ID = c.id "
	        + "${ew.customSqlSegment}")
	Page<ConfQualificationVo> getListJoinTable(Page<ConfQualification> page, @Param(Constants.WRAPPER) Wrapper<ConfQualification> lqw);
	
	@Select("select a.company_id "
        + "from conf_qualification a "
        + "${ew.customSqlSegment}")
	List<ConfQualificationVo> getListGroupByCompany(@Param(Constants.WRAPPER) Wrapper<ConfQualification> lqw);
	
	@Select("select a.*,b.NICK_NAME as headName ,c.SIGNING_SUBJECT_NAME as signingSubjectName "
	        + "from  conf_qualification a left join SYS_USER b on a.QUALIFICATION_MANAGER_ID = b.USER_ID "
	        + "LEFT JOIN conf_signing_subject c on a.COMPANY_ID = c.id "
	        + "${ew.customSqlSegment}")
	List<ConfQualificationVo> getList(@Param(Constants.WRAPPER) Wrapper<ConfQualification> lqw);
	
	@Select("select a.*,b.NICK_NAME as headName ,c.SIGNING_SUBJECT_NAME as signingSubjectName "
	        + "from  conf_qualification a left join SYS_USER b on a.QUALIFICATION_MANAGER_ID = b.USER_ID "
	        + "LEFT JOIN conf_signing_subject c on a.COMPANY_ID = c.id "
	        + "${ew.customSqlSegment}")
	ConfQualificationVo getInfoJoinTable(@Param(Constants.WRAPPER) Wrapper<ConfQualification> lqw);
}
