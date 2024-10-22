package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysErrLog;
import com.ruoyi.system.domain.vo.SysErrLogVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 错误日志Mapper接口
 *
 * @author ruoyi
 * @date 2023-06-21
 */
public interface SysErrLogMapper extends BaseMapperPlus<SysErrLogMapper, SysErrLog, SysErrLogVo> {

    @Delete(" delete from SYS_ERR_LOG WHERE CREATE_TIME <=TO_DATE(TO_CHAR(SYSDATE - 7, 'yyyy-MM-dd hh24:mi:ss'), 'yyyy-MM-dd hh24:mi:ss')")
    int delete7DaysAgoData();
}
