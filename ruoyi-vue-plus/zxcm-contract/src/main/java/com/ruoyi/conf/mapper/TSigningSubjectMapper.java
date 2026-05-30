/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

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
 * @author zhaoxinms
 * @date 2022-07-12
 */
public interface TSigningSubjectMapper
    extends BaseMapperPlus<TSigningSubjectMapper, TSigningSubject, TSigningSubjectVo> {

    @Transactional
    @Update("update CONF_SIGNING_SUBJECT set BUSINESS_END_DATE=NULL WHERE ID=#{id}")
    Integer updateSetDateNull(@Param("id") String id);
}
