package com.ruoyi.lucene.model;

import java.util.List;

import lombok.Data;

@Data
public class SearchResult {
	List<DocumentModel> documents;
	long total; //查询到多少条
	long showMax; //显示多少条
}
