package jp.co.smfl.base.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.dto.LoginDto.Result;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public Result<Void> handle(Exception e, HttpServletResponse response) {
		if (e instanceof DataAccessException) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return Result.error(
					HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
					"A database error occurred.", 
					"DATABASE_ERROR");
		}
		if (e instanceof HttpMessageNotReadableException 
				|| e instanceof MethodArgumentNotValidException 
				|| e instanceof BindException) {
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			return Result.error(
					HttpServletResponse.SC_BAD_REQUEST, 
					"The request is invalid.", 
					"VALIDATION_ERROR");
		}
		response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		return Result.error(
				HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
				"An unexpected error occurred.", 
				"INTERNAL_ERROR");
	}
}
//		if (e.getMessage().equals("Invalid credentials")) {
//			response.setStatus(401);
//			return Result.error(401, "Invalid username or password");
//		}
//		response.setStatus(500);
//		return Result.error(500, e.getMessage());
