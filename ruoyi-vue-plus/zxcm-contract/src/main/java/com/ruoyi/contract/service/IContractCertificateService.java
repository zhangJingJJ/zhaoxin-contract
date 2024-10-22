package com.ruoyi.contract.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.bo.ContractCertificateBo;
import com.ruoyi.contract.domain.vo.ContractCertificateNotesVo;
import com.ruoyi.contract.domain.vo.ContractCertificateVo;

/**
 * 合同资质申请Service接口
 *
 * @author xiaolei
 * @date 2023-07-26
 */
public interface IContractCertificateService {

    /**
     * 查询合同资质申请
     */
    ContractCertificateVo queryById(String ID);

    /**
     * 查询合同资质申请列表
     */
    TableDataInfo<ContractCertificateVo> queryPageList(ContractCertificateBo bo, PageQuery pageQuery);

    /**
     * 查询合同资质申请列表
     */
    List<ContractCertificateVo> queryList(ContractCertificateBo bo);

    /**
     * 修改合同资质申请
     */
    Boolean insertByBo(ContractCertificateBo bo);

    /**
     * 修改合同资质申请
     */
    Boolean updateByBo(ContractCertificateBo bo);

    /**
     * 校验并批量删除合同资质申请信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 根据资质申请id查询资质申请详情
     * 
     * @param id
     * @return
     */
    Map<String, List<ContractCertificateNotesVo>> queryUseCertificateById(@NotNull(message = "主键不能为空") String id);

    /**
     * 资质申请-确认签署
     * 
     * @param id
     * @return
     */
    Boolean certificateRegisterPass(ContractCertificateBo bo);

    /**
     * 资质申请-拒绝签署
     * 
     * @param id
     * @return
     */
    Boolean certificateRegisterRefuse(ContractCertificateBo bo);

}
