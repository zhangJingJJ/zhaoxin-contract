package com.ruoyi.lucene;

import org.apache.commons.io.FileUtils;
import org.apache.tika.Tika;
import org.apache.tika.detect.EncodingDetector;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.txt.UniversalEncodingDetector;
import org.apache.tika.sax.BodyContentHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jodd.util.StringUtil;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class TikaUtils {
    private static Logger logger= LoggerFactory.getLogger(TikaUtils.class);
    private static final Tika tika = new Tika();
    
    public static String parseContent(File f){
        String content =null;
        try{
            InputStream stream = FileUtils.openInputStream(f);
            content =parseContent(stream);
            if(StringUtil.isEmpty(content)){
                content=parseTxt(f);
            }
            if (content != null) {
                return content;
            }
        }catch (Exception e){
            logger.error("tika parse error",e);
        }
        return content;
    }
    
    public static Tika getTika() {
    	return tika;
    }

    private static String parseTxt(File file) throws IOException {
        InputStream stream1 = FileUtils.openInputStream(file);
        EncodingDetector detector=new UniversalEncodingDetector();
        Charset charset = detector.detect(new BufferedInputStream(stream1), new Metadata());
        stream1.close();
        if(charset!=null){
            return FileUtils.readFileToString(file,charset);
        }else {
            return null;
        }
    }

    public static String parseContent(InputStream stream){
        String content =null;
        try{
            AutoDetectParser parser = new AutoDetectParser();
            BodyContentHandler handler = new BodyContentHandler(Integer.MAX_VALUE);
            Metadata metadata = new Metadata();
            parser.parse(stream, handler, metadata);
            content = handler.toString();
        }catch (Exception e){
            logger.error("tika parse error",e);
        }
        return content;
    }

    public static void main(String args[]) throws IOException, TikaException {
    	System.out.println(TikaUtils.parseContent(new File("C:\\Users\\huibi\\Desktop\\合同管理系统报价方案.xlsx")));
    	System.out.println("---------------");
    	Tika tika = new Tika();  //创建一个Tika类    
    	String content = tika.parseToString(new File("C:\\Users\\huibi\\Desktop\\合同管理系统报价方案.xlsx"));
    	System.out.println(content);
    }
}
