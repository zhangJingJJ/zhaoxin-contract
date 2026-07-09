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

package com.ruoyi.workflow.engine.designer.node;

import java.util.List;

import org.activiti.bpmn.model.ServiceTask;

import com.ruoyi.common.exception.ServiceException;


public class CopyNodeCreator {

    public static List<ServiceTask> create() {
        //TODO 开发抄送功能
        throw new ServiceException("当前版本暂不支持抄送节点，请先删除抄送节点后再保存流程。");
    }
}
