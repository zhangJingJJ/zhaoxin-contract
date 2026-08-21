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

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.conf.domain.ConfArchives;
import com.ruoyi.conf.domain.vo.ConfArchivesVo;

/**
 * 档案管理Mapper接口
 *
 * @author zhaoxinms
 * @date 2022-07-19
 */
public interface ConfArchivesMapper extends BaseMapperPlus<ConfArchivesMapper, ConfArchives, ConfArchivesVo> {

    @Select("<script>select id from contract_draft where  "
        + "<foreach collection=\"list\" item=\"item\" index=\"index\" open=\" contract_archives_id in (\" close=\")\" separator=\",\">\r\n"
        + " #{item}\r\n" + "</foreach>\r\n" + " </script>")
    public List<String> selectContractByArchive(@Param(value = "list") List<String> archiveIds);

    @Update("${sql}")
    public void runSql(@Param(value = "sql") String sql);

}
