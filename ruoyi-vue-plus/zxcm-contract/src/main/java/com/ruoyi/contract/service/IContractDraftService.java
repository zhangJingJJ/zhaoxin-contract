package com.ruoyi.contract.service;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractDraftBo;
import com.ruoyi.contract.domain.bo.ContractDraftFilesBo;
import com.ruoyi.contract.domain.bo.ContractStatusBo;
import com.ruoyi.contract.domain.vo.ContractDraftVo;

/**
 * 合同草拟Service接口
 *
 * @author xiaolei
 * @date 2022-08-17
 */
public interface IContractDraftService {

    /**
     * 查询合同草拟
     */
    ContractDraftVo queryById(String id);

    /**
     * 查询合同草拟列表
     */
    TableDataInfo<ContractDraftVo> queryPageList(ContractDraftBo bo, PageQuery pageQuery);

    /**
     * 查询合同草拟列表
     */
    List<ContractDraftVo> queryList(ContractDraftBo bo);

    /**
     * 修改合同草拟
     * 
     * @throws IOException
     */
    ContractDraft insertByBo(ContractDraftBo bo) throws IOException;
    
    /**
     * 合并提交合同
     * 
     * @throws IOException
     */
    ContractDraft insertByBatchBo(ContractDraftBo bo) throws IOException;

    /**
     * 修改合同草拟
     */
    Boolean updateByBo(ContractDraftBo bo);

    /**
     * 修改合同状态
     * 
     * @param bo
     * @return
     */
    Boolean updateStstusByBo(ContractStatusBo bo);

    /**
     * 创建新版本
     */
    ContractDraftFilesBo addNewVersion(ContractDraftFilesBo bo);

    /**
     * 合同删除
     * 
     * @param contractId
     */
    void deleteContract(String contractId);
    
    /**
     * 查询时间范围内的合同履约中的合同
     * @param smallDate 开始时间
     * @param bigDate 结束时间
     * @return 匹配的合同
     * @throws ParseException
     */
    List<ContractDraft> getCloingContract(Date smallDate, Date bigDate) throws ParseException;

    /**
     * 查询在指定时间范围内生效的合同
     * @param smallDate 开始时间
     * @param bigDate 结束时间
     * @return 匹配的合同
     * @throws ParseException
     */
    List<ContractDraft> getStartingContract(Date smallDate, Date bigDate) throws ParseException;

    /**
     * 查询在指定时间内盖章的合同
     * @param smallDate 开始时间
     * @param bigDate 结束时间
     * @return 匹配的合同
     * @throws ParseException
     */
    List<ContractDraft> getBackContract(Date smallDate, Date bigDate) throws ParseException;

    /**
     * 查询需要关闭的合同
     */
    List<ContractDraft> getClosedContract() throws ParseException;

    /**
     * 用于验证合同是否已经存在的查询
     */
    List<ContractDraft> queryListRepeat(List<String> contractCodes);

    /**
     * 查询合同草拟
     */
    ContractDraftVo queryByCode(String contractCode);

    /**
     * 将合并提交的合同进行拆分
     * 
     * @param contractId
     * @throws IllegalAccessException
     */
    List<ContractDraft>  splitBatchContract(String contractId) throws IllegalAccessException;
}
