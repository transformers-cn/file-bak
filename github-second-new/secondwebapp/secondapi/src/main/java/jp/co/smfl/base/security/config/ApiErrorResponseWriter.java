package jp.co.smfl.base.security.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.dto.LoginDto.Result;

@Component
public class ApiErrorResponseWriter {
	private final ObjectMapper objectMapper;
	
	public ApiErrorResponseWriter(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}
	
	public void write(HttpServletResponse response, int status, String message)  throws IOException {
		//response.setStatus(status);
		//response.setContentType(MediaType.APPLICATION_JSON_VALUE);
		//response.setCharacterEncoding(StandardCharsets.UTF_8.name());
		//objectMapper.writeValue(response.getOutputStream(), Result.error(status, message));
		write(response, status, message, "HTTP_ERROR");
	}
	
	public void write(HttpServletResponse response, int status, String message, String errorCode)  throws IOException {
		response.setStatus(status);
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);
		response.setCharacterEncoding(StandardCharsets.UTF_8.name());
		//objectMapper.writeValue(response.getOutputStream(), Result.error(status, message));
		objectMapper.writeValue(
				response.getOutputStream(), 
				Result.error(status, message, "HTTP_ERROR", errorCode));
	}
}
