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
 * @author 风轻云淡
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
