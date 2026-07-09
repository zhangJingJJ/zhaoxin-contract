package com.ruoyi.sync.service;

import com.ruoyi.sync.domain.SyncAccount;
import com.ruoyi.sync.domain.vo.SyncAccountVo;
import com.ruoyi.sync.domain.bo.SyncAccountBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 第三方账号Service接口
 *
 * @author xiaolei
 * @date 2024-06-11
 */
public interface ISyncAccountService {

    /**
     * 查询第三方账号
     */
    SyncAccountVo queryById(String id);

    /**
     * 查询第三方账号列表
     */
    TableDataInfo<SyncAccountVo> queryPageList(SyncAccountBo bo, PageQuery pageQuery);

    /**
     * 查询第三方账号列表
     */
    List<SyncAccountVo> queryList(SyncAccountBo bo);

    /**
     * 修改第三方账号
     */
    Boolean insertByBo(SyncAccountBo bo);

    /**
     * 修改第三方账号
     */
    Boolean updateByBo(SyncAccountBo bo);

    /**
     * 校验并批量删除第三方账号信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    
    void updateThirdAccount(SyncAccountBo bo);
}
