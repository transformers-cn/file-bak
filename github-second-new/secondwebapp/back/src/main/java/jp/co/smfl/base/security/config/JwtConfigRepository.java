package jp.co.smfl.base.security.config;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import jp.co.smfl.base.dto.JwtConfigDto;
import jp.co.smfl.base.mapper.JwtConfigMapper;

@Component
public class JwtConfigRepository {
	private static final String SECRET_KEY = "JWT_SECRET";
	private static final String TTL_KEY = "JWT_TTL";
	private static final String TTL_TIME_UNIT_KEY = "JWT_TTL_TIME_UNIT";
	private static final String REFRESH_TTL_KEY = "REFRESH_JWT_TTL";
	private static final String REFRESH_TTL_TIME_UNIT_KEY = "REFRESH_JWT_TTL_TIME_UNIT";
	private static final String JWT_ALGORITHM = "JWT_ALGORITHM";
	private final String secret;
	private final long expirationMillis;
	private final long refreshExpirationMillis;
	private final MacAlgorithm jwtAlgorithm;
	
	public JwtConfigRepository(JwtConfigMapper jwtConfigMapper) {
		// テーブルからJwt用パラメータを取得
		List<JwtConfigDto> rows = jwtConfigMapper.findActiveJwtConfig();
		Map<String, String> values = new HashMap<>();
		for (JwtConfigDto row : rows) {
			values.put(row.getJwtConfigKey(), row.getJwtConfigValue());
		}
		
		// Jwtのsecret
		this.secret = requiredValue(values, SECRET_KEY);
		if (secret.getBytes(StandardCharsets.UTF_8).length < 32) {
			throw new IllegalStateException("JWT signing key must be at least 32 bytes for HS256");
		}
		
		// Access Token と Refresh Tokenで共通して使用するTTL parser
		// Access Tokenのttl
		this.expirationMillis = parseExpirationMillis(values, TTL_KEY, TTL_TIME_UNIT_KEY);

		// Refresh Tokenのttl
		this.refreshExpirationMillis = parseExpirationMillis(values, REFRESH_TTL_KEY, REFRESH_TTL_TIME_UNIT_KEY);
		
		// Jwtのalgorithm
		String algorithm = requiredValue(values, JWT_ALGORITHM);
		jwtAlgorithm = switch (algorithm) {
			case "HS256" -> Jwts.SIG.HS256; // 32bytes
			case "HS384" -> Jwts.SIG.HS384; // 48bytes
			case "HS512" -> Jwts.SIG.HS512; // 64bytes
			default -> throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
		};
		if (jwtAlgorithm == null) {
			throw new IllegalStateException("JWT algorithm key must be at defined");
		}
	}
	
	// TTLをミリ秒に変換する
	private long parseExpirationMillis(Map<String, String> values, String ttlKey, String unitKey) {
		long ttl;
		try {
			ttl = Long.parseLong(requiredValue(values, ttlKey));
		} catch (NumberFormatException e) {
			throw new IllegalStateException(ttlKey + " must be a positive integer", e);
		}
		if (ttl <= 0) {
			throw new IllegalStateException(ttlKey + " must be a positive integer");
		}

		String timeUnit = requiredValue(values, unitKey);
		long millisPer = switch (timeUnit) {
			case "s" -> 1_000L;      // second
			case "m" -> 60_000L;     // minute
			case "h" -> 3_600_000L;  // hour
			case "d" -> 86_400_000L; // day
			default -> throw new IllegalArgumentException("Unsupported JWT TTL time unit (" + unitKey + "): " + timeUnit);
		};
		try {
			return Math.multiplyExact(ttl, millisPer);
		} catch (ArithmeticException e) {
			throw new IllegalStateException(ttlKey + " is too large", e);
		}
	}


	public String getSecret() {
		return secret;
	}
	
	public long getExpirationMillis() {
		return expirationMillis;
	}

	public long getRefreshExpirationMillis() {
		return refreshExpirationMillis;
	}
	
	public MacAlgorithm getJwtAlgorithm() {
		return jwtAlgorithm;
	}
	
	private String requiredValue(Map<String, String> values, String key) {
		String value = values.get(key);
		if (value == null || value.isBlank()) {
			throw new IllegalStateException("Missing active JWT configuartion:" + key);
		}
		return value.trim();
	}
	
}
