package jp.co.smfl.base.security.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import jp.co.smfl.base.util.JwtTokenUtil;

@Component
public class JwtCookieSettings {
	private final boolean secure;
	private final String sameSite;
	
	public JwtCookieSettings(
			@Value("${app.security.cookie-secure}") boolean secure, 
			@Value("${app.security.cookie-same-site}") String sameSite) {
		this.secure = secure;
		this.sameSite = sameSite;
	}
	
	public ResponseCookie create(String token) {
		return ResponseCookie.from(JwtTokenUtil.JWT_COOKIE, token)
				.httpOnly(true)
				.secure(secure) // properties
				.sameSite(sameSite) // properties
				.path("/")
				.build();
	}
	
	public ResponseCookie clear() {
		return ResponseCookie.from(JwtTokenUtil.JWT_COOKIE, "")
				.httpOnly(true)
				.secure(secure) // properties
				.sameSite(sameSite) // properties
				.path("/")
				.maxAge(0)
				.build();
	}
}
