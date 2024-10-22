package com.ruoyi.contract.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.conf.domain.vo.ConfFileVo;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.contract.domain.bo.ContractQualificationApplyBo;
import com.ruoyi.contract.domain.vo.ContractQualificationApplyVo;
import com.ruoyi.contract.service.IContractQualificationApplyService;
import com.ruoyi.util.ZipDownloadUtil;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;

/**
 * 资质申请Controller
 *
 * @author ruoyi
 * @date 2024-06-16
 */
@Validated
@Api(value = "资质申请控制器", tags = {"资质申请管理"})
@RequiredArgsConstructor
@RestController
@RequestMapping("/contract/qualificationApply")
public class ContractQualificationApplyController extends BaseController {

    private final IContractQualificationApplyService iContractQualificationApplyService;
    private final IConfFileService iConfFileService;
    
    

    /**
     * 查询我的资质申请列表
     */
    @ApiOperation("查询资质申请列表")
    @SaCheckPermission("contract:qualificationApply:myList")
    @GetMapping("/myList")
    public TableDataInfo<ContractQualificationApplyVo> myList(ContractQualificationApplyBo bo, PageQuery pageQuery) {
        bo.setQualificationApplyUser(LoginHelper.getUserId().toString());
        bo.setTabFlag(ContractQualificationApplyBo.BORROW_LIST);
    	return iContractQualificationApplyService.queryPageList(bo, pageQuery);
    }
    
    /**
     * 查询我的资质申请列表
     */
    @ApiOperation("查询资质申请列表")
    @SaCheckPermission("contract:qualificationApply:myList")
    @GetMapping("/historyList")
    public TableDataInfo<ContractQualificationApplyVo> historyList(ContractQualificationApplyBo bo, PageQuery pageQuery) {
        bo.setQualificationApplyUser(LoginHelper.getUserId().toString());
        bo.setTabFlag(ContractQualificationApplyBo.HISTORY_LIST);
    	return iContractQualificationApplyService.queryPageList(bo, pageQuery);
    }
    
    /**
     * 查询资质申请列表
     */
    @ApiOperation("查询资质申请列表")
    @SaCheckPermission("contract:qualificationApply:list")
    @GetMapping("/list")
    public TableDataInfo<ContractQualificationApplyVo> list(ContractQualificationApplyBo bo, PageQuery pageQuery) {
        bo.setQualificationApplyStatus("1");
    	return iContractQualificationApplyService.queryPageList(bo, pageQuery);
    }
    
