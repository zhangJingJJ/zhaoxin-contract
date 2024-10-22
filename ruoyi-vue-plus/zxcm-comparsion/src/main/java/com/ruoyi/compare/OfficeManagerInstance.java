//package com.ruoyi.compare;
//
//import org.jodconverter.office.LocalOfficeManager;
//import org.jodconverter.office.OfficeManager;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.PostConstruct;
//
//@Component
//public class OfficeManagerInstance {
//    private static OfficeManager INSTANCE = null;
//
//    @Value("${ruoyi.libreOffice.libreOfficeHome}")
//    private String prilibreOfficeHome;
//    @Value("${ruoyi.libreOffice.portNumbers}")
//    private String portNumbers;
//    @Value("${ruoyi.libreOffice.taskExecutionTimeoutMinutes}")
//    private String taskExecutionTimeoutMinutes;
//    @Value("${ruoyi.libreOffice.taskQueueTimeoutHours}")
//    private String taskQueueTimeoutHours;
//
//    public static synchronized void start() {
//        officeManagerStart();
//    }
//
//    @PostConstruct
//    private void init() {
//        try {
//            String[] portNum = portNumbers.split(",");
//            int[] ports = new int[portNum.length];
//            for (int i = 0; i < portNum.length; i++) {
//                ports[i] = Integer.parseInt(portNum[i]);
//            }
//            LocalOfficeManager.Builder builder = LocalOfficeManager.builder().install();
//            builder.officeHome(prilibreOfficeHome);
//            builder.portNumbers(ports);
//            builder.taskExecutionTimeout(Integer.parseInt(taskExecutionTimeoutMinutes) * 1000 * 60); // minute
//            builder.taskQueueTimeout(Integer.parseInt(taskQueueTimeoutHours) * 1000 * 60 * 60); // hour
//            INSTANCE = builder.build();
//            officeManagerStart();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    private static void officeManagerStart() {
//        if (INSTANCE.isRunning()) {
//            return;
//        }
//
//        try {
//            INSTANCE.start();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
