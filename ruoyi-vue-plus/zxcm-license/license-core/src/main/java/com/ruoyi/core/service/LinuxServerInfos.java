package com.ruoyi.core.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.ruoyi.core.helper.LoggerHelper;

/**
 * <p>用于获取客户Linux服务器的基本信息</p>
 *
 * @author appleyk
 * @version V.0.2.1
 * @blob https://blog.csdn.net/appleyk
 * @date created on  10:42 下午 2020/8/21
 */
public class LinuxServerInfos extends AServerInfos {

    private final String[] CPU_SHELL = {"/bin/bash","-c","dmidecode -t processor | grep 'ID' | awk -F ':' '{print $2}' | head -n 1"};
    private final String[] MAIN_BOARD_SHELL = {"/bin/bash","-c","dmidecode | grep 'Serial Number' | awk -F ':' '{print $2}' | head -n 1"};

    @Override
    protected String getCPUSerial() throws Exception {
        String result = "";
        //String CPU_ID_CMD = "dmidecode";
        String CPU_ID_CMD = "dmidecode -t processor | grep 'ID' | awk -F ':' '{print $2}' | head -n 1";
        BufferedReader br = null;
        Process p = null;
        try {
            p = Runtime.getRuntime().exec(new String[] { "sh", "-c", CPU_ID_CMD });// 管道
            br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = br.readLine()) != null) {
                result += line;
                break;
            }
            br.close();
        } catch (IOException e) {
            LoggerHelper.error("获取cpu信息错误", e);
        }
        return result.trim();
//      return GxServerSerialHelper.getLinuxSerial(CPU_SHELL);
    }

    @Override
    protected String getMainBoardSerial() throws Exception {
        String result = "";
        //String maniBord_cmd = "dmidecode | grep 'Serial Number' | awk '{print $3}' | tail -1";
        String maniBord_cmd = "dmidecode | grep 'Serial Number' | awk -F ':' '{print $2}' | head -n 1";
        Process p;
        try {
            p = Runtime.getRuntime().exec(new String[] { "sh", "-c", maniBord_cmd });// 管道
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = br.readLine()) != null) {
                result += line;
                break;
            }
            br.close();
        } catch (IOException e) {
            LoggerHelper.error("获取主板信息错误", e);
        }
        return  result;
//      return GxServerSerialHelper.getLinuxSerial(MAIN_BOARD_SHELL);
    }
}

