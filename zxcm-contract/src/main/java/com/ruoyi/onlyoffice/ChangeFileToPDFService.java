/*
 * Copyright (c) 2021-2026 山西肇新科技有限公司 (Shanxi Zhaoxin Technology Co., Ltd.)
 * 合同管理系统 / Contract Management System
 * 官网 / Website: http://zhaoxinms.com
 *
 * 我们立志打造国内最好的合同系统。
 * We are committed to building the best contract management system in China.
 *
 * 本项目基于 RuoYi-Vue-Plus (MIT License) 二次开发。
 * Built upon RuoYi-Vue-Plus. Licensed under the MIT License.
 * See the LICENSE file in the project root for full license text.
 */

package com.ruoyi.onlyoffice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.conf.domain.ConfFile;
import com.ruoyi.onlyoffice.util.service.DefaultServiceConverter;
import com.ruoyi.system.service.ISysConfigService;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.http.HttpUtil;

@Service
public class ChangeFileToPDFService {
    @Value("${onlyoffice.domain}")
    private String onlyofficeDomain;
    @Value("${onlyoffice.port}")
    private String onlyofficePort;
    @Value("${onlyoffice.callbackUrl}")
    private String onlyofficeCallbackUrl;
    @Autowired
    private DefaultServiceConverter covertService;
    @Autowired
    private ISysConfigService sysConfigService;
    
    public String covertToPdf(ConfFile file, String destFile) {
        String s = covertService.getConvertedUri(
            onlyofficeCallbackUrl + "/download/" + file.getId() + "?fileId=" + file.getId() + "&contractId="
                + "&loginToken=" + StpUtil.getTokenValue(),
            FileUtil.getSuffix(file.getOriginalName()), "pdf", "", "", false, "");
        HttpUtil.downloadFile(s, destFile);
        return destFile;
    }

    public String covertToPdf(ConfFile file) {
        String s = covertService.getConvertedUri(
            onlyofficeCallbackUrl + "/download/" + file.getId() + "?fileId=" + file.getId() + "&contractId="
                + "&loginToken=" + StpUtil.getTokenValue(),
            FileUtil.getSuffix(file.getOriginalName()), "pdf", "", "", false, "");
        // 将网址存储为文件
        String destFile =
            RuoYiConfig.getTempPath() + File.separator + DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        HttpUtil.downloadFile(s, destFile);

        return destFile;
    }

    // 临时文件转换
    public String covertToPdf(File file) throws IOException {
        String showPath = file.getAbsolutePath().substring(RuoYiConfig.getTempPath().length() + 1);
        String filepath = FileUploadUtils.getPathFileName(RuoYiConfig.getTempPath(), showPath);
        filepath = URLEncoder.encode(filepath, "UTF-8");

        String s = covertService.getConvertedUri(
            onlyofficeCallbackUrl + "/temp/resource?resource=" + filepath + "&tenantId=" + LoginHelper.getTenantId(),
            FileUtil.getSuffix(file), "pdf", "", "", false, "");
        // 将网址存储为文件
        String destFile =
            RuoYiConfig.getTempPath() + File.separator + DateUtils.datePath() + "/" + IdUtils.fastSimpleUUID() + ".pdf";
        HttpUtil.downloadFile(s, destFile);

        return destFile;
    }

    public void addWaterMark(String srcPdfPath, String tarPdfPath) throws IOException, DocumentException {
        String waterMarkText = sysConfigService.selectConfigByKey("sys.watermark.doc");
        this.addWaterMark(srcPdfPath, tarPdfPath, waterMarkText);
    }

    public void addWaterMark(String srcPdfPath, String tarPdfPath, String WaterMarkContent)
        throws IOException, DocumentException {
        PdfReader reader = new PdfReader(srcPdfPath);
        PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(tarPdfPath));
        PdfGState gs = new PdfGState();
        BaseFont font = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
        gs.setFillOpacity(0.4f);// 设置透明度

        int total = reader.getNumberOfPages() + 1;

        PdfContentByte content;
        for (int i = 1; i < total; i++) {
            Rectangle ps = reader.getPageSize(i);
            float width = ps.getWidth();
            float height = ps.getHeight();
            int fontSize = 56;
            if (WaterMarkContent.length() > 10) {
                fontSize = 46;
            }
            if (WaterMarkContent.length() > 14) {
                fontSize = 36;
            }

            content = stamper.getOverContent(i);
            content.beginText();
            content.setGState(gs);
            content.setColorFill(BaseColor.DARK_GRAY); // 水印颜色
            content.setFontAndSize(font, fontSize); // 水印字体样式和大小
            content.showTextAligned(Element.ALIGN_CENTER, WaterMarkContent, width / 2, height / 3, 30); // 水印内容和水印位置
            content.endText();

            content = stamper.getOverContent(i);
            content.beginText();
            content.setGState(gs);
            content.setColorFill(BaseColor.DARK_GRAY); // 水印颜色
            content.setFontAndSize(font, 56); // 水印字体样式和大小
            content.showTextAligned(Element.ALIGN_CENTER, WaterMarkContent, width / 2, height * 2 / 3, 30); // 水印内容和水印位置
            content.endText();
        }
        stamper.close();
    }
}
