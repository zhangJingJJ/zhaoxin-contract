package com.ruoyi.coordinate.domain.vo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.util.JsonUtil;
import com.ruoyi.contract.model.ContractCollaborators;

import lombok.Data;

@Data
public class ContractCollabInfoVo {
    /**
     * 主键
     */
    private Long id;

    /**
     * 所属合同编号
     */
    private String contractId;

    private String fileId;

    /**
     * 类型 1提醒 2求助
     */
    private Integer type;
    /**
     * 原文位置
     */
    private String position;
    /**
     * 原文内容
     */
    private String content;
    /**
     * 书写的内容
     */
    private String remarks;
    /**
     * 0未审查（默认） 1 已审查
     */
    private Integer status;
    /**
     * 已经选择的审查人JSON，冗余 [{"id":"1629646797666590721","name":"赵六","parentId":"dept1629646060672851969"}]
     */
    private String checkers;

    private String createUserName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private String createBy;

    private String checkersUserName;

    private Integer buttonType;

    public Integer getButtonType() {
        String loginUseName = LoginHelper.getLoginUser().getUsername();
        String loginId = LoginHelper.getLoginUser().getUserId().toString();
        if (StringUtils.equals(createBy, loginUseName)) {// 发起人
            if (status == 0) {// 未审查
                return 2;// 显示 完成审查 按钮
            } else {
                return 3;// 不显示任何按钮
            }
        } else {// 协同人
            List<String> contractCollaboratorsIds = new ArrayList<>();
            List<ContractCollaborators> list = JsonUtil.getJsonToList(checkers, ContractCollaborators.class);
            Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
                contractCollaboratorsIds.add(list.get(index).getId());
            });
            if (contractCollaboratorsIds.contains(loginId)) {
                if (status == 0) {// 未审查
                    return 1;// 不显示任何按钮
                } else {
                    return 4;// 不显示任何按钮
                }
            } else {
                return 0; // 没有权限，右侧按钮也不能发言
            }
        }
    }

    public String getCheckersUserName() {
        if (StringUtils.isNotBlank(checkers)) {
            List<String> contractCollaboratorsNames = new ArrayList<>();
            List<ContractCollaborators> list = JsonUtil.getJsonToList(checkers, ContractCollaborators.class);
            Stream.iterate(0, i -> i + 1).limit(list.size()).forEach(index -> {
                contractCollaboratorsNames.add(list.get(index).getName());
            });
            return StringUtils.join(contractCollaboratorsNames, ",");
        }
        return "";
    }
}
