package com.ruoyi.creator.controller;

import com.ruoyi.core.ex.CommonException;
import com.ruoyi.core.model.LicenseCreatorParam;
import com.ruoyi.core.model.LicenseExtraParam;
import com.ruoyi.core.result.ResponseResult;
import com.ruoyi.core.service.AServerInfos;
import com.ruoyi.core.utils.CommonUtils;
import com.ruoyi.core.utils.DateUtils;
import com.ruoyi.creator.config.LicenseCreatorProperties;
import com.ruoyi.creator.service.LicenseCreatorService;

import org.assertj.core.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>用于生成证书文件 == !!!不能放在给客户部署的服务器上，以免客户自己调用生成lic</p>
 *
 * @author appleyk
 * @version V.0.2.1
 * @blob https://blog.csdn.net/appleyk
 * @date created on 11:36 下午 2020/8/21
 */
@CrossOrigin
@RestController
@RequestMapping("/license")
public class LicenseCreatorController {

    @Value("${springboot.license.server.prefix:http://localhost:8066/license/}")
    private String licPrefixUrl ;

    @Autowired
    private LicenseCreatorService creatorService ;

    @Autowired
    private LicenseCreatorProperties properties;

    /**
     * <p>生成证书</p>
     * @param param 生成证书需要的参数，如：
     *
     */
    @PostMapping("/generate")
    public ResponseResult generate(@RequestBody LicenseCreatorParam param) throws Exception {
        // 如果没有人为的指定lic要生成的位置，则程序自动处理
        if(CommonUtils.isEmpty(param.getLicensePath())){
            //设置格式
            SimpleDateFormat format =  new SimpleDateFormat("yyyyMMddHHmmss");
            String tempPath = properties.getTempPath();
            if(tempPath == null || "".equals(tempPath)){
                // 如果默认临时文件等于空的话，就获取当前服务执行的路径
                tempPath = AServerInfos.getServerTempPath();
            }
            // 根据时间戳，命名lic文件
            String licDir = tempPath+"/license/"+format.format(System.currentTimeMillis());
            File file = new File(licDir);
            if(!file.exists()){
               if(!file.mkdirs()){
                   throw new CommonException("创建目录"+licDir+",失败，请检查是是否有创建目录的权限或者手动进行创建！");
               }
            }
            param.setLicensePath(licDir + "/license.lic");
        }
        param.setLicUrl(licPrefixUrl+"download?path="+param.getLicensePath());
        return creatorService.generateLicense(param);
    }
    
    //生成证书
    public static void main(String args[]) throws CommonException {
    	//String mainBoardSerial = " 705a3b09-d2ce-44c4-aefb-23fccca3e652";
    	//String cpuSerial = "D3 06 00 00 FD FB 8B 07";
    	String company = "演示系统100用户授权（截止20241102）";
    	Long users = 100l;
    	
    	//生成通用的10用户限制的，不限制ip和硬件的证书
    	LicenseCreatorParam param = new LicenseCreatorParam();
    	param.setSubject("zxcm-license");
    	param.setPrivateAlias("privateKeys");
    	param.setKeyPass("zxkj001");
    	
    	param.setStorePass("zxkj001");
    	param.setPrivateKeysStorePath("/privateKeys.store");
    	param.setDescription("演示系统100用户授权");
    	param.setIssuedTime(new Date());
    	param.setExpiryTime(DateUtil.parse("2024-11-02"));
    	//param.setExpiryTime(DateUtils.addMonth(new Date(), 6));
    	LicenseExtraParam extra = new LicenseExtraParam();
    	
//检测硬件设备
//    	extra.setCpuCheck(true);
//    	extra.setBoardCheck(true);
//    	extra.setCpuSerial(cpuSerial);
//    	extra.setMainBoardSerial(mainBoardSerial);
//    	List<String> address = new ArrayList<String>();
//    	address.add("02-42-AC-1E-00-3C");
//    	extra.setMacAddress(address);
    	extra.setIpCheck(false);
    	extra.setMacCheck(false);
    	extra.setRegisterCheck(true);
    	extra.setRegisterAmount(users);
    	param.setLicenseCheck(extra);
    	
    	 String tempPath = "D:/肇新科技/license";
         if(tempPath == null || "".equals(tempPath)){
             // 如果默认临时文件等于空的话，就获取当前服务执行的路径
             tempPath = AServerInfos.getServerTempPath();
         }
         // 根据时间戳，命名lic文件
         SimpleDateFormat format =  new SimpleDateFormat("yyyyMM");
         String licDir = tempPath+"/license/"+format.format(System.currentTimeMillis())+"/"+company;
         File file = new File(licDir);
         if(!file.exists()){
            if(!file.mkdirs()){
                throw new CommonException("创建目录"+licDir+",失败，请检查是是否有创建目录的权限或者手动进行创建！");
            }
         }
         param.setLicensePath(licDir + "/license.lic");
         new LicenseCreatorService().generateLicense(param);
         System.out.println("创建成功"+licDir);
    }

