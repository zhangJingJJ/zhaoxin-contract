package com.ruoyi.lucene.model;

import lombok.Data;

@Data
public class DocumentModel {
	private String content;
	private String chargeId;
	private String drafterId;
	private String contractId;
	private String contractCode;
	private String contractName;
	private String chargeName;
	private String fileId;
	private String fileName;
	private String type; //文件类型
	private String contentShow; //高亮显示的内容
	private String tenantId; //文档归属的租户
}
