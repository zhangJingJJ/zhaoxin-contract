package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractSealBo;
import com.ruoyi.contract.domain.vo.ContractSealVo;
import com.ruoyi.contract.model.ContractDetailSealModel;
import com.ruoyi.contract.model.ContractUseSealNotesModel;

/**
 * 用印管理Service接口
 *
 * @author 风轻云淡
 * @date 2022-09-07
 */
public interface IContractSealService {

    /**
     * 查询用印管理
     */
    ContractSealVo queryById(String id);

    /**
     * 查询用印管理列表
     */
    TableDataInfo<ContractSealVo> queryPageList(ContractSealBo bo, PageQuery pageQuery);

    /**
     * 查询用印管理列表
     */
    List<ContractSealVo> queryList(ContractSealBo bo);

    /**
     * 修改用印管理
     */
    Boolean insertByBo(ContractSealBo bo);

    /**
     * 修改用印管理
     */
    Boolean updateByBo(ContractSealBo bo);

    /**
     * 校验并批量删除用印管理信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 用印登记-确认签署
     * 
     * @param id
     * @return
     * @throws IllegalAccessException 
     */
    Boolean sealRegisterPass(ContractSealBo bo) throws IllegalAccessException;

    /**
     * 用印登记-拒绝签署
     * 
     * @param id
     * @return
     */
    Boolean sealRegisterRefuse(ContractSealBo bo);

    /**
     * 根据用印申请id查询用印详情
     * 
     * @param id
     * @return
     */
    Map<String, List<ContractUseSealNotesModel>> queryUseSeal(@NotNull(message = "主键不能为空") String id);

    /**
     * 通过合同id查询用印记录
     * @param id
     * @return
     */
    List<ContractDetailSealModel> queryUseSealByContractId(@NotNull(message = "主键不能为空") String id);

    /**
     * 根据变更单id查询用印记录
     */
    List<ContractDetailSealModel> queryUseSealByChangeId(@NotNull(message = "主键不能为空") String id);

    /**
     * 查询变更用印列表
     */
    TableDataInfo<ContractSealVo> queryChangePageList(ContractSealBo bo, PageQuery pageQuery);

    /**
     * 查询待我用印的数量
     * @return
     */
    int getMytodoCount();
}
