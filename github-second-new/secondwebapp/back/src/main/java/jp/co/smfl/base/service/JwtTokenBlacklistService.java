package jp.co.smfl.base.service;

import java.time.Instant;

public interface JwtTokenBlacklistService {
	public boolean exists(String jtl) ;
	public void revoke(String jti, Instant expiresAt);
	public void deleteExpired();
}
