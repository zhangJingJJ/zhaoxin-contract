package com.ruoyi.coordinate.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.coordinate.domain.bo.ContractCollabSearchBo;
import com.ruoyi.coordinate.domain.vo.ContractCollabUsersVo;

public interface IContractCollabUsersService {

    /**
     * 分页查询协同人
     * @param pageQuery
     * @param bo
     * @return
     */
    TableDataInfo<ContractCollabUsersVo> pageContractCollabUsers(PageQuery pageQuery, ContractCollabSearchBo bo);

    /**
     * 根据登陆人查询
     * 
     * @param contractId
     * @return
     */
    ContractCollabUsersVo selectByLoginUser(String contractId);

    /**
     * 查询我的待办数量
     * @return
     */
    int getMyTodoCount();
}
