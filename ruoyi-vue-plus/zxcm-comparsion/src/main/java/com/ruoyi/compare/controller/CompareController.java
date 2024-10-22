package com.ruoyi.compare.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.compare.DiffUtil.Operation;
import com.ruoyi.compare.PDFComparsionHelper;
import com.ruoyi.compare.result.CompareResult;
import com.ruoyi.compare.result.CompareResultGroup;
import com.ruoyi.compare.result.CompareResultList;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.conf.service.IConfFileService;
import com.ruoyi.onlyoffice.ChangeFileToPDFService;
import cn.hutool.core.io.FileUtil;

@RestController
public class CompareController {

    @Autowired
    private IConfFileService confFileService;
    @Autowired
    private ChangeFileToPDFService changeService;

    @PostMapping("/compare/fileCompare")
    public R<Map<String, Object>> compare(@RequestBody JSONObject files) throws Exception {
        String oldFile = files.getString("oldFile");
        String newFile = files.getString("newFile");
        String localPath = RuoYiConfig.getProfile();
        String oldFilePath = localPath + StringUtils.substringAfter(oldFile, Constants.RESOURCE_PREFIX);
        String newFilePath = localPath + StringUtils.substringAfter(newFile, Constants.RESOURCE_PREFIX);

        Map<String, Object> result = compareImpl(changeDocToPdf(oldFilePath), changeDocToPdf(newFilePath));
        return R.ok(result);
    }

    // 盖章的时候比对
    @PostMapping("/compare/sealCompare")
    public R<Map<String, Object>> sealCompare(@RequestBody JSONObject files) throws Exception {
        String oldFile = files.getString("oldFileId");
        String newFile = files.getString("newFile");
        ConfFile file = confFileService.getById(Long.valueOf(oldFile));
        String localPath = RuoYiConfig.getProfile();
        String newFilePath = localPath + StringUtils.substringAfter(newFile, Constants.RESOURCE_PREFIX);
        Map<String, Object> result = compareImpl(changeDocToPdf(file), changeDocToPdf(newFilePath));
        return R.ok(result);
    }

    // 复核的时候比对,由于双章文档大概率是图片版本，这里不支持内容比对，仅仅实现格式转换。
    @PostMapping("/compare/reviewCompare")
    public R<Map<String, Object>> reviewCompare(@RequestBody JSONObject files) throws Exception {
        String oldFile = files.getString("oldFileId");
        String newFile = files.getString("newFileId");
        ConfFile oldConfFile = confFileService.getById(Long.valueOf(oldFile));
        ConfFile newConfFile = confFileService.getById(Long.valueOf(newFile));
        String newOldFile = changeDocToPdf(oldConfFile);
        String newNewFile = changeDocToPdf(newConfFile);
        if(newOldFile.contains("contract")) {
            newOldFile = "/profile/upload"+newOldFile.substring(RuoYiConfig.getUploadPath().length());
        }
        if(newOldFile.contains("temp")) {
            newOldFile = "/profile/temp"+newOldFile.substring(RuoYiConfig.getTempPath().length());
        }
        if(newNewFile.contains("contract")) {
            newNewFile = "/profile/upload"+newNewFile.substring(RuoYiConfig.getUploadPath().length());
        }
        if(newNewFile.contains("temp")) {
            newNewFile = "/profile/temp"+newNewFile.substring(RuoYiConfig.getTempPath().length());
        }
        
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("destOld", newOldFile);
        result.put("destNew", newNewFile);
        result.put("compareResult", null);
        result.put("id", UUID.fastUUID().toString());
        return R.ok(result);
    }

    private String changeDocToPdf(String filePath) throws IOException {
        String ext = FileUtil.getSuffix(filePath);
        String compareFile = "";

        // 判断文件夹是否存在，不存在就创建
        File desc = new File(filePath);

        if (!desc.exists()) {
            if (!desc.getParentFile().exists()) {
                desc.getParentFile().mkdirs();
            }
        }
        // 如果文档是word或者excel文档，做文档格式转换
        // 如果文档格式不支持，直接报错
        if (ext.equals("doc") || ext.equals("docx") || ext.equals("xls") || ext.equals("xlsx")) {
            compareFile = changeService.covertToPdf(new File(filePath));
        } else if (!ext.equals("pdf")) {
            throw new ServiceException("该文档无法进行比对，请先转为可比对的格式");
        } else {
            //复制一个文件到临时目录
            String destFile =
            RuoYiConfig.getTempPath() + File.separator + DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
            compareFile = destFile;
            FileUtil.copyFile(filePath, destFile);
        }
        return compareFile;
    }

