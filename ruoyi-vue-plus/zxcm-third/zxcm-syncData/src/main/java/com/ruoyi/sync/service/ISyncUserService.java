package com.ruoyi.sync.service;

import com.ruoyi.sync.domain.SyncUser;
import com.ruoyi.sync.domain.vo.SyncUserVo;
import com.ruoyi.sync.domain.bo.SyncUserBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 微信、钉钉用户同步Service接口
 *
 * @author fanhuibin
 * @date 2024-04-17
 */
public interface ISyncUserService {

    /**
     * 查询微信、钉钉用户同步
     */
    SyncUserVo queryById(Long id);

    /**
     * 查询微信、钉钉用户同步列表
     */
    TableDataInfo<SyncUserVo> queryPageList(SyncUserBo bo, PageQuery pageQuery);

    /**
     * 查询微信、钉钉用户同步列表
     */
    List<SyncUserVo> queryList(SyncUserBo bo);

    /**
     * 修改微信、钉钉用户同步
     */
    Boolean insertByBo(SyncUserBo bo);

    /**
     * 修改微信、钉钉用户同步
     */
    Boolean updateByBo(SyncUserBo bo);

    /**
     * 校验并批量删除微信、钉钉用户同步信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 
     * @param thirdToSysType  同步类型
     * @param dataTypeOrg  数据类型
     * @return
     */
	List<SyncUser> syncThirdInfoByType(String syncType, String dataTypeOrg);

	List<SyncUser> getList(String thirdType, String dataType);

	SyncUser getInfoByThirdObjId(String thirdType, String dataType, String thirdObjId);

    /**
     * 将组织、用户的信息写入同步表
     * @param thirdType             第三方类型
     * @param dataType              数据类型
     * @param sysObjId              本地对象ID
     * @param thirdObjId            第三方对象ID
     * @param synState              同步状态(0:未同步;1:同步成功;2:同步失败)
     * @param description
     */
    void updateSynThirdInfoEntity(String id, Integer thirdType, Integer dataType, String sysObjId, String thirdObjId,
        Integer synState, String description);

    /**
     * 将组织、用户的信息写入同步表
     * @param thirdType             第三方类型
     * @param dataType              数据类型
     * @param sysObjId              本地对象ID
     * @param thirdObjId            第三方对象ID
     * @param synState              同步状态(0:未同步;1:同步成功;2:同步失败)
     * @param description
     */
    void saveSynThirdInfoEntity(Integer thirdType, Integer dataType, String sysObjId, String thirdObjId,
        Integer synState, String description);

    /**
     * 通过第三方id查询记录
     * @param thirdId
     * @return
     */
    String getSysByThird(String thirdId);
    
    /**
     * 通过本地id查询记录
     * @param thirdId
     * @return
     */
    String getSysByLocal(String thirdId);
}
