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

package com.ruoyi.contract.listener;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.ruoyi.common.excel.ExcelListener;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.bo.TSigningSubjectBo;
import com.ruoyi.conf.domain.vo.TContractCounterpartImportVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectImportVo;
import com.ruoyi.conf.domain.vo.TSigningSubjectVo;
import com.ruoyi.conf.service.ITSigningSubjectService;

import cn.hutool.core.bean.BeanUtil;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class SigningSubjectImportListener extends AnalysisEventListener<TSigningSubjectImportVo>
implements ExcelListener<TSigningSubjectImportVo> {
    
    private final ITSigningSubjectService signingSubjectService;
    private int successNum = 0;
    private int failureNum = 0;
    private final Boolean isUpdateSupport;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();
    public SigningSubjectImportListener(Boolean isUpdateSupport) {
        this.signingSubjectService = SpringUtils.getBean(ITSigningSubjectService.class);
        this.isUpdateSupport = isUpdateSupport;
    }

    @Override
    public void invoke(TSigningSubjectImportVo vo, AnalysisContext context) {
        TSigningSubjectBo bo = new TSigningSubjectBo();
        bo.setSigningSubjectName(vo.getSigningSubjectName());
        List<TSigningSubjectVo> vos = this.signingSubjectService.queryList(bo);

        try {
            if (vos.size() == 0) {
                TSigningSubjectBo part = BeanUtil.toBean(vo, TSigningSubjectBo.class);
                part.setBusinessStatus("1");
                //
                if (StringUtils.isEmpty(part.getSigningSubjectName())) {
                    throw new ServiceException("主体名称不能为空");
                }

                // if (StringUtils.isEmpty(part.getContractCounterpartCode())) {
                // throw new ServiceException("主体名编号不能为空");
                // }

                // if (StringUtils.isEmpty(part.getUscc())) {
                // throw new ServiceException("统一社会信用代码不能为空");
                // }
                this.signingSubjectService.insertByBo(part);

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、主体名").append(vo.getSigningSubjectName())
                    .append(" 导入成功");
            } else if (isUpdateSupport) {

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、主体名").append(vo.getSigningSubjectName())
                    .append(" 更新成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、主体名").append(vo.getSigningSubjectName())
                    .append(" 已存在");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + ("、主体名") + vo.getSigningSubjectName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
        
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public ExcelResult<TSigningSubjectImportVo> getExcelResult() {
        return new ExcelResult<TSigningSubjectImportVo>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<TSigningSubjectImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }

}
