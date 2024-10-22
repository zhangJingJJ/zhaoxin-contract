//package com.ruoyi.compare;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import com.sun.star.beans.PropertyValue;
//import com.sun.star.frame.XComponentLoader;
//import com.sun.star.frame.XDesktop;
//import com.sun.star.frame.XStorable;
//import com.sun.star.lang.XComponent;
//import com.sun.star.lang.XMultiComponentFactory;
//import com.sun.star.uno.UnoRuntime;
//import com.sun.star.uno.XComponentContext;
//import ooo.connector.BootstrapSocketConnector;
////该服务依赖于libreoffice，
////1.请先安装libreOffice
////2.在配置文件中配置libreOffice路径
//@Service
//public class LibreOfficeUno {
//	@Value("${ruoyi.officedir}")
//    private String sofficeDir;
//
//    public void word2pdf(String inPath, String outPath) throws Exception {
//    	
//    	//将\\字符转为/,否则会报错
//    	if(inPath.contains("\\")) {
//    		inPath = inPath.replaceAll("\\\\", "/");
//    	}
//    	if(outPath.contains("\\")) {
//    		outPath = outPath.replaceAll("\\\\", "/");
//    	}
//    	
//        XComponentContext xContext = BootstrapSocketConnector.bootstrap(sofficeDir);
//
//        XMultiComponentFactory xMCF = xContext.getServiceManager();
//
//        Object oDesktop = xMCF.createInstanceWithContext("com.sun.star.frame.Desktop", xContext);
//
//        XDesktop xDesktop = UnoRuntime.queryInterface(XDesktop.class, oDesktop);
//
//        XComponentLoader xCompLoader = UnoRuntime.queryInterface(XComponentLoader.class, xDesktop);
//
//        XComponent xComp = xCompLoader.loadComponentFromURL(
//                "file:///" + inPath, "_blank", 0, new PropertyValue[0]);
//
//        XStorable xStorable = UnoRuntime.queryInterface(XStorable.class, xComp);
//
//        PropertyValue[] propertyValue = new PropertyValue[2];
//        propertyValue[0] = new PropertyValue();
//        propertyValue[0].Name = "Overwrite";
//        propertyValue[0].Value = Boolean.TRUE;
//        propertyValue[1] = new PropertyValue();
//        propertyValue[1].Name = "FilterName";
//        propertyValue[1].Value = "writer_pdf_Export";
//        xStorable.storeToURL("file:///" + outPath, propertyValue);
//
//        xDesktop.terminate();
//    }
//    
//    public static void main(String[] args) throws Exception {
//    	String word = "D:/contractPRO/contract1/ruoyi-vue-plus/zxcm-comparsion/file/test.xlsx";
//    	String dest = "D:/contractPRO\\contract1/ruoyi-vue-plus/zxcm-comparsion/file/uno.pdf";
//    	
//    	LibreOfficeUno uno= new LibreOfficeUno();
//    	uno.sofficeDir = "D:/Program Files/LibreOffice/program/soffice.exe";
//    	uno.word2pdf(word, dest);
//    }
//
//}
