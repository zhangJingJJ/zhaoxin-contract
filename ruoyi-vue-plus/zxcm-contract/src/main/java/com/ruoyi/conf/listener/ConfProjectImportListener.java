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

package com.ruoyi.conf.listener;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.alibaba.druid.util.StringUtils;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.ruoyi.common.excel.ExcelListener;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.bo.ConfProjectBo;
import com.ruoyi.conf.domain.vo.ConfProjectImportVo;
import com.ruoyi.conf.domain.vo.ConfProjectVo;
import com.ruoyi.conf.service.IConfProjectService;

import cn.hutool.core.bean.BeanUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 项目管理自定义导入
 *
 */
@Slf4j
@Transactional
public class ConfProjectImportListener extends AnalysisEventListener<ConfProjectImportVo>
    implements ExcelListener<ConfProjectImportVo> {

    private final IConfProjectService confProjectService;
    private final Boolean isUpdateSupport;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public ConfProjectImportListener(Boolean isUpdateSupport) {
        this.confProjectService = SpringUtils.getBean(IConfProjectService.class);
        this.isUpdateSupport = isUpdateSupport;
    }

    @Override
    public void invoke(ConfProjectImportVo vo, AnalysisContext context) {
        ConfProjectBo bo = new ConfProjectBo();
        bo.setProjectName(vo.getProjectName());
        bo.setProjectNumber(vo.getProjectNumber());
        List<ConfProjectVo> vos = this.confProjectService.queryList(bo);
        try {
            if (vos.size() == 0) {
                ConfProjectBo part = BeanUtil.toBean(vo, ConfProjectBo.class);

                if (StringUtils.isEmpty(part.getProjectName())) {
                    throw new ServiceException("项目不能为空");
                }
                if (StringUtils.isEmpty(part.getProjectNumber())) {
                    throw new ServiceException("项目编号不能为空");
                }
                // if (StringUtils.isEmpty(part.getProjectManager())) {
                // throw new ServiceException("项目经理不能为空");
                // }
                // if (StringUtils.isEmpty(part.getProjectType().toString())) {
                // throw new ServiceException("项目类型不能为空");
                // }
                // if (StringUtils.isEmpty(part.getProjectStatus())) {
                // throw new ServiceException("项目状态不能为空");
                // }
                // if (StringUtils.isEmpty(part.getProjectBudget().toString())) {
                // throw new ServiceException("项目预算不能为空");
                // }
                // if (StringUtils.isEmpty(part.getProjectMoneyType().toString())) {
                // throw new ServiceException("项目预算币种不能为空");
                // }
                // if (StringUtils.isEmpty(part.getHylx())) {
                // throw new ServiceException("行业类型为空或者与字典内容不匹配");
                // }
                // if (StringUtils.isEmpty(part.getYwgk())) {
                // throw new ServiceException("业务归口为空或者与字典内容不匹配");
                // }
                // if (StringUtils.isEmpty(part.getYwlx())) {
                // throw new ServiceException("业务类型为空或者与字典内容不匹配");
                // }

                // 验证数据是否复核字典，不符合报错

                // if (StringUtils.isEmpty(part.getRemarks())) {
                // throw new ServiceException("备注不能为空");
                // }
                this.confProjectService.insertByBo(part);

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、项目名称 ").append(vo.getProjectName())
                    .append(" 导入成功");
            } else if (isUpdateSupport) {

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、项目名称 ").append(vo.getProjectName())
                    .append(" 更新成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、项目名称 ").append(vo.getProjectName() + " ")
                    .append("或编号 ").append(vo.getProjectNumber() + " ").append(" 已存在");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、项目 " + vo.getProjectName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<ConfProjectImportVo> getExcelResult() {
        return new ExcelResult<ConfProjectImportVo>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else if (successNum == 0) {
                    throw new ServiceException("excel中数据为空，导入失败");
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<ConfProjectImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
