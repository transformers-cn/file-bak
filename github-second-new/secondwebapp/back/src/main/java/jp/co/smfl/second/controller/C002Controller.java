package jp.co.smfl.second.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.security.config.JwtCookieSettings;
import jp.co.smfl.base.util.JwtTokenUtil;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.C002Service;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： C002Controller.java (ストアコード入力)
 * 作成者： wd807033
 * 作成日: 2026/10/20
 * 変更履歴： 
 *   2026/10/20 wd807033 新規作成
 * 
 */
@RestController
@RequestMapping("/api")
public class C002Controller extends BaseController {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
	@Autowired
	private C002Service c002Service;
	@Autowired
	private SecondService secondService;
	@Autowired
	private SecondBizMonitor SecondBizMonitor;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieService;
	public C002Controller(JwtTokenUtil jwtUtil, JwtCookieSettings jwtCookieService) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieService = jwtCookieService;
	}
	
	@GetMapping("/startService")
	public Result<LoginResponseInfo> startService(HttpServletRequest request, HttpServletResponse response,
			@RequestBody(required = false) LoginResponseDto loginResponseDto, @RequestParam("mode") String mode, @RequestParam("ankSplHonhanCd")String ankSplHonhanCd, 
			@RequestParam("ankSplBuegyCd")String ankSplBuegyCd) throws Exception {
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, loggerUserInfo == null ? null : loggerUserInfo.accountId(), null, loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"C002", "サービス開始", "C002のサービス開始を押下");
		
		LoginResponseDto c002ResponseDto = new LoginResponseDto();
		LoginResponseInfo loginResponseInfo = c002Service.c002InputStore(c002ResponseDto, mode, ankSplHonhanCd, ankSplBuegyCd, request);
		
		if (loginResponseInfo.getBusinessMessages() == null) {
			// Jwt Tokenを作成
			this.setJwtCookie(ankSplHonhanCd, ankSplBuegyCd, request, response);
		}
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, loggerUserInfo == null ? null : loggerUserInfo.accountId(), null, loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"C002", "サービス開始", "C002のサービス開始を終了");
		return Result.success(new LoginResponseInfo(loginResponseInfo.getNextPage(), loginResponseInfo.getBusinessMessages(), loginResponseInfo.getLoginResponseDto()));
	}
	
	/*
	 * JWT Tokenを生成して、レスポンスにCookieを設定
	 */
	private void setJwtCookie(String ankSplHonhanCd, String ankSplBuegyCd, HttpServletRequest request, HttpServletResponse response) {
		String token = null;
		String jti = UUID.randomUUID().toString();
		String csrf = UUID.randomUUID().toString();
		if (request.getCookies() != null) {
			for (Cookie c : request.getCookies()) {
				if (JwtTokenUtil.JWT_COOKIE.equals(c.getName())) {
					token = c.getValue();
				}
			}
		}
		if (token != null) {
			try {
				Claims claims = jwtUtil.parseToken(token);
				String contactCode = claims.getSubject();
				Map<String, String> internalParams = (Map<String, String>) claims.get("INTERNALPARAMS", Map.class);
				internalParams.put("ankSplhonhancd", ankSplHonhanCd);
				internalParams.put("ankSplbuegycd", ankSplBuegyCd);
				
				token = jwtUtil.generateToken(null, contactCode, null, jti, csrf, internalParams);
				response.addHeader("Set-Cookie", jwtCookieService.create(token).toString());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
		}
				
	}
	
	/*
	 * リクエストからIPアドレスを取得
	 */
	private String getIpAddress(HttpServletRequest request) {
		StringBuffer ipString = new StringBuffer();

		String ipClient = secondService.getIpAddr(request);
		if (!StringUtils.isEmpty(ipClient.toString())) {
			String[] ipArray = ipClient.toString().split(",");
			for (String perId : ipArray) {
				if (perId == null) {
					continue;
				}
				ipString.append("'" + perId.trim() + "',");
			}
		}
		return ipString.substring(0, ipString.length() - 1);
	}

}
