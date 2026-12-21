package jp.co.smfl.base.service.impl;

import java.time.Instant;

import org.springframework.stereotype.Service;

import jp.co.smfl.base.service.JwtTokenBlacklistService;

@Service
public class JwtTokenBlacklistServiceImpl implements JwtTokenBlacklistService {

	public boolean exists(String jtl) {
		// select count(1) from JWT_TOKEN_BLACKLIST where jti = #{jti}
		System.out.println(" TODO jti=" + jtl);
		return true;
	}
	
	public void revoke(String jti, Instant expiresAt) {
		// insert into jwt_token_blacklist (jtl, expires_at) values (jtl, OffsetDateTime.ofInstant(expiresAt, ZoneOffset.UTC) 
		System.out.println(" TODO jti=" + jti);
		System.out.println(" TODO expiresAt=" + expiresAt);
	}
	
	public void deleteExpired() {
		// delete from JWT_TOKEN_BLACKLIST WHERE EXPIRES_AT <= SYSTIMESTAMP 
		System.out.println(" TODO deleteExpired()=");
	}
}
