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
	
	public ResponseCookie createAccessToken(String token) {
		return ResponseCookie.from(JwtTokenUtil.ACCESS_TOKEN_COOKIE, token)
				.httpOnly(true)
				.secure(secure)
				.sameSite(sameSite)
				.path("/")
				.build();
	}

	public ResponseCookie createRefreshToken(String token) {
		return ResponseCookie.from(JwtTokenUtil.REFRESH_TOKEN_COOKIE, token)
				.httpOnly(true)
				.secure(secure)
				.sameSite(sameSite)
				.path("/api/auth")
				.build();
	}

	public ResponseCookie clearAccessToken() {
		return ResponseCookie.from(JwtTokenUtil.ACCESS_TOKEN_COOKIE, "")
				.httpOnly(true)
				.secure(secure)
				.sameSite(sameSite)
				.path("/")
				.maxAge(0)
				.build();
	}

	public ResponseCookie clearRefreshToken() {
		return ResponseCookie.from(JwtTokenUtil.REFRESH_TOKEN_COOKIE, "")
				.httpOnly(true)
				.secure(secure)
				.sameSite(sameSite)
				.path("/api/auth")
				.maxAge(0)
				.build();
	}
	
	public ResponseCookie create(String token) {
		return createAccessToken(token);
	}

	public ResponseCookie clear() {
		return clearAccessToken();
	}
}
