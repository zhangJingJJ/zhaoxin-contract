package com.ruoyi.web.controller.common;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.HandlerMapping;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.service.ISysConfigService;

import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.util.IdUtil;

/**
 * 通用请求处理
 * 
 * @author ruoyi
 */
@RestController
public class CommonController
{
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    private ServerConfig serverConfig;
    @Value("${justauth.type.DINGTALK.enabled}")
    private String dingEnabled;
    
    @GetMapping("/common/config")
    public R<Map<String, String>> getConfig() {
    	Map<String,String> map = new HashMap<String,String>();
    	ISysConfigService sysConfigService = SpringUtils.getBean(ISysConfigService.class);
    	String companyName = sysConfigService.selectConfigByKey("company.name");
    	String copyright = sysConfigService.selectConfigByKey("company.copyright");
    	String systemName = sysConfigService.selectConfigByKey("company.systemName");
    	String tianyanchaEnable = sysConfigService.selectConfigByKey("sys.tianyancha.enable");
    	String usccEnable = sysConfigService.selectConfigByKey("sys.tianyancha.usccEnable");
    	
    	String reviseEnable = sysConfigService.selectConfigByKey("sys.revise.enable");
    	String templateMergeEnable = sysConfigService.selectConfigByKey("sys.templateMerge.enable");
    	String drafterTask = sysConfigService.selectConfigByKey("sys.workflow.drafterTask");
    	
    	map.put("companyName", companyName);
    	map.put("copyright", copyright);
    	map.put("systemName", systemName);
    	map.put("tianyanchaEnable", tianyanchaEnable);
    	map.put("usccEnable", usccEnable);
    	map.put("reviseEnable", reviseEnable);
    	map.put("templateMergeEnable", templateMergeEnable);
    	map.put("drafterTask", drafterTask);
    	map.put("dingEnabled", dingEnabled);
    	return R.ok(map);
    }

    /**
     * 通用上传请求
     */
    @PostMapping("/common/upload")
    public R<Map<String, Object>> uploadFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            Map<String,Object> result = new HashMap<String,Object>();
            result.put("fileName", fileName);
            result.put("uid", IdUtil.fastSimpleUUID());
            result.put("realName", file.getOriginalFilename());
            result.put("url", url);
            return R.ok(result);
        }
        catch (Exception e)
        {
            return R.fail(e.getMessage());
        }
    }
    
    /**
     * 文档比对功能上传
     */
    @PostMapping("/common/upload/compare")
    public R<Map<String, Object>> uploadCompareFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RuoYiConfig.getTempPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            Map<String,Object> result = new HashMap<String,Object>();
            result.put("fileName", fileName);
            result.put("uid", IdUtil.fastSimpleUUID());
            result.put("realName", file.getOriginalFilename());
            result.put("url", url);
            return R.ok(result);
        }
        catch (Exception e)
        {
            return R.fail(e.getMessage());
        }
    }
    
    /**
     * 图片预览的实现
     */
    @GetMapping(value = "/profile/**")
    public void view(HttpServletRequest request, HttpServletResponse response) {
        // ISO-8859-1 ==> UTF-8 进行编码转换
        String imgPath = extractPathFromPattern(request);
        if(StringUtils.isEmpty(imgPath) || imgPath=="null"){
            return;
        }
        String ext = FileNameUtil.extName(imgPath);
        
        //判断是否是图片
        if(!Arrays.asList(MimeTypeUtils.IMAGE_EXTENSION).contains(ext)) {
        	return;
        }
        
        // 其余处理略
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            imgPath = imgPath.replace("..", "").replace("../","");
            if (imgPath.endsWith(",")) {
                imgPath = imgPath.substring(0, imgPath.length() - 1);
            }
            String filePath = RuoYiConfig.getProfile() +File.separator + imgPath;

            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.writeBytes(filePath, response.getOutputStream());
        } catch (IOException e) {
            log.error("预览文件失败" + e.getMessage());
            response.setStatus(404);
            e.printStackTrace();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                }
            }
        }

    }
    
    /**
     *  把指定URL后的字符串全部截断当成参数
     *  这么做是为了防止URL中包含中文或者特殊字符（/等）时，匹配不了的问题
     * @param request
     * @return
     */
    private static String extractPathFromPattern(final HttpServletRequest request) {
        String path = (String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE);
        String bestMatchPattern = (String) request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
        return new AntPathMatcher().extractPathWithinPattern(bestMatchPattern, path);
    }

    /**
     * 本地资源通用下载,可以参考使用
     */
    @PostMapping("/common/download/resource")
    public void resourceDownload(String resource, HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        try
        {
            if (!FileUtils.checkAllowDownload(resource))
            {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }
    
    @RequestMapping("/common/temp/resource")
    public void tempShow(String resource,String tenantId, HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
    	if(!resource.startsWith(Constants.RESOURCE_PREFIX + "/temp")) {
    		throw new ServiceException("获取文件失败，权限不足");
    	}
    	
        try
        {
            if (!FileUtils.checkAllowDownload(resource))
            {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = RuoYiConfig.getProfile(tenantId);
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }
}
