package jp.co.smfl.base.common;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class LoggerUserInfoProvider {
	public record LoggerUserInfo(String username, String id, String encryptedPwd, String accountId) {}
	public LoggerUserInfo getLoggerUserInfo() {
		Authentication authentication = 
				SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null 
				|| !authentication.isAuthenticated() 
				|| authentication instanceof AnonymousAuthenticationToken) {
			return null;
		}
		Object principal = authentication.getPrincipal();
		if (principal instanceof LoggerUserInfo loggerUserInfo) {
			return loggerUserInfo;
		}
		return null;
	}
}
