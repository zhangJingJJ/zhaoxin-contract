package com.ruoyi.system.domain;

import java.util.List;

import lombok.Data;

@Data
public class MyTree<T>{
	private String label;
	private T parentId;
	private T id;
	private Long weight;
	private List<MyTree<T>> children;
}
