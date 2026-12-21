package jp.co.smfl.base.util;

import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import java.io.Serializable;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.security.config.JwtConfigRepository;

/**
 * 概要： JwtTokenUtil.java (JwtToken)
 * 作成者： wd807033
 * 作成日: 2026/10/13
 * 変更履歴： 
 *   2026/10/13 wd807033 新規作成
 * 
 */
@Component
public class JwtTokenUtil implements Serializable {
	private static final long serialVersionUID = 1L;
	public static final String CSRF_TOKEN = "csrfToken";
	public static final String COOKIE_NAME = "ACCESS_TOKEN";
	public static final String JWT_COOKIE = "JWT_COOKIE";
	public static final String X_CSRF_TOKEN = "X-CSRF-TOKEN";
	public static final String JWT_CSRF_TOKEN = "CSRF_TOKEN";
	public static final String JWT_JTI = "JWT_JTI";
	public static final String JWT_RAW = "JWT_RAW";
	public static final String JWT_EXP = "JWT_EXP";
	public static final String JWT_UIPWD= "JWT_UIPWD";
	public static final String INTERNAL_PARAMS= "INTERNALPARAMS";
	public static final String ACCOUNTID = "ACCOUNTID";
	private final JwtConfigRepository jwtConfigRepository;
	
	public JwtTokenUtil(JwtConfigRepository jwtConfigRepository) {
		this.jwtConfigRepository = jwtConfigRepository;
	}
	
    /*
	 * Jwt Tokenを作成
	 */
	public String generateToken(
			String username, 
			String accountId, 
			String jwtUiPwd, 
			String jti, 
			String csrfToken, 
			Map<String, String> internalParams) {
		return Jwts
				.builder()
				.subject(username)
				.id(jti)
				.claim(ACCOUNTID, accountId)
				.claim(CSRF_TOKEN, csrfToken)
				.claim(JWT_UIPWD, jwtUiPwd)
				.claim(INTERNAL_PARAMS, internalParams)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtConfigRepository.getExpirationMillis()))
				.signWith(getKey(), jwtConfigRepository.getJwtAlgorithm()) // Jwts.SIG.HS256
				.compact();
	}
	
	/*
	 * Jwt Tokenを更新
	 */
	public String refreshToken(Claims claims) {
		return Jwts
				.builder()
				.claims(claims)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtConfigRepository.getExpirationMillis()))
				.signWith(getKey(), jwtConfigRepository.getJwtAlgorithm())
				.compact();
	}
	
	/*
	 * Jwt TokenをParse
	 */
	public Claims parseToken(String token) {
		return Jwts
				.parser()
				.verifyWith(getKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	/*
	 * Jwt Key
	 */
	private SecretKey getKey() {
		return Keys.hmacShaKeyFor(jwtConfigRepository.getSecret().getBytes(StandardCharsets.UTF_8));
	}
	
	// TODO　削除予定
	public Claims getTokenClaims() {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String token = null;
        Claims claims = null;
        if (request.getCookies() != null) {
			for (Cookie c : request.getCookies()) {
				if (JwtTokenUtil.JWT_COOKIE.equals(c.getName())) {
					token = c.getValue();
				}
			}
		}
		if (token != null) {
			claims = parseToken(token);
		}
        return claims;
    }
}