    private String changeDocToPdf(ConfFile file) throws IOException {
        String ext = FileUtil.getSuffix(file.getFileName());
        String compareFile = "";
        String filePath =
            RuoYiConfig.getProfile() + StringUtils.substringAfter(file.getFileName(), Constants.RESOURCE_PREFIX);
        // 判断文件夹是否存在，不存在就创建
        File desc = new File(filePath);

        if (!desc.exists()) {
            if (!desc.getParentFile().exists()) {
                desc.getParentFile().mkdirs();
            }
        }
        // 如果文档是word或者excel文档，做文档格式转换
        // 如果文档格式不支持，直接报错
        if (ext.equals("doc") || ext.equals("docx") || ext.equals("xls") || ext.equals("xlsx")) {
            compareFile = changeService.covertToPdf(file);
        } else if (!ext.equals("pdf")) {
            throw new ServiceException("该文档无法进行比对，请先转为可比对的格式");
        } else {
            //复制一个文件到临时目录
            String destFile =
            RuoYiConfig.getTempPath() + File.separator + DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
            compareFile = destFile;
            FileUtil.copyFile(filePath, destFile);
        }
        return compareFile;
    }

    private Map<String, Object> compareImpl(String oldFilePath, String newFilePath) throws Exception, IOException {
        // 删除临时文件目录下的文件
        this.deleteTempFile(RuoYiConfig.getTempPath());

        String destOldPath = DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        String destNewPath = DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        String destOld = RuoYiConfig.getTempPath() + File.separator + destOldPath;
        String destNew = RuoYiConfig.getTempPath() + File.separator + destNewPath;

        List<CompareResult> results = PDFComparsionHelper.compare(oldFilePath, newFilePath, destOld, destNew);

        // 将原始比对结果分组封装，给用户更好的体验
        CompareResultList showResult = new CompareResultList();
        CompareResultGroup group = new CompareResultGroup();
        Operation pre = null;
        for (CompareResult result : results) {
            if (result.getDiff().operation.equals(Operation.INSERT)
                || result.getDiff().operation.equals(Operation.DELETE)) {
                if (pre == null || pre.equals(Operation.EQUAL)) {
                    group = new CompareResultGroup();
                    showResult.getGroups().add(group);
                }
                group.getResults().add(result);
            }
            pre = result.getDiff().operation;
        }
        
        //判断比对结果，如果结果中的区别就是换行符空格符号等，则去掉。
        CompareResultList returnResult = new CompareResultList();
        for(CompareResultGroup g:showResult.getGroups()) {
            if(g.getResults().size() == 2) {
                String text1 = g.getResults().get(0).getDiff().text;
                String text2 = g.getResults().get(1).getDiff().text;
                text1 = text1.replaceAll("¶", "").replaceAll("\r", "").replaceAll("\n","");
                text2 = text2.replaceAll("¶", "").replaceAll("\r", "").replaceAll("\n","");
                if(StringUtils.isNotEmpty(text1) && !text1.equals(text2)) {
                    returnResult.getGroups().add(g);
                }
            } else {
                returnResult.getGroups().add(g);
            }
        }

        // 添加水印
        // String waterMarkOldPath = DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        // String waterMarkNewPath = DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        // String waterMarkOld = RuoYiConfig.getTempPath() + File.separator + waterMarkOldPath;
        // String waterMarkNew = RuoYiConfig.getTempPath() + File.separator + waterMarkNewPath;
        // changeService.addWaterMark(destOld, waterMarkOld);
        // changeService.addWaterMark(destNew, waterMarkNew);
        // Map<String, String> result = new HashMap<String, String>();
        // result.put("destOld", FileUploadUtils.getPathFileName(RuoYiConfig.getTempPath(), waterMarkOldPath));
        // result.put("destNew", FileUploadUtils.getPathFileName(RuoYiConfig.getTempPath(), waterMarkNewPath));
        Map<String, Object> result = new HashMap<String, Object>();
        result.put("destOld", FileUploadUtils.getPathFileName(RuoYiConfig.getTempPath(), destOldPath));
        result.put("destNew", FileUploadUtils.getPathFileName(RuoYiConfig.getTempPath(), destNewPath));
        result.put("compareResult", returnResult);
        result.put("id", UUID.fastUUID().toString());
        System.gc();
        return result;
    }

    private void deleteTempFile(String tempPath) throws IOException {
        File file = new File(tempPath);
        // 当且仅当此抽象路径名表示的文件存在且 是一个目录时，返回 true
        if (file.isDirectory()) {
            String[] filelist = file.list();
            for (int i = 0; i < filelist.length; i++) {
                File delfile = new File(tempPath + File.separator + filelist[i]);
                if (!delfile.isDirectory()) {
                    Path path = Paths.get(delfile.getAbsolutePath());
                    BasicFileAttributes attrs = Files.readAttributes(path, BasicFileAttributes.class);
                    // 从基本属性类中获取文件创建时间
                    FileTime fileTime = attrs.creationTime();
                    // 将文件创建时间转成毫秒
                    long millis = fileTime.toMillis();

                    // 大于3天的文件删除掉
                    if (System.currentTimeMillis() - millis > 3l * 24L * 60L * 60L * 1000L) {
                        delfile.delete();
                        // System.out
                        // .println(delfile.getAbsolutePath() + "删除文件成功");
                    }

                } else if (delfile.isDirectory()) {
                    deleteTempFile(tempPath + File.separator + filelist[i]);
                    // 文件夹为空则删除文件夹
                    if (delfile.list().length == 0) {
                        delfile.delete();
                        // System.out
                        // .println(delfile.getAbsolutePath() + "删除文件成功");
                    }
                }
            }
        }
    }
}
