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
