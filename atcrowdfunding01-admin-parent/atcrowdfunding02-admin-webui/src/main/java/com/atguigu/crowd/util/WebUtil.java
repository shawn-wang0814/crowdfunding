package com.atguigu.crowd.util;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import com.atguigu.crowd.constant.CrowdContsant;

import jakarta.servlet.http.HttpServletRequest;

public class WebUtil {
	
	/**
	 * judge the method type.
	 * @param request
	 * @return boolean
	 */
	public static boolean judgeRequestType(HttpServletRequest request) {
		
		// 1.閼惧嘲褰囩拠閿嬬湴濞戝牊浼呮径锟�
		String acceptHeader = request.getHeader("Accept");
		String xRequestHeader = request.getHeader("X-Requested-With");
		
		// 2.閸掋倖鏌�
		return (acceptHeader != null && acceptHeader.contains("application/json"))
				
				||
				
				(xRequestHeader != null && xRequestHeader.equals("XMLHttpRequest"));
	}
	
	public static String md5(String source) {
		if(source == null || source.length() == 0) {
			throw new RuntimeException(CrowdContsant.MESSAGE_STRING_INVALIDATE_STRING);
		}
		
		try {
			String algorithm = "md5";
			MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
			byte[] bytes = source.getBytes();
			byte[] output = messageDigest.digest(bytes);
			int signum = 1;
			BigInteger bigInteger = new BigInteger(signum,output);
			int radix = 16;
			String encode = bigInteger.toString(radix).toUpperCase();
			return encode;
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return null;
	}
	
	public static String shar256(String str) {
		try {
			String  algorithm = "SHA-256";
			MessageDigest md = MessageDigest.getInstance(algorithm);
			byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
			byte[] hashBytes = md.digest(bytes);
			StringBuilder hexString = new StringBuilder();
			for(byte b:hashBytes) {
				String hex = Integer.toHexString(0xff & b);
				if(hex.length() == 1) {
					hexString.append("0");
				}
				hexString.append(hex);
			}
			return hexString.toString();
		} catch (Exception e) {
			// TODO: handle exception
			throw new RuntimeException("SHA-256 绠楁硶涓嶅彲鐢�", e);
		}
	}
}
