package jp.co.smfl.base.dto;

import lombok.Data;


public class LoginDto {
	@Data
	public static class Result<T> {
		private int code;
		private String message;
		private T data;
		private String errorType;
		private String errorCode;
		public static <T> Result<T> success(T data) {
			Result<T> result = new Result<>();
			result.code = 200;
			result.message = "OK";
			result.data = data;
			return result;
		}
		public static <T> Result<T> error(int code, String message) {
			return error(code, message, "HTTP_ERROR");
		}
		public static <T> Result<T> error(int code, String message, String errorType) {
			return error(code, message, errorType, null);
		}
		public static <T> Result<T> error(int code, String message, String errorType, String errorCode) {
			Result<T> result = new Result<>();
			result.code = code;
			result.message = message;
			result.errorType = errorType;
			result.errorCode = errorCode;
			return result;
		}
		public static <T> Result<T> businessMessage(T data) {
			Result<T> result = new Result<>();
			result.code = 200;
			result.message = "Business Message";
			result.data = data;
			return result;
		}
	}
	@Data
	public static class BusinessMessage {
		private String errorKey;
		private String code;
		private String message;
		public BusinessMessage(String errorKey, String code, String message) {
			this.errorKey = errorKey;
			this.code = code;
			this.message = message;
		}
	}
}
