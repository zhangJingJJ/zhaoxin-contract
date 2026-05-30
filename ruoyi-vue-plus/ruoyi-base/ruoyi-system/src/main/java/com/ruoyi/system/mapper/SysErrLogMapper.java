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
