package com.ruoyi.lucene.service;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.lucene.queryparser.classic.ParseException;
import org.apache.lucene.search.highlight.InvalidTokenOffsetsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.contract.domain.ContractDraft;
import com.ruoyi.contract.domain.bo.ContractChangeFormBo;
import com.ruoyi.contract.domain.vo.ContractChangeFormVo;
import com.ruoyi.contract.domain.vo.ContractDraftFilesVo;
import com.ruoyi.contract.enums.ChangeEnums;
import com.ruoyi.contract.enums.ContractEnums;
import com.ruoyi.contract.enums.ContractEnums.ReviewStatusEnums;
import com.ruoyi.contract.mapper.ContractDraftMapper;
import com.ruoyi.contract.service.IContractChangeFormService;
import com.ruoyi.contract.service.IContractDraftFilesService;
import com.ruoyi.event.ChangeStatusChangeEvent;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.lucene.IndexUtil;
import com.ruoyi.lucene.TikaUtils;
import com.ruoyi.lucene.model.DocumentModel;
import com.ruoyi.lucene.model.SearchResult;
import com.ruoyi.system.domain.bo.SysTenantBo;
import com.ruoyi.system.domain.vo.SysTenantVo;
import com.ruoyi.system.service.ISysTenantService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.SysLoginService;
import com.xxl.job.core.handler.annotation.XxlJob;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;

@Service
public class LuceneService {
	@Autowired
	private ContractDraftMapper contractDraftMapper;
	@Autowired
	private IContractDraftFilesService contractDraftFilesService;
	@Autowired
	private IContractChangeFormService contractChangeFormService;
	@Autowired
	private IConfFileService confFileService;
	@Autowired
	private ISysTenantService sysTenantService;
	
	public static final String redisKey = "LuceneStack";
	 
	//在redis中添加待索引合同
	public synchronized void addIndexStack(String contractId) {
		List<Object> contractIds = RedisUtils.getCacheList(redisKey);
		if(contractIds == null) {
			contractIds = new ArrayList<Object>();
		}
		contractIds.add(contractId);
		RedisUtils.deleteObject(redisKey);
		RedisUtils.setCacheList(redisKey, contractIds);
	}
	
	public SearchResult searchDocument(String content) throws IOException, ParseException, InvalidTokenOffsetsException {
		//TODO解析数据权限,目前没有开发
		List<String> permissionUser = new ArrayList<String>();
		return IndexUtil.searchIndex(content, permissionUser, RuoYiConfig.getLucenePath());
	}
	
	//@Scheduled(cron="0 0/30 * * * ? ")
	@XxlJob("luceneCreateIndex")
	public void createIndex() throws IOException {
		if(RedisUtils.hasKey(redisKey)) {
			List<Object> contractIds = RedisUtils.getCacheList(redisKey);
			RedisUtils.deleteObject(redisKey);
			if(contractIds != null && contractIds.size()>0) {
				for(Object s:contractIds) {
					this.createIndexByContractId((String) s);
				}
			}
		}
	}
	
	public void createIndexByContractId(String contractId) throws IOException {
		//清除合同下的所有索引
		IndexUtil.deleteByContractId(RuoYiConfig.getLucenePath(), contractId);
		ContractDraft draft = contractDraftMapper.selectByIdInAllTenant(contractId);
		
		//查询合同文件
		ContractDraftFilesVo draftFiles = contractDraftFilesService.queryDraftFileByContractIdInAllTenant(draft.getId(),
				draft.getFileGroupsVersionName());
		//查询合同变更文件
		ContractChangeFormBo changeBo = new ContractChangeFormBo();
		changeBo.setContractId(Long.valueOf(draft.getId()));
		changeBo.setChangeStatus(ChangeEnums.ChangeStatusEnums.done.getIndex());
		List<ContractChangeFormVo> changes = contractChangeFormService.queryListInAllTenant(changeBo);
		
		//合同文件创建索引
		JSONArray fileArray = JSONUtil.parseArray(draftFiles.getFileGroupsJson());
		for(int i=0;i<fileArray.size();i++) {
			this.createIndexByFile(draft, fileArray.getJSONObject(i).getStr("uid"), fileArray.getJSONObject(i).getStr("name"));
		}
		
		//变更文件创建索引
		for(ContractChangeFormVo vo: changes) {
			JSONArray changeArray = JSONUtil.parseArray(vo.getUploadFile());
			for(int i=0;i<changeArray.size();i++) {
				this.createIndexByFile(draft, changeArray.getJSONObject(i).getStr("uid"), changeArray.getJSONObject(i).getStr("name"));
			}
		}
	}
	
