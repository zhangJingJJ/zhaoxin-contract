package com.ruoyi.conf.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.annotation.DataColumn;
import com.ruoyi.common.annotation.DataPermission;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.common.enums.permissionType.DataPermissionResource;
import com.ruoyi.conf.domain.WorkHandover;
import com.ruoyi.conf.domain.vo.WorkHandoverVo;

/**
 * 工作交接Mapper接口
 *
 * @author xiaolei
 * @date 2022-09-14
 */
public interface WorkHandoverMapper extends BaseMapperPlus<WorkHandoverMapper, WorkHandover, WorkHandoverVo> {

	@DataPermission(value = {@DataColumn(key = "userId", value = "w.from_user_id")}, 
			resource = DataPermissionResource.workPermission)
    @Select("SELECT DRAFT.ID as CONTRACT_ID, DRAFT.CONTRACT_NAME, DRAFT.CONTRACT_CODE, w.ID,w.FROM_USER_NAME,w.FROM_USER_DEPART,w.HANDOVER_ROLE,w.TASK_ID,w.TASK_NAME,w.TO_USER_NAME,w.CREATE_TIME, w.REASON from WORK_HANDOVER w LEFT JOIN CONTRACT_DRAFT draft on DRAFT.id = w.CONTRACT_ID "
        + "${ew.customSqlSegment}")
    public Page<WorkHandoverVo> pageWorkHandover(Page<WorkHandover> page, @Param("ew") Wrapper wrapper);
}
