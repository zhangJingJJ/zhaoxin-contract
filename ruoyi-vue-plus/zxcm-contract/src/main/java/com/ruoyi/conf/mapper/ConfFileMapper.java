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

import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.domain.vo.ConfFileVo;

public interface ConfFileMapper extends BaseMapperPlus<ConfFileMapper, ConfFile, ConfFileVo> {

    // 通过id查询合同，忽略租户
    @InterceptorIgnore(tenantLine = "true")
    @Select("SELECT * from conf_file where id = #{id}")
    public ConfFile selectByIdInAllTenant(String id);
}
