package com.ruoyi.system.service;

import com.ruoyi.system.domain.SysErrLog;
import com.ruoyi.system.domain.vo.SysErrLogVo;
import com.ruoyi.system.domain.bo.SysErrLogBo;

import java.util.Collection;
import java.util.List;

/**
 * 错误日志Service接口
 *
 * @author ruoyi
 * @date 2023-06-21
 */
public interface ISysErrLogService {

    /**
     * 查询错误日志
     */
    SysErrLogVo queryById(Long id);


    /**
     * 查询错误日志列表
     */
    List<SysErrLogVo> queryList(SysErrLogBo bo);

    /**
     * 修改错误日志
     */
    Boolean insertByBo(SysErrLogBo bo);

    /**
     * 修改错误日志
     */
    Boolean updateByBo(SysErrLogBo bo);

    /**
     * 校验并批量删除错误日志信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


	int deleteBeforeData(int day);

}
