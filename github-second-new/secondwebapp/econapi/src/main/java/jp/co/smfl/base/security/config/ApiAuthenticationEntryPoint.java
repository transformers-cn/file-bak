package jp.co.smfl.base.security.config;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApiAuthenticationEntryPoint implements AuthenticationEntryPoint {
	private final ApiErrorResponseWriter errorResponseWriter;
	
	public ApiAuthenticationEntryPoint(ApiErrorResponseWriter errorResponseWriter) {
		this.errorResponseWriter = errorResponseWriter;
	}
	
	@Override
	public void commence(
			HttpServletRequest request,
			HttpServletResponse response,
			AuthenticationException authExcetpion) throws IOException, ServletException {
		//errorResponseWriter.write(response, HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
		errorResponseWriter.write(
				response, 
				HttpServletResponse.SC_UNAUTHORIZED, 
				"Authentication is required.",
				"AUTHENTICATION_REQUIRED");
	}
}
