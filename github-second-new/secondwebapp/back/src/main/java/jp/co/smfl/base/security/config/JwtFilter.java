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
	public static final String CSRF_INVALID_MESSAGE = "CSRF検証に失敗しました。";
	public static final String TOKEN_EXPIRED_MESSAGE = "認証トークンの有効期限が切れています。";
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
		
		boolean anonymousEndpoint = isAnonymousEndpoint(request);
		
		String token = null;
		if (request.getCookies() != null) {
			for (Cookie c : request.getCookies()) {
				if (JwtTokenUtil.ACCESS_TOKEN_COOKIE.equals(c.getName())) {
					token = c.getValue();
					break;
				}
			}
		}
		if (token == null) {
			String authHeader = request.getHeader("Authorization");
			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				token = authHeader.substring(7);
			}
		}

		if (token != null && !anonymousEndpoint) {
			try {
				Claims claims = jwtUtil.parseToken(token);

				String tokenType = claims.get(JwtTokenUtil.TOKEN_TYPE, String.class);
				if (JwtTokenUtil.TYPE_REFRESH.equals(tokenType)) {
					throw new JwtException("Refresh token cannot be used as access token");
				}

				String csrfToken = claims.get(JwtTokenUtil.CSRF_TOKEN, String.class);
				request.setAttribute(JwtTokenUtil.JWT_CSRF_TOKEN, csrfToken);

				if (CSRF_HTTP_METHOD.contains(request.getMethod())) {
					String headerCsrf = request.getHeader(JwtTokenUtil.X_CSRF_TOKEN);
					if (headerCsrf == null || !headerCsrf.equals(csrfToken)) {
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
						(String) claims.get(JwtTokenUtil.JWT_UIPWD),
						(String) claims.get(JwtTokenUtil.ACCOUNTID));
				SecurityContextHolder
						.getContext()
						.setAuthentication(new UsernamePasswordAuthenticationToken(loggerUserInfo, null, null));

			} catch (ExpiredJwtException e) {
				SecurityContextHolder.clearContext();
				response.addHeader(SET_COOKIE, jwtCookieSettings.clearAccessToken().toString());
				errorResponseWriter.write(
						response,
						HttpServletResponse.SC_UNAUTHORIZED,
						TOKEN_EXPIRED_MESSAGE,
						TOKEN_EXPIRED);
				return;
			} catch (JwtException | IllegalArgumentException e) {
				SecurityContextHolder.clearContext();
				response.addHeader(SET_COOKIE, jwtCookieSettings.clearAccessToken().toString());
				errorResponseWriter.write(
						response,
						HttpServletResponse.SC_UNAUTHORIZED,
						INVALID_TOKEN_MESSAGE,
						INVALID_TOKEN);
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
				|| ("/api/auth/refresh".equals(path) && "POST".equals(request.getMethod()))
				|| ("/api/auth/init".equals(path) && "GET".equals(request.getMethod()))
				|| ("/api/PDFDownload/init".equals(path) && "GET".equals(request.getMethod()))
				|| ("/api/PDFDownload/pdfDownload".equals(path) && "POST".equals(request.getMethod()))
				|| ("/api/a043/init".equals(path) && "GET".equals(request.getMethod()))
				|| ("/api/a043/login".equals(path) && "POST".equals(request.getMethod()))
				|| "/error".equals(path);
	}
	
	/*
	 * ログアウトAPIが呼び出されるかを判断
	 */
//	private boolean isLogoutRequest(HttpServletRequest request) {
//		return "/api/auth/logout".equals(request.getServletPath()) 
//				&& "POST".equals(request.getMethod());
//	}
}