    /**
     * 查询在借的资质申请列表
     */
    @ApiOperation("查询资质申请列表")
    @SaCheckPermission("contract:qualificationApply:list")
    @GetMapping("/borrowingList")
    public TableDataInfo<ContractQualificationApplyVo> borrowingList(ContractQualificationApplyBo bo, PageQuery pageQuery) {
        bo.setQualificationApplyStatus("2");
    	return iContractQualificationApplyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出资质申请列表
     */
    @ApiOperation("导出资质申请列表")
    @SaCheckPermission("contract:qualificationApply:export")
    @Log(title = "资质申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ContractQualificationApplyBo bo, HttpServletResponse response) {
        List<ContractQualificationApplyVo> list = iContractQualificationApplyService.queryList(bo);
        ExcelUtil.exportExcel(list, "资质申请", ContractQualificationApplyVo.class, response);
    }

    /**
     * 获取资质申请详细信息
     */
    @ApiOperation("获取资质申请详细信息")
    @SaCheckPermission("contract:qualificationApply:query")
    @GetMapping("/{id}")
    public R<ContractQualificationApplyVo> getInfo(@ApiParam("主键")
                                     @NotNull(message = "主键不能为空")
                                     @PathVariable("id") String id) {
        return R.ok(iContractQualificationApplyService.queryById(id));
    }

    /**
     * 登录人资质申请
     */
    @ApiOperation("新增资质申请")
    @SaCheckPermission("contract:qualificationApply:add")
    @Log(title = "资质申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ContractQualificationApplyBo bo) {
    	String flag = "newAdd";
        return toAjax(iContractQualificationApplyService.insertByBo(bo,flag) ? 1 : 0);
    }
    
    /**
     * 资质代申请
     */
    @ApiOperation("资质代申请")
    @SaCheckPermission("contract:qualificationApply:proxyAdd")
    @Log(title = "资质申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/proxyAdd")
    public R<Void> proxyAdd(@Validated(AddGroup.class) @RequestBody ContractQualificationApplyBo bo) {
    	String flag = "proxyAdd";
    	bo.setRemarks(LoginHelper.getLoginUser().getNickName()+"代发起申请："+bo.getRemarks());
    	return toAjax(iContractQualificationApplyService.insertByBo(bo,flag) ? 1 : 0);
    }
    
    /**
     * 收回资质借阅
     */
    @ApiOperation("收回资质借阅")
    @SaCheckPermission("contract:qualificationApply:back")
    @Log(title = "资质申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @GetMapping("/preBack/{id}")
    public R<Void> preBack(@ApiParam("主键串") @NotEmpty(message = "主键不能为空") @PathVariable String id) {
        return toAjax(iContractQualificationApplyService.preBack(id) ? 1 : 0);
    }

    /**
     * 修改资质申请
     */
    @ApiOperation("修改资质申请")
    @SaCheckPermission("contract:qualificationApply:edit")
    @Log(title = "资质申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ContractQualificationApplyBo bo) {
        return toAjax(iContractQualificationApplyService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除资质申请
     */
    @ApiOperation("删除资质申请")
    @SaCheckPermission("contract:qualificationApply:remove")
    @Log(title = "资质申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@ApiParam("主键串")
                                       @NotEmpty(message = "主键不能为空")
                                       @PathVariable String[] ids) {
        return toAjax(iContractQualificationApplyService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
    
    @ApiOperation("资质申请-审批")
    @SaCheckPermission("contract:qualificationApply:applySign")
    @PostMapping("/applySign")
    public R<Void> applySign(@RequestBody ContractQualificationApplyBo bo) {

    	if("2".equals(bo.getQualificationApplyStatus())) {
    		return toAjax(iContractQualificationApplyService.applyPass(bo) ? 1 : 0);
    	} else if("3".equals(bo.getQualificationApplyStatus())){
    		return toAjax(iContractQualificationApplyService.applyRefuse(bo) ? 1 : 0);
    	}
    	return R.ok();
    }
    
    /**
     * 资质申请-申请通过
     * 
     * @param bo
     * @return
     */
    @ApiOperation("资质申请-申请通过")
    @PostMapping("/applyPass")
    public R<Void> applyPass(@RequestBody ContractQualificationApplyBo bo) {

        return toAjax(iContractQualificationApplyService.applyPass(bo) ? 1 : 0);
    }

    /**
     * 资质申请-拒绝申请
     * 
     * @param bo
     * @return
     */
    @ApiOperation("资质申请-拒绝申请")
    @PostMapping("/applyRefuse")
    public R<Void> applyRefuse(@RequestBody ContractQualificationApplyBo bo) {

        return toAjax(iContractQualificationApplyService.applyRefuse(bo) ? 1 : 0);
    }
    
    /**
     * 获取需要下载的资质文件
     */
    @ApiOperation("获取资质文件")
    @SaCheckPermission("contract:qualificationApply:download")
    @GetMapping("/details/{id}")
    public R<ContractQualificationApplyVo> getFiles(@ApiParam("主键") @NotNull(message = "主键不能为空") @PathVariable("id") String id) {
        return R.ok(iContractQualificationApplyService.queryFilesById(id));
    }
    
    /**
     * 资质文件打包下载
     * @param files
     * @param id
     * @param name
     * @param response
     * @throws IOException
     */
    @ApiOperation(" 资质文件打包下载")
    @SaCheckPermission("contract:qualificationApply:download")
    @Log(title = " 资质文件打包下载", businessType = BusinessType.DOWNLOAD)
    @PostMapping("/downloadZip")
    public void downloadZip(@RequestBody List<Long> files,HttpServletResponse response) throws IOException {

    	// TODO 增加审核通过后的资质申请才可以进行文件下载
        List<ConfFileVo> downloadFiles = this.iConfFileService.listByIds(files);
        String zipFile = RuoYiConfig.getTempPath();
        String path = ZipDownloadUtil.batchDownload(zipFile, downloadFiles);

        // 下载名称
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
        FileUtils.setAttachmentResponseHeader(response, "资质文件.zip");
        FileUtils.writeBytes(path, response.getOutputStream());
    }
}
