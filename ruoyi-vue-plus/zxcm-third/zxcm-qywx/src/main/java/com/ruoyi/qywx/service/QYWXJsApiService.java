package com.ruoyi.qywx.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.shuaidd.support.WeChatManager;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.redis.RedisUtils;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jodd.net.URLDecoder;

@Service
public class QYWXJsApiService {
	@Autowired
	WeChatManager weChatManager;
	public static final String APP = "zxcmApp";
	public static final String key = "qywxsdk-ticket";

	public String getJsapiTicket() throws Exception {

		if (RedisUtils.hasKey(key)) {
			return RedisUtils.getCacheObject(key);
		} else {
			weChatManager.tokenService().clearAccessToken(APP);
			String access_token = weChatManager.tokenService().getAccessToken(APP);
			String urlStr = "https://qyapi.weixin.qq.com/cgi-bin/get_jsapi_ticket?access_token=" + access_token;
			URL url = new URL(urlStr);
			URLConnection URLconnection = url.openConnection();
			HttpURLConnection httpConnection = (HttpURLConnection) URLconnection;
			int responseCode = httpConnection.getResponseCode();
			String ticket = "";
			if (responseCode == HttpURLConnection.HTTP_OK) {
				InputStream urlStream = httpConnection.getInputStream();
				BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlStream));
				String sCurrentLine = "";
				String sTotalString = "";
				while ((sCurrentLine = bufferedReader.readLine()) != null) {
					sTotalString += sCurrentLine;
				}
				JSONObject obj = JSONUtil.parseObj(sTotalString);
				ticket = (String) obj.get("ticket");
			}

			RedisUtils.setCacheObject(key, ticket, Duration.ofMinutes(Constants.CAPTCHA_EXPIRATION));
			return ticket;
		}

	}

	public String getJsSdkSign(String noncestr, String tsapiTicket, String timestamp, String url) {
		String content = "jsapi_ticket=" + tsapiTicket + "&noncestr=" + noncestr + "&timestamp=" + timestamp + "&url="
				+ URLDecoder.decode(url);
		String ciphertext = getSha1(content);
		return ciphertext;
	}

	public String getSha1(String str) {
		if (str == null || str.length() == 0) {
			return null;
		}
		char hexDigits[] = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
		try {
			MessageDigest mdTemp = MessageDigest.getInstance("SHA1");
			mdTemp.update(str.getBytes("UTF-8"));

			byte[] md = mdTemp.digest();
			int j = md.length;
			char buf[] = new char[j * 2];
			int k = 0;
			for (int i = 0; i < j; i++) {
				byte byte0 = md[i];
				buf[k++] = hexDigits[byte0 >>> 4 & 0xf];
				buf[k++] = hexDigits[byte0 & 0xf];
			}
			return new String(buf);
		} catch (Exception e) {
			return null;
		}
	}
}
