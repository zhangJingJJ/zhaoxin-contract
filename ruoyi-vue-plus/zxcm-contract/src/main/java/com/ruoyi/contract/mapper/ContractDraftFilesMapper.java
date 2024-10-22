package com.ruoyi.contract.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.contract.domain.ContractDraftFiles;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;

/**
 * 合同文件Mapper接口
 *
 * @author xiaolei
 * @date 2022-08-17
 */
public interface ContractDraftFilesMapper
    extends BaseMapperPlus<ContractDraftFilesMapper, ContractDraftFiles, ContractDraftFilesVo> {

    /**
     * 查询双章文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT f.CONTRACT_DRAFT_ID, f.FILE_GROUPS_JSON "
        + "from CONTRACT_DRAFT_FILES f INNER JOIN CONTRACT_DRAFT draft on f.CONTRACT_DRAFT_ID = DRAFT.ID  " + ""
        + "${ew.customSqlSegment}")
    public List<ContractDraftFilesVo> listFiles(@Param("ew") Wrapper wrapper);

    /**
     * 查询文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT f.*, u.nick_name as createByName "
        + "from CONTRACT_DRAFT_FILES f LEFT JOIN SYS_USER u on f.create_by = u.user_name  " + ""
        + "${ew.customSqlSegment}")
    public List<ContractDraftFilesVo> listFilesWithUser(@Param("ew") Wrapper wrapper);

    /**
     * 查询文档
     * 
     * @param wrapper
     * @return
     */
    @Select("SELECT * " + "from CONTRACT_DRAFT_FILES   " + "" + "${ew.customSqlSegment}")
    @InterceptorIgnore(tenantLine = "true")
    public ContractDraftFilesVo findInAllTenant(@Param("ew") Wrapper wrapper);
}
