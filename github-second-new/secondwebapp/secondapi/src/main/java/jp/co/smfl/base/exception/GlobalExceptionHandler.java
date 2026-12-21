package jp.co.smfl.base.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.dto.LoginDto.Result;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public Result<Void> handle(Exception e, HttpServletResponse response) {
		if (e.getMessage().equals("Invalid credentials")) {
			response.setStatus(401);
			return Result.error(401, "Invalid username or password");
		}
		response.setStatus(500);
		return Result.error(500, e.getMessage());
	}
}
