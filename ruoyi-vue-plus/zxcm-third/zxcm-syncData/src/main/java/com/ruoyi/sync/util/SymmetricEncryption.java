package com.ruoyi.sync.util;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import com.ruoyi.common.exception.ServiceException;

import java.util.Base64;
import java.util.Date;

public class SymmetricEncryption {

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding"; // 使用AES的CBC模式
    private static final String KEY_ALGORITHM = "AES"; // 密钥算法
    private static final String TRANSFORMATION = "AES"; // 转换
    private static final String INIT_VECTOR = "0123666789012345"; // 初始向量，长度必须为16字节

    private IvParameterSpec ivParameterSpec;
    private static final byte[] SECRET_KEY_BYTES = {
        (byte)0x00, (byte)0x01, (byte)0x02, (byte)0x03,
        (byte)0x04, (byte)0x05, (byte)0x05, (byte)0x05,
        (byte)0x08, (byte)0x09, (byte)0x0a, (byte)0x0b,
        (byte)0x0c, (byte)0x0d, (byte)0x0e, (byte)0x0f
    };
    private static final SecretKey secretKey = new SecretKeySpec(SECRET_KEY_BYTES, KEY_ALGORITHM);

    public SymmetricEncryption() throws Exception {
        ivParameterSpec = new IvParameterSpec(INIT_VECTOR.getBytes());
    }

    // 加密方法
    public String encrypt(String username) throws Exception {
        long timestamp = System.currentTimeMillis();
        String data = username + ":" + timestamp;
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivParameterSpec);
        byte[] encryptedData = cipher.doFinal(data.getBytes()); 
        return removePadding(Base64.getUrlEncoder().encodeToString(encryptedData));
    }
    
    private String removePadding(String base64) {
        return base64.replaceAll("=", "");
    }

    // 解密方法
    public String decrypt(String encryptedData) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, ivParameterSpec);
        byte[] originalData = cipher.doFinal(Base64.getUrlDecoder().decode(encryptedData));
        // 假设原始数据格式为"username:timestamp"
        String[] parts = new String(originalData).split(":");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Decrypted data format is incorrect.");
        }
        String username = parts[0];
        long timestamp = Long.parseLong(parts[1]);
        if(verifyTimestamp(username, timestamp)) {
            return username;
        } else {
            throw new ServiceException("用户登录信息过期");
        }
    }

    // 验证时间戳
    private boolean verifyTimestamp(String username, long timestamp) {
        long currentTime = System.currentTimeMillis();
        long timeDifference = (currentTime - timestamp) / (1000 * 60 * 60 * 24); // 转换为天数
        return Math.abs(timeDifference) <= 10; // 如果时间差小于等于10天，则验证通过
    }
    
    public static void main(String[] args) {
        try {
            SymmetricEncryption encryption = new SymmetricEncryption();
            String username = "user12士大夫3";

            // 加密
            String encryptedData = encryption.encrypt(username);
            System.out.println("Encrypted Data: " + encryptedData);

            // 解密
            String result = encryption.decrypt(encryptedData);
            System.out.println("Decrypted Data: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}