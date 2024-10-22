package com.ruoyi.conf.service;

import java.util.List;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.conf.domain.WorkHandover;
import com.ruoyi.conf.domain.bo.WorkContractBo;
import com.ruoyi.conf.domain.bo.WorkHandoverBo;
import com.ruoyi.conf.domain.vo.WorkHandoverVo;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.ContractFulfilTask;
import com.ruoyi.contract.domain.vo.ContractDraftVo;
import com.ruoyi.contract.domain.vo.ContractFulfilTaskVo;
import com.ruoyi.system.domain.vo.SysUserWithDeprtAndPost;

/**
 * 工作交接Service接口
 *
 * @author xiaolei
 * @date 2022-09-14
 */
public interface IWorkHandoverService {

    /**
     * 查询工作交接列表
     */
    TableDataInfo<WorkHandoverVo> queryPage(PageQuery pageQuery, WorkHandoverBo bo);

    /**
     * 修改工作交接
     */
    Boolean insertByBo(WorkHandoverBo bo, List<ContractDraft> contractDrafts, List<ContractFulfilTask> tasks,
        List<WorkHandover> inserts);

    /**
     * 交接工作中，显示的人员列表
     * 
     * @param user
     * @param pageQuery
     * @return
     */
    public TableDataInfo<SysUserWithDeprtAndPost> pageUser(SysUser user, PageQuery pageQuery);

    /**
     * 交接工作中，涉及到的合同列表-拟稿人和负责人
     * 
     * @param bo
     * @return
     */
    public TableDataInfo<ContractDraftVo> listContracts(WorkContractBo bo, PageQuery pageQuery);

    public List<ContractDraftVo> listContracts(Long userId, String[] contractIds);

    /**
     * 交接工作中，涉及到的任务列表查询
     * 
     * @param bo
     * @return
     */
    public TableDataInfo<ContractFulfilTaskVo> listTasks(WorkContractBo bo, PageQuery pageQuery);

    /**
     * 交接工作中，涉及到的任务
     * 
     * @param taskId
     * @return
     */
    public List<ContractFulfilTaskVo> listTasks(String[] taskId);
}
