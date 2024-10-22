package com.ruoyi.contract.service;

import com.ruoyi.contract.domain.ContractQualificationApply;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyVo;
import com.ruoyi.template.domain.vo.TemplateContractVo;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

import javax.validation.constraints.NotNull;

/**
 * 资质申请Service接口
 *
 * @author ruoyi
 * @date 2024-06-16
 */
public interface IContractQualificationApplyService {

    /**
     * 查询资质申请
     */
    ContractQualificationApplyVo queryById(String id);

    /**
     * 查询资质申请列表
     */
    TableDataInfo<ContractQualificationApplyVo> queryPageList(ContractQualificationApplyBo bo, PageQuery pageQuery);

    /**
     * 查询资质申请列表
     */
    List<ContractQualificationApplyVo> queryList(ContractQualificationApplyBo bo);

    /**
     * 修改资质申请
     */
    Boolean insertByBo(ContractQualificationApplyBo bo,String flag);

    /**
     * 修改资质申请
     */
    Boolean updateByBo(ContractQualificationApplyBo bo);

    /**
     * 校验并批量删除资质申请信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    /**
     * 资质申请-申请通过
     * @param bo
     * @return
     */
    Boolean applyPass(ContractQualificationApplyBo bo);

	/**
	 * 资质申请-拒绝申请
	 * @param bo
	 * @return
	 */
    Boolean applyRefuse(ContractQualificationApplyBo bo);

    /**
     * 根据id获取资质文件
     * @param id
     * @return
     */
    ContractQualificationApplyVo queryFilesById(@NotNull(message = "主键不能为空") String id);
    
    /**
     * 归还资质借阅
     * @param id
     * @return
     */
    Boolean preBack(String id);

    /**
     * 过期资质借阅回收
     */
	void qualificationsReturn();
}