    @GetMapping("/download")
    public void downLoad(@RequestParam(value = "path") String path, HttpServletRequest request, HttpServletResponse response) throws Exception{
        File file = new File(path);
        if(!file.exists()){
            response.setStatus(HttpStatus.NOT_FOUND.value());
            return;
        }
        InputStream is = new FileInputStream(file);
        String fileName = file.getName();
        // 设置文件ContentType类型，这样设置，会自动判断下载文件类型
        response.setContentType("multipart/form-data");
        // 设置编码格式
        response.setCharacterEncoding("UTF-8");
        // 设置可以识别Html文件
        response.setContentType("text/html");
        // 设置头中附件文件名的编码
        setAttachmentCoding(request, response, fileName);
        // 设置文件头：最后一个参数是设置下载文件名
//        response.setHeader("Content-Disposition", "attachment;fileName="+file.getName()+".lic");
        BufferedInputStream bis = new BufferedInputStream(is);
        OutputStream os = response.getOutputStream();
        byte[] buffer = new byte[1024 * 10];
        int length ;
        while ((length = bis.read(buffer, 0, buffer.length)) != -1) {
            os.write(buffer, 0, length);
        }
        os.close();
        bis.close();
        is.close();
    }

    private void setAttachmentCoding(HttpServletRequest request, HttpServletResponse response, String fileName) {
        String browser;
        try {
            browser = request.getHeader("User-Agent");
            if (-1 < browser.indexOf("MSIE 6.0") || -1 < browser.indexOf("MSIE 7.0")) {
                // IE6, IE7 浏览器
                response.addHeader("content-disposition", "attachment;filename="
                        + new String(fileName.getBytes(), "ISO8859-1"));
            } else if (-1 < browser.indexOf("MSIE 8.0")) {
                // IE8
                response.addHeader("content-disposition", "attachment;filename="
                        + URLEncoder.encode(fileName, "UTF-8"));
            } else if (-1 < browser.indexOf("MSIE 9.0")) {
                // IE9
                response.addHeader("content-disposition", "attachment;filename="
                        + URLEncoder.encode(fileName, "UTF-8"));
            } else if (-1 < browser.indexOf("Chrome")) {
                // 谷歌
                response.addHeader("content-disposition",
                        "attachment;filename*=UTF-8''" + URLEncoder.encode(fileName, "UTF-8"));
            } else if (-1 < browser.indexOf("Safari")) {
                // 苹果
                response.addHeader("content-disposition", "attachment;filename="
                        + new String(fileName.getBytes(), "ISO8859-1"));
            } else {
                // 火狐或者其他的浏览器
                response.addHeader("content-disposition",
                        "attachment;filename*=UTF-8''" + URLEncoder.encode(fileName, "UTF-8"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}