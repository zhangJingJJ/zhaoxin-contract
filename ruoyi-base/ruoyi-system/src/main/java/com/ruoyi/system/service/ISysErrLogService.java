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