	private void createIndexByFile(ContractDraft draft, String fileId, String fileName) throws IOException {
		String suff = FileUtil.getSuffix(fileName.toLowerCase());
		if(suff.equals("doc") || suff.equals("docx") || 
				suff.equals("xls") || suff.equals("xlsx") || suff.equals("pdf")) {
			try {
				String filePath = confFileService.getFilePathInAllTenant(Long.valueOf(fileId));
				File file = new File(filePath);
				System.out.println(filePath);
				if(file.exists()) {
					String s = TikaUtils.getTika().parseToString(new File(filePath));
					if(s.length() > 0) {
						DocumentModel model = new DocumentModel();
						model.setFileId(fileId);
						model.setFileName(fileName);
						model.setContractCode(draft.getContractCode());
						model.setContractId(draft.getId());
						model.setContractName(draft.getContractName());
						model.setChargeId(draft.getContractChargeId());
						model.setChargeName(draft.getContractChargeName());
						model.setDrafterId(draft.getDrafterId());
						model.setContent(s);
						model.setType(suff);
						model.setTenantId(draft.getTenantId());
						List<DocumentModel> list = new ArrayList<DocumentModel>();
						list.add(model);
						IndexUtil.createIndex(list, RuoYiConfig.getLucenePath());
					}
				}
				
			} catch (Exception e) {
				//查找读取文件异常，直接跳过
				e.printStackTrace();
			}
		}
	}
	
	public void createAllIndex() throws IOException {
	    
		//删除所有index
		IndexUtil.deleteAll(RuoYiConfig.getLucenePath());
		
		//查询全部合同并且索引
		List<String> status = new ArrayList<String>();
		status.add(ContractEnums.ContractStatusEnums.canceled.getIndex());
		status.add(ContractEnums.ContractStatusEnums.done.getIndex());
		status.add(ContractEnums.ContractStatusEnums.fulfil.getIndex());
		status.add(ContractEnums.ContractStatusEnums.suspend.getIndex());
		status.add(ContractEnums.ContractStatusEnums.signed.getIndex());
		status.add(ContractEnums.ContractStatusEnums.signing.getIndex());
		
		LambdaQueryWrapper<ContractDraft> draftQuery = new LambdaQueryWrapper<ContractDraft>();
		draftQuery.in(ContractDraft::getContractStatus, status);
		draftQuery.eq(ContractDraft::getDelFlag, "0");
		
		List<ContractDraft> drafts = contractDraftMapper.selectContractInAllTenant(draftQuery);
		for(ContractDraft doc:drafts) {
			this.createIndexByContractId(doc.getId());
		}
		
	}
	
	@EventListener
	public void contractStatusChange(ContractEvent event) {
		if(event.getContractEventType().getIndex().equals(ContractEventEnum.auditPass.getIndex())
				||event.getContractEventType().getIndex().equals(ContractEventEnum.reviewPass.getIndex())
				||event.getContractEventType().getIndex().equals(ContractEventEnum.sealPass.getIndex())
				||event.getContractEventType().getIndex().equals(ContractEventEnum.sealToCancel.getIndex())) {
			this.addIndexStack(event.getContractId());
		}
	}
	
	@EventListener
	public void contractChangeEvent(ChangeStatusChangeEvent event) {
		if(event.getAction().equals(ChangeStatusChangeEvent.ACTION_AUDIT_SUCCESS)
				||event.getAction().equals(ChangeStatusChangeEvent.ACTION_REVIEW_SUCCESS)
				||event.getAction().equals(ChangeStatusChangeEvent.ACTION_STAMP_SCUCESS)) {
			this.addIndexStack(event.getContractId());
		}
	}
}
