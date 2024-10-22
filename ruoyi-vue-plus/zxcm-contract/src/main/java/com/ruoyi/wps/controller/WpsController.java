package com.ruoyi.wps.controller;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.druid.util.StringUtils;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.event.ContractEvent;
import com.ruoyi.event.ContractEventEnum;
import com.ruoyi.onlyoffice.enums.Action;
import com.ruoyi.onlyoffice.enums.Type;
import com.ruoyi.onlyoffice.filemodel.OnlyofficeFileModel;
import com.ruoyi.onlyoffice.filemodel.User;
import com.ruoyi.onlyoffice.services.configurers.FileConfigurer;
import com.ruoyi.onlyoffice.services.configurers.wrappers.DefaultFileWrapper;
import com.ruoyi.util.WpsUtil;
import com.ruoyi.wps.domain.UrlModel;
import com.ruoyi.wps.enums.WpsBusinessType;
import com.ruoyi.wps.service.JwtManager;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.io.FileTypeUtil;
import cn.hutool.core.io.file.FileNameUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Validated
@Api(value = "获取第三方合同编辑工具配置", tags = {"获取第三方合同编辑工具配置"})
@RestController
@RequestMapping("/wps")
public class WpsController {

    @Autowired
    private IConfFileService confFileService;
    @Autowired
    private FileConfigurer<DefaultFileWrapper> fileConfigurer;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Value("${wps.appid}")
    private String appId;
    @Value("${wps.secret}")
    private String secret;
    @Value("${wps.wpsdomain}")
    private String wpsdomain;
    @Value("${wps.downloadurl}")
    private String downloadurl;
    @Value("${onlineEditor}")
    private String onlineEditor;
    @Value("${onlyoffice.domain}")
    private String onlyofficeDomain;
    @Value("${onlyoffice.port}")
    private String onlyofficePort;
    @Value("${onlyoffice.callbackUrl}")
    private String onlyofficeCallbackUrl;
    @Value("${onlyoffice.plugin}")
    private String plugin;
    @Value("${onlyofficeMobile.domain}")
    private String onlyofficeMobileDomain;
    @Value("${onlyofficeMobile.port}")
    private String onlyofficeMobilePort;
    @Value("${onlyofficeMobile.callbackUrl}")
    private String onlyofficeMobileCallbackUrl;
    @Value("${onlyofficeMobile.plugin}")
    private String mobilePlugin;
    
    @Autowired
    private JwtManager jwtManager;

    @ApiOperation("获取文件配置信息")
    @RequestMapping(value = "/weboffice/getConfig", method = RequestMethod.GET)
    @ResponseBody
    public R<UrlModel> getConfig(@RequestParam("_w_fileid") String fileId,
        @RequestParam("_w_business_type") String businessType, @RequestParam("_w_file_role") String fileRole,
        @RequestParam("_w_contract_id") String contractId, @RequestParam("isEdit") String isEdit,
        @RequestParam("isReview") String isReview, @RequestParam("isMobile") String isMobile) throws IOException {
        String suffix = "";
        String fileName = "";
        if (WpsBusinessType.TMPL_MAIN.name().equals(businessType)) {// 模板主文件
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
        } else if (WpsBusinessType.TMPL_ATTACH.name().equals(businessType)) {
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
        } else {
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
        }
        UrlModel model = new UrlModel();
        model.setFileName(fileName);
        model.setEditorType(onlineEditor);
        model.setFileType(suffix);
        return R.ok(model);
    }

