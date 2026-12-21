package jp.co.smfl.base.security.config;

import java.io.IOException;

import java.util.Arrays;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.util.JwtTokenUtil;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.ExpiredJwtException;

@Component
public class JwtFilter extends OncePerRequestFilter {
	public static final String SET_COOKIE = "Set-Cookie";
	public static final String CSRF_INVALID = "CSRF_INVALID";
	public static final String TOKEN_EXPIRED = "TOKEN_EXPIRED";
	public static final String INVALID_TOKEN = "INVALID_TOKEN";
	// CSRF validation failed.
	public static final String CSRF_INVALID_MESSAGE = "CSRF検証に失敗しました。";
	// The authentication token has expired.
	public static final String TOKEN_EXPIRED_MESSAGE = "認証トークンの有効期限が切れています。";
	// The authentication token is invalid.
	public static final String INVALID_TOKEN_MESSAGE = "認証トークンが無効です。";
	public static List<String> CSRF_HTTP_METHOD = Arrays.asList("POST", "PUT", "DELETE");
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieSettings;
	private final ApiErrorResponseWriter errorResponseWriter;
	
	public JwtFilter(
			JwtTokenUtil jwtUtil, 
			JwtCookieSettings jwtCookieSettings, 
			ApiErrorResponseWriter errorResponseWriter) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieSettings = jwtCookieSettings;
		this.errorResponseWriter = errorResponseWriter;
	}
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain chain) throws ServletException, IOException {
		// CookieからJWT_COOKIEを取得
		String token = null;
		if (request.getCookies() != null) {
			for (Cookie c : request.getCookies()) {
				if (JwtTokenUtil.JWT_COOKIE.equals(c.getName())) {
					token = c.getValue();
				}
			}
		}
		// 認証不要なエンドポイントのフラグ
		boolean anonymousEndpoint = isAnonymousEndpoint(request);
		if (token != null) {
			try {
				Claims claims = jwtUtil.parseToken(token);
				String csrfToken = claims.get(JwtTokenUtil.CSRF_TOKEN, String.class);
				request.setAttribute(JwtTokenUtil.JWT_CSRF_TOKEN, csrfToken);
				//String jti = claims.getId();
				//request.setAttribute(JwtTokenUtil.JWT_JTI, jti);
				//request.setAttribute(JwtTokenUtil.JWT_RAW, token);
				//request.setAttribute(JwtTokenUtil.JWT_EXP, claims.getExpiration());
				//if (Arrays.asList("POST", "PUT", "DELETE").contains(request.getMethod())) {
				if (!anonymousEndpoint && CSRF_HTTP_METHOD.contains(request.getMethod())) {
					String headerCsrf = request.getHeader(JwtTokenUtil.X_CSRF_TOKEN);
					if (headerCsrf == null || !headerCsrf.equals(csrfToken)) {
						//response.setStatus(403);
						//response.getWriter().write("{ \"code\":403, \"msg\":\"Invalid CSRF Token\"}");
						//errorResponseWriter.write(response, HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token.");
						errorResponseWriter.write(
								response, 
								HttpServletResponse.SC_FORBIDDEN, 
								CSRF_INVALID_MESSAGE, 
								CSRF_INVALID);
						return;
					}
				}
				
				// 認証情報をSpringSecurityのSecurityContextに設定
				LoggerUserInfo loggerUserInfo = new LoggerUserInfo(
						claims.getSubject(), 
						claims.getId(), 
						(String)claims.get(JwtTokenUtil.JWT_UIPWD),
						(String)claims.get(JwtTokenUtil.ACCOUNTID));
				SecurityContextHolder
				    .getContext()
				    .setAuthentication(new UsernamePasswordAuthenticationToken(loggerUserInfo, null, null));
				// Jwt Tokenの有効期限を更新
				if (!anonymousEndpoint && !isLogoutRequest(request)) {
					response.addHeader(
							SET_COOKIE, 
							jwtCookieSettings.create(jwtUtil.refreshToken(claims)).toString());
				}
			} catch (ExpiredJwtException e) {
				SecurityContextHolder.clearContext();
				response.addHeader(SET_COOKIE, jwtCookieSettings.clear().toString());
				if (!anonymousEndpoint) {
					errorResponseWriter.write(
							response, 
							HttpServletResponse.SC_UNAUTHORIZED, 
							TOKEN_EXPIRED_MESSAGE, 
							TOKEN_EXPIRED);
				}
				return;
			} catch (JwtException | IllegalArgumentException e) {
				SecurityContextHolder.clearContext();
				response.addHeader(SET_COOKIE, jwtCookieSettings.clear().toString());
				//if (!anonymousEndpoint) {
				//	AuthenticationException authenticationException = 
				//			new BadCredentialsException("Invalid or expired JWT");
				//	authenticationEntryPoint.commence(request, response, authenticationException);
				//	return;
				//}
				if (!anonymousEndpoint) {
					errorResponseWriter.write(
							response, 
							HttpServletResponse.SC_UNAUTHORIZED, 
							INVALID_TOKEN_MESSAGE, 
							INVALID_TOKEN);
				}
				return;
			}
		}
		chain.doFilter(request, response);
	}
	
	/*
	 * 認証不要なエンドポイント
	 */
	private boolean isAnonymousEndpoint(HttpServletRequest request) {
		String path = request.getServletPath();
		return ("/api/auth/login".equals(path) && "POST".equals(request.getMethod())) 
				|| ("/api/auth/init".equals(path) && "GET".equals(request.getMethod()))
				|| "/error".equals(path);
	}
	
	/*
	 * ログアウトAPIが呼び出されるかを判断
	 */
	private boolean isLogoutRequest(HttpServletRequest request) {
		return "/api/auth/logout".equals(request.getServletPath()) 
				&& "POST".equals(request.getMethod());
	}
}
