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

package com.ruoyi.event;

public enum ContractEventEnum {
    add("add", "合同新建"), audit("audit", "发起审批"),

    auditPass("auditPass", "审核通过"), auditReject("auditReject", "审核拒绝"), seal("seal", "发起盖章"),
    sealPass("sealPass", "盖章通过"), sealReject("sealReject", "盖章拒绝"), sealToCancel("sealToCancel", "盖章合同作废"),
    uploadSeal("uploadSeal", "上传双章文件"), reviewPass("reviewPass", "复核通过"), reviewReject("reviewReject", "复核不通过"),
    change("change", "发起变更"), changePass("changePass", "变更通过"), changeReject("changeReject", "变更拒绝"),

    changeSeal("changeSeal", "变更单发起盖章"), changeSealPass("changeSealPass", "变更单盖章通过"),
    changeSealReject("changeSealReject", "变更单盖章拒绝"), changeUploadSeal("changeUploadSeal", "变更单上传双章文件"),
    changeReviewPass("changeReviewPass", "变更复核通过"), changeReviewReject("changeReviewReject", "变更复核不通过"),

    archive("archive", "合同归档"), borrow("borrow", "合同借阅"), borrowPass("borrowPass", "借阅通过"),
    borrowReject("borrowReject", "借阅不通过"),

    closeContract("closeContract", "合同关闭"),

    download("download", "合同下载"), fileView("fileView", "合同文件查看"), contractView("contractView", "合同查看");

    private String index;
    private String name;

    ContractEventEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public String getIndex() {
        return index;
    }

    public void setIndex(String index) {
        this.index = index;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static ContractEventEnum findEnumByindex(String index) {
        for (ContractEventEnum statusEnum : ContractEventEnum.values()) {
            if (statusEnum.getIndex().equals(index)) {
                return statusEnum;
            }
        }
        throw new IllegalArgumentException("index is invalid");
    }
}