package com.atguigu.crowd.util;

import com.atguigu.crowd.util.ResultEntity;

/**
 * 缁熶竴鏁翠釜椤圭洰涓瑼jax璇锋眰杩斿洖鐨勭粨鏋滐紙鏈潵涔熷彲浠ョ敤浜庡垎甯冨紡鏋舵瀯鍚勪釜妯″潡闂磋皟鐢ㄦ椂杩斿洖缁熶竴绫诲瀷锛�
 * @author Lenovo
 *
 * @param <T>
 */
public class ResultEntity<T> {
	
	public static final String SUCCESS = "SUCCESS";
	public static final String FAILED = "FAILED";
	
	// 鐢ㄦ潵灏佽褰撳墠璇锋眰澶勭悊鐨勭粨鏋滄槸鎴愬姛杩樻槸澶辫触
	private String result;
	
	// 璇锋眰澶勭悊澶辫触鏃惰繑鍥炵殑閿欒娑堟伅
	private String message;
	
	// 瑕佽繑鍥炵殑鏁版嵁
	private T data;
	
	/**
	 * 璇锋眰澶勭悊鎴愬姛涓斾笉闇�瑕佽繑鍥炴暟鎹椂浣跨敤鐨勫伐鍏锋柟娉�
	 * @return
	 */
	public static <Type> ResultEntity<Type> successWithoutData() {
		return new ResultEntity<Type>(SUCCESS, null, null);
	}
	
	/**
	 * 璇锋眰澶勭悊鎴愬姛涓旈渶瑕佽繑鍥炴暟鎹椂浣跨敤鐨勫伐鍏锋柟娉�
	 * @param data 瑕佽繑鍥炵殑鏁版嵁
	 * @return
	 */
	public static <Type> ResultEntity<Type> successWithData(Type data) {
		return new ResultEntity<Type>(SUCCESS, null, data);
	}
	
	/**
	 * 璇锋眰澶勭悊澶辫触鍚庝娇鐢ㄧ殑宸ュ叿鏂规硶
	 * @param message 澶辫触鐨勯敊璇秷鎭�
	 * @return
	 */
	public static <Type> ResultEntity<Type> failed(String message) {
		return new ResultEntity<Type>(FAILED, message, null);
	}
	
	public ResultEntity() {
		
	}

	public ResultEntity(String result, String message, T data) {
		super();
		this.result = result;
		this.message = message;
		this.data = data;
	}

	@Override
	public String toString() {
		return "ResultEntity [result=" + result + ", message=" + message + ", data=" + data + "]";
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

}
