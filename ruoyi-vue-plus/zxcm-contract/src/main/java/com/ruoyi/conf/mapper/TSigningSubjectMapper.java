package com.ruoyi.conf.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.springframework.transaction.annotation.Transactional;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.conf.domain.TSigningSubject;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;

/**
 * 签约主体Mapper接口
 *
 * @author xiaolei
 * @date 2022-07-12
 */
public interface TSigningSubjectMapper
    extends BaseMapperPlus<TSigningSubjectMapper, TSigningSubject, TSigningSubjectVo> {

    @Transactional
    @Update("update CONF_SIGNING_SUBJECT set BUSINESS_END_DATE=NULL WHERE ID=#{id}")
    Integer updateSetDateNull(@Param("id") String id);
}
