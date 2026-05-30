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
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.conf.domain.bo.TContractCounterpartBo;
import com.ruoyi.conf.domain.vo.TContractCounterpartImportVo;
import com.ruoyi.conf.domain.vo.TContractCounterpartVo;
import com.ruoyi.conf.service.ITContractCounterpartService;

import cn.hutool.core.bean.BeanUtil;
import lombok.extern.slf4j.Slf4j;


@Slf4j
public class CounterPartImportListener extends AnalysisEventListener<TContractCounterpartImportVo>
    implements ExcelListener<TContractCounterpartImportVo> {

    private final ITContractCounterpartService counterpartService;
    private final Boolean isUpdateSupport;
    private final String operName;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public CounterPartImportListener(Boolean isUpdateSupport) {
        this.counterpartService = SpringUtils.getBean(ITContractCounterpartService.class);
        this.isUpdateSupport = isUpdateSupport;
        this.operName = LoginHelper.getUsername();
    }

    @Override
    public void invoke(TContractCounterpartImportVo vo, AnalysisContext context) {
        // if (StringUtils.isEmpty(vo.getContractCounterpartCode())) {
        // //生成拼音编号
        // vo.setContractCounterpartCode(PinyinUtil.getFirstLetter(vo.getContractCounterpartName(), ""));
        // }

        TContractCounterpartBo bo = new TContractCounterpartBo();
        bo.setContractCounterpartName(vo.getContractCounterpartName());
        List<TContractCounterpartVo> vos = this.counterpartService.queryList(bo);

        try {
            if (vos.size() == 0) {
                TContractCounterpartBo part = BeanUtil.toBean(vo, TContractCounterpartBo.class);
                if (StringUtils.isEmpty(part.getContractCounterpartName())) {
                    throw new ServiceException("合作方名称不能为空");
                }
                if (StringUtils.isEmpty(part.getCompanyType())) {
                    throw new ServiceException("合作方类型不能为空");
                }
                this.counterpartService.insertByBo(part);

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、合作方").append(vo.getContractCounterpartName())
                    .append(" 导入成功");
            } else if (isUpdateSupport) {

                successNum++;
                successMsg.append("<br/>").append(successNum).append("、合作方").append(vo.getContractCounterpartName())
                    .append(" 更新成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、合作方").append(vo.getContractCounterpartName())
                    .append(" 已存在");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + ("、合作方") + vo.getContractCounterpartName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<TContractCounterpartImportVo> getExcelResult() {
        return new ExcelResult<TContractCounterpartImportVo>() {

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
            public List<TContractCounterpartImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