    @ApiOperation("获取文档编辑器参数")
    @RequestMapping(value = "/weboffice/geturl", method = RequestMethod.GET)
    @ResponseBody
    public R<UrlModel> getUrl(@RequestParam("_w_fileid") String fileId,
        @RequestParam("_w_business_type") String businessType, @RequestParam("_w_file_role") String fileRole,
        @RequestParam("_w_contract_id") String contractId, @RequestParam("isEdit") String isEdit,
        @RequestParam("isReview") String isReview, @RequestParam("isMobile") String isMobile) throws IOException {
        String suffix = "";
        String fileName = "";
        String key = "";
        if (WpsBusinessType.TMPL_MAIN.name().equals(businessType)) {// 模板主文件
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
            key = confFile.getOnlyofficeKey();
            if (StringUtils.isEmpty(key)) {
                confFile = confFileService.changeKey(confFile.getId());
                key = confFile.getOnlyofficeKey();
            }
        } else if (WpsBusinessType.TMPL_ATTACH.name().equals(businessType)) {
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
            key = confFile.getOnlyofficeKey();
            if (StringUtils.isEmpty(key)) {
                confFile = confFileService.changeKey(confFile.getId());
                key = confFile.getOnlyofficeKey();
            }
        } else {
            ConfFile confFile = confFileService.getById(Long.valueOf(fileId));
            suffix = WpsUtil.getSuffix(confFile.getFileName());
            fileName = confFile.getOriginalName();
            key = confFile.getOnlyofficeKey();
            if (StringUtils.isEmpty(key)) {
                confFile = confFileService.changeKey(confFile.getId());
                key = confFile.getOnlyofficeKey();
            }
        }

        if (!StringUtils.isEmpty(contractId)) {
            ContractEvent event1 = new ContractEvent(this, contractId, ContractEventEnum.fileView);
            applicationEventPublisher.publishEvent(event1);
        }

        String type = WpsUtil.getShortType(suffix);

        UrlModel model = new UrlModel();
        // 判断配置的文档预览和编辑的工具，是wps还是onlyoffice
        if (onlineEditor.equals("wps")) {
            String url = wpsdomain + "/office/" + type + "/" + fileId + "?";
            Map<String, String> paramMap = new HashMap<String, String>();
            paramMap.put("_w_appid", appId);
            paramMap.put("_w_business_type", businessType);
            paramMap.put("_w_file_role", fileRole);
            paramMap.put("_w_fileid", fileId);
            paramMap.put("_w_contract_id", contractId);
            paramMap.put("_w_tokentype", "1");

            String signature = WpsUtil.getSignature(paramMap, secret);
            url += WpsUtil.getUrlParam(paramMap) + "&_w_signature=" + signature;
            model.setToken(StpUtil.getTokenValue());
            model.setWpsUrl(url);
            model.setFileName(fileName);
            model.setEditorType(onlineEditor);
            model.setFileType(suffix);
        } else if (onlineEditor.equals("onlyoffice")) {
            model.setFileType(suffix); 
            boolean canEdit = false;
            if (!StringUtils.isEmpty(isEdit) && isEdit.equals("true")) {
                canEdit = true;
            }
            boolean canReview = false;
            if (!StringUtils.isEmpty(isReview) && isReview.equals("true")) {
                canReview = true;
            }
            canReview = this.canReview(canReview, fileId);

            Map<String, String> paramMap = new HashMap<String, String>();
            paramMap.put("fileId", fileId);
            paramMap.put("contract_id", contractId);

            User user = new User();
            user.setName(LoginHelper.getLoginUser().getNickName());
            user.setId("" + LoginHelper.getUserId());

            Type showType = Type.desktop;
            String onlyofficeDomain = this.onlyofficeDomain;
            String onlyofficePort = this.onlyofficePort;
            String onlyofficeCallbackUrl = this.onlyofficeCallbackUrl;
            String plugin = this.plugin;
            
            if (!StringUtils.isEmpty(isMobile) && isMobile.equals("true")) {
                showType = Type.mobile;
                onlyofficeDomain = this.onlyofficeMobileDomain;
                onlyofficePort = this.onlyofficeMobilePort;
                onlyofficeCallbackUrl = this.onlyofficeMobileCallbackUrl;
                plugin = this.mobilePlugin;
            } else {
                showType = Type.desktop;
            }
            
            List<String> pluginData = new ArrayList<String>();
            pluginData.add(plugin);


            OnlyofficeFileModel fileModel = fileConfigurer.getFileModel(DefaultFileWrapper.builder().fileId(fileId)
                .fileName(fileName).key(key).canEdit(canEdit).canReview(canReview)
                .callbackUrl(onlyofficeCallbackUrl + "/save?fileId=" + fileId + "&contractId=" + contractId
                    + "&loginToken=" + StpUtil.getTokenValue())
                .url(onlyofficeCallbackUrl + "/download/" + fileId + "?fileId=" + fileId + "&contractId=" + contractId
                    + "&loginToken=" + StpUtil.getTokenValue())
                .type(showType).lang("zh-CN").action(canEdit ? Action.edit : Action.view).user(user)
                .pluginsData(pluginData)
                // .actionData(actionLink)
                .build());

            model.setEditorType(onlineEditor);
            model.setOnlyofficeModel(fileModel);
            model.setFileName(fileName);
            model.setFileType(suffix);
            model.setOnlyofficeDomain(onlyofficeDomain + ":" + onlyofficePort);
        }

        return R.ok(model);
    }

    public boolean canReview(boolean review, String fileId) throws IOException {

        String path = confFileService.getFilePath(Long.valueOf(fileId));
        String ext = FileNameUtil.extName(path);

        if ("doc".equals(ext) || "docx".equals(ext)) {
            String type = FileTypeUtil.getTypeByPath(path);
            FileInputStream fis = new FileInputStream(path);
            if ("doc".equals(type)) {

                HWPFDocument hwpfDocument = new HWPFDocument(fis);
                try {
                    if (hwpfDocument.getDocProperties().isFProtEnabled()) {
                        // System.out.println("文档设置了限制编辑功能");
                        hwpfDocument.close();
                        fis.close();
                        return false;
                    }
                } catch (Exception e) {
                    // 有可能文档会报空指针，空指针默认就是没有限制编辑

                }
                hwpfDocument.close();
                fis.close();
            }

            if ("zip".equals(type)) {
                XWPFDocument document = new XWPFDocument(fis);
                try {
                    if (document.isEnforcedProtection()) {
                        // System.out.println("文档设置了限制编辑功能");
                        document.close();
                        fis.close();
                        return false;
                    }
                } catch (Exception e) {
                    // 有可能文档会报空指针，空指针默认就是没有限制编辑

                }

                document.close();
                fis.close();
            }
        }

        return review;
    }

//    private String getFileType(FileInputStream fis) {
//
//        try (ZipInputStream zis = new ZipInputStream(fis)) {
//            ZipEntry entry = zis.getNextEntry();
//            zis.close();
//            // .docx files are ZIP archives that start with a [Content_Types].xml entry
//            if (entry != null && entry.getName().equals("[Content_Types].xml")) {
//                return "docx";
//            }
//            // .doc files do not have a ZIP structure
//            return "doc";
//        } catch (Exception e) {
//            throw new ServiceException("解析文档格式错误");
//        }
//    }

    public static void main(String args[]) throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Desktop\\测试.docx");
        try (ZipInputStream zis = new ZipInputStream(fis)) {
            ZipEntry entry = zis.getNextEntry();
            zis.close();
            // .docx files are ZIP archives that start with a [Content_Types].xml entry
            if (entry != null && entry.getName().equals("[Content_Types].xml")) {
                System.out.println("docx");
            }
            // .doc files do not have a ZIP structure
            System.out.println("doc");
        } catch (Exception e) {
            throw new ServiceException("解析文档格式错误");
        }
       
    }
}
