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

package com.ruoyi.contract.model;

import lombok.Data;

@Data
public class ContractDraftFilesModel implements Comparable<ContractDraftFilesModel> {
    public static final String MAIN_FILE = "0"; // 正文
    public static final String ATTACHMENT_FILE = "1"; // 附件

    public static final String FROM_UPLOAD = "upload"; // 正文
    public static final String FROM_TEMPLATE = "template"; // 附件

    private String uid;
    private String name;
    private String from;
    private String type;
    private String url;
    private int index; //用于批量合同中，区分文件归属于哪个合同

    @Override
    public int compareTo(ContractDraftFilesModel o) {
        // 正文优先级最高
        if (!o.getType().equals(this.getType())) {
            if (o.getType().equals(MAIN_FILE)) {
                return 1;
            } else {
                return -1;
            }
        }

        // 模板排序靠前
        if (!o.getFrom().equals(this.getFrom())) {
            if (o.getFrom().equals(FROM_TEMPLATE)) {
                return 1;
            } else {
                return -1;
            }
        }

        return 0;
    }
}